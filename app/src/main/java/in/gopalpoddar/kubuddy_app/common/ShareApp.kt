package `in`.gopalpoddar.kubuddy_app.common

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import `in`.gopalpoddar.kubuddy_app.core.util.AppIntentUtils

@Composable
fun ShareApp(onDismiss: () -> Unit) {
    val context = LocalContext.current

    AlertDialog(
        onDismissRequest = { onDismiss() },
        title = { Text("Share App") },
        text = { Text("Share KU Buddy with your friends.") },
        confirmButton = {
            Button(
                onClick = {
                    AppIntentUtils.shareApp(context, onError = onDismiss)
                }
            ) {
                Text("Share")
            }
        },
        dismissButton = {
            TextButton(
                onClick = {
                    onDismiss()
                }
            ) {
                Text("Cancel")
            }
        }
    )
}

