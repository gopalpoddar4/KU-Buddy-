package `in`.gopalpoddar.kubuddy_app.screen.auth.signup

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import `in`.gopalpoddar.kubuddy_app.data.auth.SignUpUiState
import `in`.gopalpoddar.kubuddy_app.data.user.UserRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SignupViewModel (
    private val userRepository: UserRepository
): ViewModel(){

    var uiState by mutableStateOf(SignUpUiState())
        private set

    fun onSemesterChange(value: String){
        uiState = uiState.copy(semester = value, semesterError = null)
    }


    fun signUp(errorMessage:(String)-> Unit){
        viewModelScope.launch {
            uiState = uiState.copy(isSuccess = false, isLoading = true)

            if(uiState.semester.isEmpty()){
                errorMessage("Please select semester")
                uiState = uiState.copy(isSuccess = false, isLoading = false)
                return@launch
            }

            userRepository.changeSemesterInLocal(uiState.semester)
            delay(500)

            val semester = userRepository.getSemester()

            if (!semester.equals("0") ){
                uiState = uiState.copy(isSuccess = true, isLoading = false)
            }else{
                errorMessage("Please select semester")
                uiState = uiState.copy(isSuccess = false, isLoading = false)
            }

        }
    }
}