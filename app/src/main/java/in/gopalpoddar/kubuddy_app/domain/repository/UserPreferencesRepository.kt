package `in`.gopalpoddar.kubuddy_app.domain.repository

import kotlinx.coroutines.flow.Flow

interface UserPreferencesRepository {
    fun observeSemester(): Flow<String>
    suspend fun getSemester(): String
    suspend fun changeSemesterInLocal(semester: String)
}
