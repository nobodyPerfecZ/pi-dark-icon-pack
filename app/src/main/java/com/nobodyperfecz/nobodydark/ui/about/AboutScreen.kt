package com.nobodyperfecz.nobodydark.ui.about

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.nobodyperfecz.nobodydark.BuildConfig
import com.nobodyperfecz.nobodydark.R
import com.nobodyperfecz.nobodydark.ui.components.Tile
import com.nobodyperfecz.nobodydark.util.openUrl
import com.nobodyperfecz.nobodydark.util.rememberHtmlText

@Composable
fun AboutScreen(contentPadding: PaddingValues, onOpenLicenses: () -> Unit) {
    val context = LocalContext.current
    var showChangelog by remember { mutableStateOf(false) }

    // The Play Store links are templates; the old dashboard expanded {{packageName}} itself.
    val rateLink = stringResource(R.string.rate_and_review_link, BuildConfig.APPLICATION_ID)
    val shareLink = stringResource(R.string.share_link, BuildConfig.APPLICATION_ID)
    val githubUrl = stringResource(R.string.about_github_url)
    val privacyLink = stringResource(R.string.privacy_policy_link)

    Column(
        modifier =
            Modifier.fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(contentPadding)
                .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Image(
            painter = painterResource(R.drawable.about_image),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxWidth().height(160.dp).clip(MaterialTheme.shapes.large),
        )

        Tile(modifier = Modifier.fillMaxWidth()) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Image(
                    painter = painterResource(R.drawable.profile_picture),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.size(88.dp).clip(CircleShape),
                )
                Spacer(Modifier.height(12.dp))
                Text(
                    text = stringResource(R.string.about_title),
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = rememberHtmlText(R.string.about_desc),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }

        LinkTile(R.string.about_github, R.string.about_github_desc) { context.openUrl(githubUrl) }
        LinkTile(R.string.about_rate, R.string.about_rate_desc) { context.openUrl(rateLink) }
        LinkTile(R.string.about_share, R.string.about_share_desc) { context.openUrl(shareLink) }
        LinkTile(R.string.about_changelog, R.string.about_changelog_desc) { showChangelog = true }
        LinkTile(R.string.nav_licenses, R.string.about_licenses_desc, onOpenLicenses)
        LinkTile(R.string.about_privacy, R.string.about_privacy_desc) {
            context.openUrl(privacyLink)
        }
    }

    if (showChangelog) {
        ChangelogDialog(onDismiss = { showChangelog = false })
    }
}

@Composable
private fun LinkTile(titleRes: Int, descRes: Int, onClick: () -> Unit) {
    Tile(modifier = Modifier.fillMaxWidth(), onClick = onClick) {
        Text(
            text = stringResource(titleRes),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface,
        )
        Spacer(Modifier.height(2.dp))
        Text(
            text = stringResource(descRes),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
