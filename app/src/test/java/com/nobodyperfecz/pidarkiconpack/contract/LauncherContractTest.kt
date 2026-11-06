/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.contract

import java.io.File
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.w3c.dom.Element

/** Names baked into launchers that have already applied the pack. Renaming one breaks them. */
class LauncherContractTest {

    private val manifest = Repo.xml(File(Repo.root, "app/src/main/AndroidManifest.xml"))

    private fun Element.children(tag: String): List<Element> {
        val nodes = getElementsByTagName(tag)
        return (0 until nodes.length).map { nodes.item(it) as Element }
    }

    private fun Element.names(tag: String) = children(tag).map { it.getAttribute("android:name") }

    @Test
    fun theMainActivityKeepsItsFullyQualifiedName() {
        val activities = manifest.elements("activity").map { it.getAttribute("android:name") }
        assertTrue(activities.toString(), ".activities.MainActivity" in activities)
        assertTrue(
            File(
                    Repo.root,
                    "app/src/main/java/com/nobodyperfecz/pidarkiconpack/activities/MainActivity.kt",
                )
                .isFile
        )
    }

    @Test
    fun theApplicationIdIsUnchanged() {
        val gradle = File(Repo.root, "app/build.gradle").readText()
        assertTrue(gradle.contains("applicationId 'com.nobodyperfecz.pidarkiconpack'"))
    }

    @Test
    fun theLauncherQueryIsDeclared() {
        val query =
            manifest.elements("queries").single().children("intent").filter {
                "android.intent.action.MAIN" in it.names("action")
            }
        assertEquals(1, query.size)
        assertTrue("android.intent.category.LAUNCHER" in query.single().names("category"))
    }

    @Test
    fun theThemePickerFiltersAreDeclared() {
        val actions = manifest.elements("intent-filter").flatMap { it.names("action") }.toSet()
        for (action in
            listOf(
                "org.adw.launcher.THEMES",
                "com.gau.go.launcherex.theme",
                "com.novalauncher.THEME",
                "home.solo.launcher.free.THEMES",
                "ginlemon.smartlauncher.THEMES",
                "ch.deletescape.lawnchair.ICONPACK",
                "com.sonymobile.home.ICON_PACK",
            )) {
            assertTrue(action, action in actions)
        }
    }
}
