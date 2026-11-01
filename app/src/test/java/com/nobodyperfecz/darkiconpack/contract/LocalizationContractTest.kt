package com.nobodyperfecz.darkiconpack.contract

import java.io.File
import org.junit.Assert.assertEquals
import org.junit.Test

class LocalizationContractTest {

    private fun strings(dir: String) =
        Repo.xml(File(Repo.res, "$dir/strings.xml")).elements("string")

    private fun faqSize(dir: String, array: String) =
        Repo.xml(File(Repo.res, "$dir/arrays_faq.xml"))
            .elements("string-array")
            .single { it.getAttribute("name") == array }
            .getElementsByTagName("item")
            .length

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

    @Test
    fun faqArraysStayIndexAlignedInEveryLocale() {
        val expected = faqSize("values", "faq_questions")
        for (dir in listOf("values", "values-de")) {
            assertEquals("$dir questions", expected, faqSize(dir, "faq_questions"))
            assertEquals("$dir answers", expected, faqSize(dir, "faq_answers"))
        }
    }
}
