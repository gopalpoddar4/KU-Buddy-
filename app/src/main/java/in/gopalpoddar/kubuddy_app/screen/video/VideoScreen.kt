package `in`.gopalpoddar.kubuddy_app.screen.video

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast

fun openYoutubeInCustomTab(
    videoId: String,
    context: Context
){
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
        // 3. User feedback when data fetched from API/Database has a missing URL
        Toast.makeText(context, "Video link is not available", Toast.LENGTH_SHORT).show()

    }

}