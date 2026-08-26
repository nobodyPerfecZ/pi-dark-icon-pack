package com.nobodyperfecz.nobodydark.ui.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.nobodyperfecz.nobodydark.R
import com.nobodyperfecz.nobodydark.ui.components.StatTile
import com.nobodyperfecz.nobodydark.ui.components.Tile
import com.nobodyperfecz.nobodydark.util.openUrl
import com.nobodyperfecz.nobodydark.util.rememberHtmlText

/** A taste of the pack, shown above the numbers. */
private val showcase =
    listOf(
        R.drawable.ic_claude,
        R.drawable.ic_spotify,
        R.drawable.ic_whatsapp,
        R.drawable.ic_github,
        R.drawable.ic_gmail,
        R.drawable.ic_netflix,
        R.drawable.ic_instagram,
        R.drawable.ic_steam,
    )

@Composable
fun HomeScreen(viewModel: HomeViewModel, contentPadding: PaddingValues) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val donateUrl = stringResource(R.string.start_donate_url)

    Column(
        modifier =
            Modifier.fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(contentPadding)
                .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text(
            text = stringResource(R.string.home_title),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
        )
        Text(
            text = rememberHtmlText(R.string.home_description),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            for (icon in showcase) {
                Image(
                    painter = painterResource(icon),
                    contentDescription = null,
                    modifier = Modifier.size(36.dp),
                )
            }
        }

        StatTile(
            value = state.iconCount.toString(),
            description = stringResource(R.string.start_icon_count),
            modifier = Modifier.fillMaxWidth(),
        )

        state.coverage?.let { coverage ->
            StatTile(
                value = "${coverage.percent}%",
                description = stringResource(R.string.start_coverage),
                modifier = Modifier.fillMaxWidth(),
                progress = coverage.percent / 100f,
            )
            StatTile(
                value = coverage.missing.toString(),
                description = stringResource(R.string.start_missing_apps),
                modifier = Modifier.fillMaxWidth(),
            )
        }

        Tile(modifier = Modifier.fillMaxWidth(), onClick = { context.openUrl(donateUrl) }) {
            Text(
                text = stringResource(R.string.start_donate_title),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = stringResource(R.string.start_donate_desc),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}
