package `in`.gopalpoddar.kubuddy_app.screen.home

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import `in`.gopalpoddar.kubuddy_app.domain.repository.NoticeRepository
import `in`.gopalpoddar.kubuddy_app.domain.repository.UserPreferencesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HomeViewModel (
    private val userPreferencesRepository: UserPreferencesRepository,
    private val noticeRepository: NoticeRepository
): ViewModel(){

    private val _notice = MutableStateFlow("")
    val notice = _notice.asStateFlow()

    private val _semester = MutableStateFlow("")
    val semester = _semester.asStateFlow()



    init {
        getSemester()
        getNotice()
    }

    fun getSemester(){
        viewModelScope.launch {
            val semester = userPreferencesRepository.getSemester()
            _semester.value = semester
        }
    }
    fun changeSemesterInLocal(semester: String){
        viewModelScope.launch {
            userPreferencesRepository.changeSemesterInLocal(semester)
        }
    }

    fun getNotice(){
        viewModelScope.launch {
            try {
                val notice = noticeRepository.getNotice()
                if (notice != null) {
                    Log.d("NOTICE", notice)
                    _notice.value = notice
                }
            }catch (e: Exception){

            }
        }
    }




}