package `in`.gopalpoddar.kubuddy_app.common

import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import `in`.gopalpoddar.kubuddy_app.R

@Composable
fun ShareApp(context: Context, onDismiss:()-> Unit){
    AlertDialog(
        onDismissRequest = {onDismiss()},
        title = { Text("Share App") },
        text = { Text("Share KU Buddy with your friends.")},
        confirmButton = {
            Button(
                onClick = {
                    //Share function logic
                    val shareIntent = Intent(Intent.ACTION_SEND)
                    shareIntent.type = "text/plain"
                    shareIntent.setPackage("com.whatsapp")
                    val message = "KU Buddy is now available in Play Store. Download Now https://play.google.com/store/apps/details?id=in.gopalpoddar.kubuddy_app"

                    shareIntent.putExtra(Intent.EXTRA_TEXT,message)

                    try {
                        context.startActivity(shareIntent)
                    }catch (e: Exception){
                        Toast.makeText(context,e.message, Toast.LENGTH_SHORT).show()
                        onDismiss()
                    }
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
        },

    )
}

