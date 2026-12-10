package `in`.gopalpoddar.kubuddy_app.core.util

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast

object AppIntentUtils {

    private const val FEEDBACK_EMAIL = "kubuddy.contact@gmail.com"
    private const val PLAY_STORE_URL =
        "https://play.google.com/store/apps/details?id=in.gopalpoddar.kubuddy_app"

    fun sendFeedbackEmail(context: Context) {
        val intent = Intent(Intent.ACTION_SENDTO).apply {
            data = Uri.parse("mailto:")
            putExtra(Intent.EXTRA_EMAIL, arrayOf(FEEDBACK_EMAIL))
            putExtra(Intent.EXTRA_SUBJECT, "Feedback for KU Buddy App")
            putExtra(Intent.EXTRA_TEXT, "My feedback is to..")
        }
        try {
            context.startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(context, e.message, Toast.LENGTH_SHORT).show()
        }
    }

    fun shareApp(context: Context, onError: () -> Unit = {}) {
        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            setPackage("com.whatsapp")
            putExtra(
                Intent.EXTRA_TEXT,
                "KU Buddy is now available in Play Store. Download Now $PLAY_STORE_URL"
            )
        }
        try {
            context.startActivity(shareIntent)
        } catch (e: Exception) {
            Toast.makeText(context, e.message, Toast.LENGTH_SHORT).show()
            onError()
        }
    }

    fun openYouTubeVideo(videoId: String, context: Context) {
        if (videoId.isNotBlank()) {
            val appIntent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("vnd.youtube:$videoId")
            )
            val webIntent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://www.youtube.com/watch?v=$videoId")
            )
            try {
                context.startActivity(appIntent)
            } catch (e: ActivityNotFoundException) {
                context.startActivity(webIntent)
            }
        } else {
            Toast.makeText(context, "Video link is not available", Toast.LENGTH_SHORT).show()
        }
    }
}
