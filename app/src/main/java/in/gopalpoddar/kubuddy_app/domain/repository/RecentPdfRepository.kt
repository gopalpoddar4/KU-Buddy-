package `in`.gopalpoddar.kubuddy_app.domain.repository

import `in`.gopalpoddar.kubuddy_app.domain.model.PDFModel
import kotlinx.coroutines.flow.Flow

interface RecentPdfRepository {

    suspend fun insertRecentPdf(pdfModel: PDFModel)

    fun getRecentPdf(): Flow<List<PDFModel>>

}