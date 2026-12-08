package `in`.gopalpoddar.kubuddy_app.domain.repository

interface NoticeRepository {
    suspend fun getNotice(): String?
}
