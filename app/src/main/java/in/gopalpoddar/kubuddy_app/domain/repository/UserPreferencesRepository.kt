package `in`.gopalpoddar.kubuddy_app.domain.repository

interface UserPreferencesRepository {
    suspend fun getSemester(): String
    suspend fun changeSemesterInLocal(semester: String)
}
