package `in`.gopalpoddar.kubuddy_app.screen.splash

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import `in`.gopalpoddar.kubuddy_app.domain.repository.UserPreferencesRepository
import kotlinx.coroutines.launch

class SplashViewModel (
    private val userPreferencesRepository: UserPreferencesRepository
): ViewModel(){
    var state by mutableStateOf<SplashUiState>(SplashUiState.Loading)
        private set

    init {
        checkUser()
    }

    private fun checkUser(){
        viewModelScope.launch {


            val semester = userPreferencesRepository.getSemester()

            state = if (!semester.equals("0")){
                SplashUiState.LoggedIn
            }else{
                SplashUiState.NotLoggedIn
            }
        }
    }
}