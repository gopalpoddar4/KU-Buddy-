package `in`.gopalpoddar.kubuddy_app.screen.pdf

import android.app.Activity
import android.content.Context
import android.util.Log
import android.view.WindowManager
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import `in`.gopalpoddar.kubuddy_app.domain.model.PDFModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream
import java.net.URL

@Composable
fun PDFScreen(
    pdfKey: String,
    pdfName: String,
    viewModel: PdfViewModel
){
    val context = LocalContext.current

    viewModel.downloadPdfIfNeeded(context.applicationContext, pdfKey)
    val pdfState by viewModel.uiState.collectAsStateWithLifecycle()
    viewModel.insertRecentPdf(
        PDFModel(
            id = pdfKey,
            name = pdfName,
            url = pdfKey
        )
    )


    when(val state = pdfState){
        is PdfUiState.Loading ->{PdfLoadingAndError("PDF Loading...",error = false)}
        is PdfUiState.Success ->{
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background)
            ){
                PDFHeaderSection(pdfName)
                PdfView(state.file)
            }
        }
        is PdfUiState.Error ->{PdfLoadingAndError(state.error,true)}
    }


}