/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.ui.faqs

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.nobodyperfecz.pidarkiconpack.R
import com.nobodyperfecz.pidarkiconpack.ui.components.TextBlock

private val FAQS =
    listOf(
        R.string.faq_apply_question to R.string.faq_apply_answer,
        R.string.faq_old_icon_question to R.string.faq_old_icon_answer,
        R.string.faq_missing_app_question to R.string.faq_missing_app_answer,
        R.string.faq_logo_mismatch_question to R.string.faq_logo_mismatch_answer,
        R.string.faq_launcher_support_question to R.string.faq_launcher_support_answer,
    )

@Composable
fun FaqsScreen(contentPadding: PaddingValues) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(contentPadding),
        contentPadding = PaddingValues(bottom = 16.dp),
    ) {
        items(FAQS) { (question, answer) ->
            TextBlock(title = stringResource(question), text = stringResource(answer))
        }
    }
}
