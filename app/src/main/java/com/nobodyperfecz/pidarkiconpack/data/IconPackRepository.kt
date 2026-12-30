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
 * Reads the generated `res/xml/drawable.xml` (the categorised icon list) and
 * `res/xml/appfilter.xml` (the component -> drawable map), each parsed once and cached.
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

    /** The title of the category that lists [icon], or empty when none does. */
    suspend fun categoryOf(icon: IconItem): String =
        categories().firstOrNull { icon in it.icons }?.title.orEmpty()

    /** Every `package/activity` the pack themes. */
    suspend fun themedComponents(): Set<String> = componentDrawables().keys

    /** The icon called [drawableName], or null when the app does not carry it. */
    fun icon(drawableName: String): IconItem? =
        drawableIdByName(context, drawableName)
            .takeIf { it != 0 }
            ?.let { IconItem(drawableName, it) }

    /** Every `package/activity` that [drawableName] is mapped to, in appfilter order. */
    suspend fun componentsFor(drawableName: String): List<String> =
        componentDrawables().filterValues { it == drawableName }.keys.toList()

    /** `package/activity` -> drawable name, for every component the pack themes. */
    suspend fun componentDrawables(): Map<String, String> =
        mutex.withLock {
            componentsCache
                ?: withContext(Dispatchers.IO) { parseAppfilterXml() }.also { componentsCache = it }
        }

    private fun parseDrawableXml(): List<IconCategory> {
        val categories = mutableListOf<IconCategory>()
        var title: String? = null
        var icons = mutableListOf<IconItem>()

        readXml(R.xml.drawable) { parser ->
            var event = parser.eventType
            while (event != XmlPullParser.END_DOCUMENT) {
                if (event == XmlPullParser.START_TAG) {
                    when (parser.name) {
                        "category" -> {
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
        val components = linkedMapOf<String, String>()
        readXml(R.xml.appfilter) { parser ->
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

    /** Runs [block] over a resource parser. A malformed file keeps what was read so far. */
    private fun readXml(resId: Int, block: (XmlResourceParser) -> Unit) {
        val parser = context.resources.getXml(resId)
        try {
            block(parser)
        } catch (ignored: Exception) {} finally {
            parser.close()
        }
    }

    private companion object {
        const val PREFIX = "ComponentInfo{"
    }
}
