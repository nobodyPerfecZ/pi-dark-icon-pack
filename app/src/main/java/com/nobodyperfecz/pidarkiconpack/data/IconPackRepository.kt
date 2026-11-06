/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.data

import android.content.Context
import android.content.res.XmlResourceParser
import com.nobodyperfecz.pidarkiconpack.R
import com.nobodyperfecz.pidarkiconpack.data.model.IconCategory
import com.nobodyperfecz.pidarkiconpack.data.model.IconItem
import com.nobodyperfecz.pidarkiconpack.util.drawableIdByName
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import org.xmlpull.v1.XmlPullParser

/**
 * Reads the two generated mapping files that *are* the icon pack: `res/xml/drawable.xml` (the
 * categorised icon list) and `res/xml/appfilter.xml` (the component -> drawable map).
 *
 * Both are produced by `scripts/generate_xmls.py` and must never be hand-edited, so this class only
 * ever reads them. Parsing is cheap but not free (appfilter.xml has ~1300 entries), so results are
 * parsed once and cached for the process lifetime.
 */
class IconPackRepository(private val context: Context) {

    private val mutex = Mutex()
    private var categoriesCache: List<IconCategory>? = null
    private var componentsCache: Map<String, String>? = null

    suspend fun categories(): List<IconCategory> =
        mutex.withLock {
            categoriesCache
                ?: withContext(Dispatchers.IO) { parseDrawableXml() }.also { categoriesCache = it }
        }

    suspend fun iconCount(): Int = categories().sumOf { it.icons.size }

    /** Every `package/activity` the pack themes. */
    suspend fun themedComponents(): Set<String> = componentDrawables().keys

    /** Every `package/activity` that [drawableName] is mapped to, in appfilter order. */
    suspend fun componentsFor(drawableName: String): List<String> =
        componentDrawables().filterValues { it == drawableName }.keys.toList()

    private suspend fun componentDrawables(): Map<String, String> =
        mutex.withLock {
            componentsCache
                ?: withContext(Dispatchers.IO) { parseAppfilterXml() }.also { componentsCache = it }
        }

    private fun parseDrawableXml(): List<IconCategory> {
        val categories = mutableListOf<IconCategory>()
        var title: String? = null
        var icons = mutableListOf<IconItem>()

        readXml(R.xml.drawable, Unit) { parser ->
            var event = parser.eventType
            while (event != XmlPullParser.END_DOCUMENT) {
                if (event == XmlPullParser.START_TAG) {
                    when (parser.name) {
                        "category" -> {
                            // A new header closes the previous block.
                            title?.let { categories += IconCategory(it, icons) }
                            title = parser.getAttributeValue(null, "title")
                            icons = mutableListOf()
                        }
                        "item" -> {
                            val name = parser.getAttributeValue(null, "drawable")
                            if (name != null) {
                                val id = drawableIdByName(context, name)
                                if (id != 0) icons += IconItem(name, id)
                            }
                        }
                    }
                }
                event = parser.next()
            }
        }
        title?.let { categories += IconCategory(it, icons) }
        return categories.filter { it.icons.isNotEmpty() }
    }

    /** `package/activity` -> drawable name, in file order. */
    private fun parseAppfilterXml(): Map<String, String> {
        // Entries look like: component="ComponentInfo{package/activity}" drawable="ic_foo"
        val components = linkedMapOf<String, String>()
        readXml(R.xml.appfilter, Unit) { parser ->
            var event = parser.eventType
            while (event != XmlPullParser.END_DOCUMENT) {
                if (event == XmlPullParser.START_TAG && parser.name == "item") {
                    val component = parser.getAttributeValue(null, "component")
                    val drawable = parser.getAttributeValue(null, "drawable")
                    if (
                        component != null &&
                            drawable != null &&
                            component.startsWith(PREFIX) &&
                            component.endsWith("}")
                    ) {
                        components[component.substring(PREFIX.length, component.length - 1)] =
                            drawable
                    }
                }
                event = parser.next()
            }
        }
        return components
    }

    /**
     * Runs [block] over a resource parser and always closes it. A malformed mapping file degrades
     * to whatever was collected so far rather than crashing the app.
     */
    private fun <T> readXml(resId: Int, empty: T, block: (XmlResourceParser) -> T): T {
        val parser = context.resources.getXml(resId)
        return try {
            block(parser)
        } catch (ignored: Exception) {
            empty
        } finally {
            parser.close()
        }
    }

    private companion object {
        const val PREFIX = "ComponentInfo{"
    }
}
