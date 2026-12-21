package `in`.gopalpoddar.kubuddy_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.google.android.play.core.install.model.AppUpdateType
import `in`.gopalpoddar.kubuddy_app.core.util.InAppUpdateHandler
import `in`.gopalpoddar.kubuddy_app.navigation.App
import `in`.gopalpoddar.kubuddy_app.navigation.Routes
import `in`.gopalpoddar.kubuddy_app.screen.splash.SplashUiState
import `in`.gopalpoddar.kubuddy_app.screen.splash.SplashViewModel
import `in`.gopalpoddar.kubuddy_app.ui.theme.KUBuddyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val appContainer = (application as KUBuddyApplication).container

        val splashViewModel: SplashViewModel by viewModels {
            viewModelFactory {
                initializer { SplashViewModel(appContainer.userPreferencesRepository) }
            }
        }


        splashScreen.setKeepOnScreenCondition {
            splashViewModel.state is SplashUiState.Loading
        }

        setContent {
            KUBuddyTheme {
                InAppUpdateHandler(updateType = AppUpdateType.FLEXIBLE)
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    val currentState = splashViewModel.state
                    if (currentState !is SplashUiState.Loading){

                        val startDestination = if (currentState is SplashUiState.LoggedIn){
                            Routes.HOME
                        }else{
                            Routes.SEMESTER_SELECTION
                        }
                        App(
                            appContainer = appContainer,
                            startDestination = startDestination
                        )
                    }

                }
            }
        }
    }
}

