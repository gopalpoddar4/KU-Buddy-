package `in`.gopalpoddar.kubuddy_app.data.repository

import android.util.Log
import `in`.gopalpoddar.kubuddy_app.data.local.datastore.LocalDataSource
import `in`.gopalpoddar.kubuddy_app.data.remote.RemoteDataSource
import `in`.gopalpoddar.kubuddy_app.domain.repository.NoticeRepository

class NoticeRepositoryImpl(
    private val local: LocalDataSource,
    private val remote: RemoteDataSource
) : NoticeRepository {

    override suspend fun getNotice(): String? {
        val localNotice = local.getNoticeFromLocal()
        val noticeTime = local.getNoticeTime()
        val currentTime = System.currentTimeMillis()
        val diffTime = currentTime - noticeTime

        if (localNotice != null && diffTime <= 2 * 60 * 60 * 1000) {
            return localNotice
        }

        return try {
            val remoteNotice = remote.getNotice()
            if (!remoteNotice.isNullOrBlank()) {
                local.saveNoticeInLocal(remoteNotice)
                local.addNoticeTime()
                Log.d("NOTICE", remoteNotice)
                remoteNotice
            } else {
                localNotice
            }
        } catch (e: Exception) {
            if (localNotice != null) {
                localNotice
            } else {
                throw e
            }
        }
    }
}
