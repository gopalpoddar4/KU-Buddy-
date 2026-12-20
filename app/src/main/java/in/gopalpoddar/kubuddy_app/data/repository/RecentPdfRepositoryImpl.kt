package `in`.gopalpoddar.kubuddy_app.data.repository

import `in`.gopalpoddar.kubuddy_app.data.local.db.dao.RecentPdfDao
import `in`.gopalpoddar.kubuddy_app.data.local.db.mapper.mapToPdfDomain
import `in`.gopalpoddar.kubuddy_app.data.local.db.mapper.mapToPdfEntity
import `in`.gopalpoddar.kubuddy_app.domain.model.PDFModel
import `in`.gopalpoddar.kubuddy_app.domain.repository.RecentPdfRepository
import kotlinx.coroutines.flow.Flow

class RecentPdfRepositoryImpl(
    private val recentPdfDao: RecentPdfDao
): RecentPdfRepository {
    override suspend fun insertRecentPdf(pdfModel: PDFModel) {
        val pdf = mapToPdfEntity(pdfModel)
        recentPdfDao.insertRecentPdf(pdf)
    }

    override fun getRecentPdf(): Flow<List<PDFModel>> {
        val pdfList = recentPdfDao.getRecentPdf()
        return mapToPdfDomain(pdfList)
    }
}