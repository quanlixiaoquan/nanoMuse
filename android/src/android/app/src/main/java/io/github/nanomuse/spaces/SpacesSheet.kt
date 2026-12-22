package io.github.nanomuse.spaces

import androidx.compose.runtime.Composable
import com.openminis.app.ui.components.UrlPreviewSheet

// nanoMuse: musejiang spaces entry — hosted spaces list on the preset relay,
// opened in the existing WebView preview sheet.
const val SPACES_URL = "https://nano.yim2025.cc.cd/spaces/"

@Composable
fun SpacesSheet(onDismiss: () -> Unit) {
    UrlPreviewSheet(url = SPACES_URL, onDismiss = onDismiss)
}
