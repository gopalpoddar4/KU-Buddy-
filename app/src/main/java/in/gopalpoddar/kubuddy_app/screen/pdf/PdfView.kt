package `in`.gopalpoddar.kubuddy_app.screen.pdf

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.rajat.pdfviewer.compose.PdfRendererViewCompose
import java.io.File

@Composable
fun PdfView(
    file: File
){
    if(file.exists()){
        PdfRendererViewCompose(
            file = file,
            modifier = Modifier.fillMaxSize(),
        )
    }
}
