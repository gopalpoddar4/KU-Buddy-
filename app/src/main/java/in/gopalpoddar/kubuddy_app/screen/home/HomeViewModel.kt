package `in`.gopalpoddar.kubuddy_app.screen.home

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import `in`.gopalpoddar.kubuddy_app.data.user.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HomeViewModel (
    private val userRepository: UserRepository,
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
            val semester = userRepository.getSemester()
            _semester.value = semester
        }
    }
    fun changeSemesterInLocal(semester: String){
        viewModelScope.launch {
            userRepository.changeSemesterInLocal(semester)
        }
    }

    fun getNotice(){
        viewModelScope.launch {
            try {
                 val notice = userRepository.getNotice()
                Log.d("NOTICE", notice)
                _notice.value = notice
            }catch (e: Exception){

            }
        }
    }




}