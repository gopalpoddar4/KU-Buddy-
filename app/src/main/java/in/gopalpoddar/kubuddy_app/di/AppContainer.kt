package `in`.gopalpoddar.kubuddy_app.di

import android.content.Context
import com.google.firebase.database.FirebaseDatabase
import `in`.gopalpoddar.kubuddy_app.data.local.datastore.LocalDataSource
import `in`.gopalpoddar.kubuddy_app.data.local.datastore.dataStore
import `in`.gopalpoddar.kubuddy_app.data.local.db.AppDatabase
import `in`.gopalpoddar.kubuddy_app.data.local.db.dao.RecentPdfDao
import `in`.gopalpoddar.kubuddy_app.data.local.db.dao.StudyMaterialDao
import `in`.gopalpoddar.kubuddy_app.data.remote.RemoteDataSource
import `in`.gopalpoddar.kubuddy_app.data.repository.NoticeRepositoryImpl
import `in`.gopalpoddar.kubuddy_app.data.repository.RecentPdfRepositoryImpl
import `in`.gopalpoddar.kubuddy_app.data.repository.StudyMaterialRepositoryImpl
import `in`.gopalpoddar.kubuddy_app.data.repository.UserPreferencesRepositoryImpl
import `in`.gopalpoddar.kubuddy_app.domain.repository.NoticeRepository
import `in`.gopalpoddar.kubuddy_app.domain.repository.RecentPdfRepository
import `in`.gopalpoddar.kubuddy_app.domain.repository.StudyMaterialRepository
import `in`.gopalpoddar.kubuddy_app.domain.repository.UserPreferencesRepository

class AppContainer(context: Context) {

    private val appContext = context.applicationContext

    private val firebaseDatabase: FirebaseDatabase by lazy {
        FirebaseDatabase.getInstance()
    }

    private val remoteDataSource: RemoteDataSource by lazy {
        RemoteDataSource(firebaseDatabase)
    }

    private val localDataSource: LocalDataSource by lazy {
        LocalDataSource(appContext.dataStore)
    }

    private val appDatabase: AppDatabase by lazy {
        AppDatabase.getDatabase(appContext)
    }

    private val studyMaterialDao: StudyMaterialDao by lazy {
        appDatabase.studyMaterialDao()
    }

    private val recentPdfDao: RecentPdfDao by lazy {
        appDatabase.recentPdfDAo()
    }

    val studyMaterialRepository: StudyMaterialRepository by lazy {
        StudyMaterialRepositoryImpl(
            remoteDataSource = remoteDataSource,
            dao = studyMaterialDao,
            localDataSource = localDataSource
        )
    }

    val noticeRepository: NoticeRepository by lazy {
        NoticeRepositoryImpl(
            local = localDataSource,
            remote = remoteDataSource
        )
    }

    val userPreferencesRepository: UserPreferencesRepository by lazy {
        UserPreferencesRepositoryImpl(local = localDataSource)
    }

    val recentPdfRepository: RecentPdfRepository by lazy {
        RecentPdfRepositoryImpl(
            recentPdfDao = recentPdfDao
        )
    }
}
