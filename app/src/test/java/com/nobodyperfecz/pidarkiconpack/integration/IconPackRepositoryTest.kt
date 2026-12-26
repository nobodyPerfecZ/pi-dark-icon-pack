/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.integration

import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.nobodyperfecz.pidarkiconpack.contract.Repo
import com.nobodyperfecz.pidarkiconpack.contract.elements
import com.nobodyperfecz.pidarkiconpack.data.IconPackRepository
import java.io.File
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

/** Parses the real generated resources, so a dropped entry shows up as a count mismatch. */
@RunWith(AndroidJUnit4::class)
class IconPackRepositoryTest {

    private val repository = IconPackRepository(ApplicationProvider.getApplicationContext())
    private val drawableXml = Repo.xml(File(Repo.res, "xml/drawable.xml"))
    private val appfilterXml = Repo.xml(File(Repo.res, "xml/appfilter.xml"))

    @Test
    fun everyListedIconIsLoaded() = runBlocking {
        assertEquals(
            drawableXml.elements("item").size,
            repository.categories().sumOf { it.icons.size },
        )
    }

    @Test
    fun categoriesKeepTheirFileOrder() = runBlocking {
        val titles = drawableXml.elements("category").map { it.getAttribute("title") }
        assertEquals(titles, repository.categories().map { it.title })
    }

    @Test
    fun everyIconResolvesToAResource() = runBlocking {
        val icons = repository.categories().flatMap { it.icons }
        assertTrue(icons.all { it.resId != 0 })
    }

    @Test
    fun everyComponentIsLoadedWithoutItsWrapper() = runBlocking {
        val expected =
            appfilterXml
                .elements("item")
                .map { it.getAttribute("component").removeSurrounding("ComponentInfo{", "}") }
                .toSet()
        assertEquals(expected, repository.themedComponents())
    }

    @Test
    fun componentsForListsEveryActivityOfADrawable() = runBlocking {
        val components = repository.componentsFor("ic_chrome")
        assertTrue(components.contains("com.android.chrome/com.android.chrome.Main"))
        assertTrue(components.size > 1)
    }

    @Test
    fun aDrawableWithNoMappingHasNoComponents() = runBlocking {
        assertEquals(emptyList<String>(), repository.componentsFor("ic_does_not_exist"))
    }
}
