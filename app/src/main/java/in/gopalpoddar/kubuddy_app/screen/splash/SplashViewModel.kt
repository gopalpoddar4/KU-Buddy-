package `in`.gopalpoddar.kubuddy_app.screen.splash

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import `in`.gopalpoddar.kubuddy_app.data.user.UserRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SplashViewModel (
    private val userRepository: UserRepository
): ViewModel(){
    var state by mutableStateOf<SplashUiState>(SplashUiState.Loading)
        private set

    init {
        checkUser()
    }

    private fun checkUser(){
        viewModelScope.launch {


            val semester = userRepository.getSemester()

            state = if (!semester.equals("0")){
                SplashUiState.LoggedIn
            }else{
                SplashUiState.NotLoggedIn
            }
        }
    }
}