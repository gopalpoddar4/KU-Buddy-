package `in`.gopalpoddar.kubuddy_app.data.repository

import `in`.gopalpoddar.kubuddy_app.data.local.datastore.LocalDataSource
import `in`.gopalpoddar.kubuddy_app.domain.repository.UserPreferencesRepository
import kotlinx.coroutines.flow.Flow

class UserPreferencesRepositoryImpl(
    private val local: LocalDataSource
) : UserPreferencesRepository {

    override fun observeSemester(): Flow<String> {
        return local.semesterFlow
    }

    override suspend fun getSemester(): String {
        return local.getSemester()
    }

    override suspend fun changeSemesterInLocal(semester: String) {
        local.changeSemester(semester)
    }
}
