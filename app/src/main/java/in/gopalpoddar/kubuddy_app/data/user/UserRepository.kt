package `in`.gopalpoddar.kubuddy_app.data.user

import android.util.Log
import `in`.gopalpoddar.kubuddy_app.data.local.LocalDataSource
import `in`.gopalpoddar.kubuddy_app.data.remote.RemoteDataSource
import `in`.gopalpoddar.kubuddy_app.db.dao.StudyMaterialDao

class UserRepository(
    private val local: LocalDataSource,
    private val remote: RemoteDataSource,
    private val dao: StudyMaterialDao
) {

    suspend fun getNotice(): String{
        val localNotice = local.getNoticeFromLocal()
        val noticeTime = local.getNoticeTime()
        val currentTime = System.currentTimeMillis()
        val diffTime = currentTime - noticeTime

        if (localNotice != null && diffTime <= 48*60*60*1000){
            return localNotice
        }

        local.addNoticeTime()
        val remoteNotice = remote.getNotice()
        local.saveNoticeInLocal(remoteNotice)
        Log.d("NOTICE",remoteNotice)
        return remoteNotice
    }

    suspend fun clearLocalData(){
        dao.deleteStudyMaterial()
    }

    suspend fun changeSemesterInLocal(semester: String){
        local.changeSemester(semester)
    }

    suspend fun getSemester(): String{
        return local.getSemester()
    }

}