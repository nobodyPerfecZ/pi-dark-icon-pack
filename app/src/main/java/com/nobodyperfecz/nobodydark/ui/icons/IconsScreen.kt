package com.nobodyperfecz.nobodydark.ui.icons

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.nobodyperfecz.nobodydark.R
import com.nobodyperfecz.nobodydark.data.model.IconItem
import com.nobodyperfecz.nobodydark.ui.components.IconGridItem

@Composable
fun IconsScreen(viewModel: IconsViewModel, contentPadding: PaddingValues) {
    val categories by viewModel.categories.collectAsStateWithLifecycle()
    val query by viewModel.query.collectAsStateWithLifecycle()
    val shape by viewModel.iconShape.collectAsStateWithLifecycle()
    var preview by remember { mutableStateOf<IconItem?>(null) }

    Column(modifier = Modifier.fillMaxSize().padding(contentPadding)) {
        OutlinedTextField(
            value = query,
            onValueChange = viewModel::onQueryChange,
            singleLine = true,
            label = { Text(stringResource(R.string.icons_search_hint)) },
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
        )

        if (categories.isEmpty() && query.isNotBlank()) {
            Text(
                text = stringResource(R.string.icons_no_results),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth().padding(32.dp),
            )
            return@Column
        }

        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 76.dp),
            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp),
        ) {
            for (category in categories) {
                item(key = "header_${category.title}", span = { GridItemSpan(maxLineSpan) }) {
                    Text(
                        text = category.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(start = 6.dp, top = 16.dp, bottom = 8.dp),
                    )
                }
                items(category.icons, key = { "${category.title}_${it.drawableName}" }) { icon ->
                    IconGridItem(icon = icon, shape = shape, onClick = { preview = icon })
                }
            }
        }
    }

    preview?.let { IconPreviewDialog(icon = it, shape = shape, onDismiss = { preview = null }) }
}
