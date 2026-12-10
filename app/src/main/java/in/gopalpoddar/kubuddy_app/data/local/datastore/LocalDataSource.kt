package `in`.gopalpoddar.kubuddy_app.data.local.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import `in`.gopalpoddar.kubuddy_app.data.local.datastore.PreferencesKeys.NOTICE
import `in`.gopalpoddar.kubuddy_app.data.local.datastore.PreferencesKeys.NOTICE_TIME
import `in`.gopalpoddar.kubuddy_app.data.local.datastore.PreferencesKeys.SEM
import `in`.gopalpoddar.kubuddy_app.data.local.datastore.PreferencesKeys.STUDY_MATERIAL_TIME
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

class LocalDataSource(private val dataStore: DataStore<Preferences>) {
    suspend fun saveNoticeInLocal(notice: String) {
        dataStore.edit {
            it[NOTICE] = notice
        }
    }

    suspend fun addNoticeTime() {
        dataStore.edit {
            it[NOTICE_TIME] = System.currentTimeMillis()
        }
    }

    suspend fun getNoticeTime(): Long {
        val pref = dataStore.data.first()
        val noticeTime = pref[NOTICE_TIME]
        return noticeTime ?: 5444
    }

    suspend fun addStudyMaterialTime() {
        dataStore.edit {
            it[STUDY_MATERIAL_TIME] = System.currentTimeMillis()
        }
    }

    suspend fun getStudyMaterialTime(): Long {
        val pref = dataStore.data.first()
        val studyMaterialTime = pref[STUDY_MATERIAL_TIME]
        return studyMaterialTime ?: 5444
    }

    suspend fun getNoticeFromLocal(): String? {
        val pref = dataStore.data.first()
        return pref[NOTICE]
    }

    suspend fun changeSemester(semester: String) {
        dataStore.edit {
            it[SEM] = semester
        }
    }

    val semesterFlow: Flow<String> = dataStore.data.map { pref ->
        pref[SEM] ?: "0"
    }

    suspend fun getSemester(): String {
        val pref = dataStore.data.first()
        val semester = pref[SEM]

        return if (semester != null) {
            semester
        } else {
            "0"
        }
    }
}
