/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.contract

import java.io.File
import org.junit.Assert.assertEquals
import org.junit.Test

class LocalizationContractTest {

    private fun strings(dir: String) =
        Repo.xml(File(Repo.res, "$dir/strings.xml")).elements("string")

    @Test
    fun everyTranslatableStringHasAGermanCounterpart() {
        val english =
            strings("values")
                .filterNot { it.getAttribute("translatable") == "false" }
                .map { it.getAttribute("name") }
        val german = strings("values-de").map { it.getAttribute("name") }.toSet()
        assertEquals(emptyList<String>(), english.filterNot { it in german })
    }

    @Test
    fun germanHasNoStringsThatEnglishLacks() {
        val english = strings("values").map { it.getAttribute("name") }.toSet()
        val german = strings("values-de").map { it.getAttribute("name") }
        assertEquals(emptyList<String>(), german.filterNot { it in english })
    }
}
