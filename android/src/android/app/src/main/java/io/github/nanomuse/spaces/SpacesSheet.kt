package io.github.nanomuse.spaces

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import com.openminis.app.ui.preview.WebPreviewBottomSheet
import com.openminis.app.ui.preview.rememberWebViewHolder
import io.github.nanomuse.cloud.NanoMuseCloud
import kotlinx.coroutines.delay
import org.json.JSONObject

// nanoMuse: musejiang spaces entry — hosted spaces list on the preset relay,
// opened in the existing WebView preview sheet. The account api key is
// injected into localStorage (spaces_key) so write actions work without
// asking the owner to paste a key.
const val SPACES_URL = "https://nano.yim2025.cc.cd/spaces/"

@Composable
fun SpacesSheet(onDismiss: () -> Unit) {
    val context = LocalContext.current
    val holder = rememberWebViewHolder(SPACES_URL)
    LaunchedEffect(holder) {
        val key = NanoMuseCloud.apiKey(context) ?: return@LaunchedEffect
        val quoted = JSONObject.quote(key)
        // Inject repeatedly while the sheet opens: the page reads the key on
        // load, and the first injection may land before it finishes. Reload
        // once after the key is in so the page picks it up.
        var reloaded = false
        repeat(10) {
            holder.webView.evaluateJavascript(
                "try{localStorage.setItem('spaces_key',$quoted)}catch(e){}",
                null,
            )
            if (!reloaded && !holder.isLoading) {
                reloaded = true
                holder.webView.reload()
            }
            delay(500)
        }
    }
    WebPreviewBottomSheet(
        holder = holder,
        onDismiss = {
            holder.destroy()
            onDismiss()
        },
    )
}
