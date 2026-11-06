/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.contract

import java.io.File
import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * A prefilled issue must read like a hand-filed one, so the headings in the two builders have to
 * stay in step with the issue templates.
 */
class IssueTemplateContractTest {

    private fun templateHeadings(name: String) =
        File(Repo.root, ".github/ISSUE_TEMPLATE/$name").readLines().filter { it.startsWith("## ") }

    private fun builderHeadings(name: String) =
        File(Repo.root, "app/src/main/java/com/nobodyperfecz/pidarkiconpack/domain/$name")
            .readLines()
            .mapNotNull { Regex("""appendLine\("(## [^"]+)"\)""").find(it)?.groupValues?.get(1) }

    @Test
    fun theIconRequestMirrorsItsTemplate() {
        assertEquals(templateHeadings("icon_request.md"), builderHeadings("IconRequestBuilder.kt"))
    }

    @Test
    fun theIconChangeRequestMirrorsItsTemplate() {
        assertEquals(
            templateHeadings("icon_change.md"),
            builderHeadings("IconChangeRequestBuilder.kt"),
        )
    }
}
