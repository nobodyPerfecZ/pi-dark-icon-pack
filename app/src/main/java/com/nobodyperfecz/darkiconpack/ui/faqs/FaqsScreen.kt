package com.nobodyperfecz.darkiconpack.ui.faqs

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.nobodyperfecz.darkiconpack.R
import com.nobodyperfecz.darkiconpack.ui.components.Tile

/**
 * Questions and answers are two index-aligned string arrays, the same discipline the old language
 * arrays used — adding a question means adding an answer at the same position, in every locale.
 */
@Composable
fun FaqsScreen(contentPadding: PaddingValues) {
    val context = LocalContext.current
    val faqs = remember {
        val questions = context.resources.getStringArray(R.array.faq_questions)
        val answers = context.resources.getStringArray(R.array.faq_answers)
        questions.zip(answers)
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(contentPadding),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        items(faqs.size) { index ->
            val (question, answer) = faqs[index]
            Tile(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = question,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    text = answer,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}
