package `in`.gopalpoddar.kubuddy_app.data.repository

import android.util.Log
import `in`.gopalpoddar.kubuddy_app.data.local.datastore.LocalDataSource
import `in`.gopalpoddar.kubuddy_app.data.local.db.dao.StudyMaterialDao
import `in`.gopalpoddar.kubuddy_app.data.local.db.mapper.mapToDomain
import `in`.gopalpoddar.kubuddy_app.data.local.db.mapper.mapToEntity
import `in`.gopalpoddar.kubuddy_app.data.remote.RemoteDataSource
import `in`.gopalpoddar.kubuddy_app.domain.model.ParentModel
import `in`.gopalpoddar.kubuddy_app.domain.repository.StudyMaterialRepository

class StudyMaterialRepositoryImpl(
    private val remoteDataSource: RemoteDataSource,
    private val dao: StudyMaterialDao,
    private val localDataSource: LocalDataSource
) : StudyMaterialRepository {

    override suspend fun getStudyMaterial(
        materialType: String,
        semester: String
    ): List<ParentModel> {
        val saveTime = localDataSource.getStudyMaterialTime()
        val currentTime = System.currentTimeMillis()
        val diffTime = currentTime - saveTime

        if (diffTime >= 2 * 60 * 60 * 1000) {
            dao.deleteStudyMaterial()
        }

        val localData = dao.getStudyMaterial(type = materialType, semester = semester)

        if (localData.isEmpty()) {
            val remoteData = remoteDataSource.getStudyMaterial(materialType, semester)
            val entityList = mapToEntity(remoteData, materialType, semester)
            dao.insertStudyMaterial(entityList)
            localDataSource.addStudyMaterialTime()
            Log.d("STUDYMATERIAL", "FROM REMOTE")
            return remoteData
        }
        Log.d("l", "FROM LOCAL")
        return mapToDomain(localData)
    }

    override suspend fun clearLocalData() {
        dao.deleteStudyMaterial()
    }
}
