/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.contract

import java.io.File
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** The generated files are the product, and a mismatch in them fails silently on the launcher. */
class GeneratedMappingsContractTest {

    private val listedIcons =
        Repo.xml(File(Repo.res, "xml/drawable.xml")).elements("item").map {
            it.getAttribute("drawable")
        }

    private val mappings =
        Repo.xml(File(Repo.res, "xml/appfilter.xml")).elements("item").map {
            it.getAttribute("component") to it.getAttribute("drawable")
        }

    private fun png(name: String) = File(Repo.res, "drawable-nodpi/$name.png")

    @Test
    fun launcherAndAppCopiesAreIdentical() {
        for (name in listOf("appfilter.xml", "drawable.xml", "theme_resources.xml")) {
            assertArrayEquals(
                name,
                File(Repo.res, "xml/$name").readBytes(),
                File(Repo.assets, name).readBytes(),
            )
        }
    }

    @Test
    fun everyListedIconHasADrawable() {
        assertEquals(emptyList<String>(), listedIcons.filterNot { png(it).isFile })
    }

    @Test
    fun everyMappedDrawableExists() {
        assertEquals(
            emptyList<String>(),
            mappings.map { it.second }.distinct().filterNot { png(it).isFile },
        )
    }

    @Test
    fun everyMappingIsAWellFormedComponent() {
        val shape = Regex("""ComponentInfo\{[^/{}]+/[^/{}]+\}""")
        assertEquals(emptyList<String>(), mappings.map { it.first }.filterNot(shape::matches))
    }

    @Test
    fun noComponentMapsToTwoDrawables() {
        val conflicts =
            mappings.distinct().groupBy { it.first }.filterValues { it.size > 1 }.keys.toList()
        assertEquals(emptyList<String>(), conflicts)
    }

    @Test
    fun thePackIsNotEmpty() {
        assertTrue(listedIcons.isNotEmpty())
        assertTrue(mappings.isNotEmpty())
    }
}
