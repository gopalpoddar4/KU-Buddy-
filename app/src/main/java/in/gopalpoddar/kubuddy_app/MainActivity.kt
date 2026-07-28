package `in`.gopalpoddar.kubuddy_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import `in`.gopalpoddar.kubuddy_app.data.local.LocalDataSource
import `in`.gopalpoddar.kubuddy_app.data.local.dataStore
import `in`.gopalpoddar.kubuddy_app.data.remote.RemoteDataSource
import `in`.gopalpoddar.kubuddy_app.data.user.UserRepository
import `in`.gopalpoddar.kubuddy_app.db.AppDatabase
import `in`.gopalpoddar.kubuddy_app.navigation.App
import `in`.gopalpoddar.kubuddy_app.navigation.Routes
import `in`.gopalpoddar.kubuddy_app.screen.splash.SplashUiState
import `in`.gopalpoddar.kubuddy_app.screen.splash.SplashViewModel
import `in`.gopalpoddar.kubuddy_app.screen.splash.SplashViewModelFactory
import `in`.gopalpoddar.kubuddy_app.ui.theme.KUBuddyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val db = FirebaseDatabase.getInstance()
        val local = LocalDataSource(dataStore)
        val appDB = AppDatabase.getDatabase(this)
        val remote = RemoteDataSource(db)
        val userRepository = UserRepository(local,remote, appDB.studyMaterialDao())

        val splashViewModel:SplashViewModel by viewModels {
            SplashViewModelFactory(userRepository)
        }


        splashScreen.setKeepOnScreenCondition {
            splashViewModel.state is SplashUiState.Loading
        }

        setContent {
            KUBuddyTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    val currentState = splashViewModel.state
                    if (currentState !is SplashUiState.Loading){

                        val startDestination = if (currentState is SplashUiState.LoggedIn){
                            Routes.HOME
                        }else{
                            Routes.SIGNUP
                        }
                        App(
                            userRepository=userRepository,
                            startDestination = startDestination,
                            remote = remote,
                            dao = appDB.studyMaterialDao(),
                            local= local
                        )
                    }

                }
            }
        }
    }
}

