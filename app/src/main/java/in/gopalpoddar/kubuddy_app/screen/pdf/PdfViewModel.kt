package `in`.gopalpoddar.kubuddy_app.screen.pdf

import android.content.Context
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import `in`.gopalpoddar.kubuddy_app.domain.model.PDFModel
import `in`.gopalpoddar.kubuddy_app.domain.repository.RecentPdfRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okio.IOException
import java.io.File
import java.io.FileOutputStream
import java.net.URL

class PdfViewModel(
    private val recentPdfRepository: RecentPdfRepository
): ViewModel() {

    private val _uiState = MutableStateFlow<PdfUiState>(PdfUiState.Loading)
    val uiState: StateFlow<PdfUiState> = _uiState.asStateFlow()

    fun insertRecentPdf(pdfModel: PDFModel){
        viewModelScope.launch {
            recentPdfRepository.insertRecentPdf(pdfModel)
        }

    }

    fun downloadPdfIfNeeded(context: Context,url: String){
        viewModelScope.launch(Dispatchers.IO) {
            _uiState.value = PdfUiState.Loading

            try {
                val folder = File(context.filesDir,"pdfs")
                if (!folder.exists()) folder.mkdir()

                val fileName = url.hashCode().toString()
                val file = File(folder, "$fileName.pdf")

                if (file.exists() && file.length() > 50*1024) {
                    Log.d("FILE","File exist and return")
                    _uiState.value = PdfUiState.Success(file)
                    return@launch
                }
                else{
                    Log.d("FILE","File didn't exist")
                    file.delete()
                }


                val connection = URL(url).openConnection()
                connection.connectTimeout = 15000
                connection.readTimeout = 15000

                connection.setRequestProperty("Accept", "application/pdf")

                val input = connection.getInputStream()

                val tempFile = File(folder, "$fileName.temp")
                val output = FileOutputStream(tempFile)

                input.copyTo(output)

                output.flush()
                output.close()
                input.close()

                if (file.exists()) file.delete()


                val success = tempFile.renameTo(file)

                if (!success){
                    throw Exception("File rename failed")
                }

                if (file.length() < 50*1024){
                    throw Exception("Download file is too small (likely not PDF)")
                }

                val firstLine = file.inputStream().bufferedReader().use { it.readLine() }
                android.util.Log.d("PDF_DEBUG", "First line: $firstLine")
                android.util.Log.d("PDF_DEBUG", "File size: ${file.length()}")

                if (!firstLine.startsWith("%PDF")) {
                    throw Exception("Downloaded file is not a valid PDF")
                }


                _uiState.value = PdfUiState.Success(file)
            }catch (e: Exception){
                if (e is CancellationException) throw e

                if (e is IOException) _uiState.value = PdfUiState.Error(e.message ?: "Failed to load PDF")
                _uiState.value = PdfUiState.Error("Failed to load PDF. Check you internet connection.")
            }
        }
    }

}