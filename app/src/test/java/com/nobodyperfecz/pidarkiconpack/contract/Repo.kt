/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.contract

import java.io.File
import javax.xml.parsers.DocumentBuilderFactory
import org.w3c.dom.Document
import org.w3c.dom.Element

/** Files in the repository, whichever directory Gradle or the IDE runs the tests from. */
object Repo {
    val root: File =
        generateSequence(File("").absoluteFile) { it.parentFile }
            .first { File(it, "settings.gradle").isFile }

    val res = File(root, "app/src/main/res")
    val assets = File(root, "app/src/main/assets")

    fun xml(file: File): Document =
        DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(file)
}

fun Document.elements(tag: String): List<Element> {
    val nodes = getElementsByTagName(tag)
    return (0 until nodes.length).map { nodes.item(it) as Element }
}
