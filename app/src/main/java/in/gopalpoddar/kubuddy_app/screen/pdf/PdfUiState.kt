package `in`.gopalpoddar.kubuddy_app.screen.pdf

import java.io.File

sealed class PdfUiState {
    data object Loading: PdfUiState()
    data class Success(val file: File): PdfUiState()
    data class Error(val error: String): PdfUiState()
}