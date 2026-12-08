package `in`.gopalpoddar.kubuddy_app.domain.repository

import `in`.gopalpoddar.kubuddy_app.domain.model.ParentModel

interface StudyMaterialRepository {
    suspend fun getStudyMaterial(materialType: String, semester: String): List<ParentModel>
    suspend fun clearLocalData()
}
