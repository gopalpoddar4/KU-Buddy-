package `in`.gopalpoddar.kubuddy_app.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import `in`.gopalpoddar.kubuddy_app.di.AppContainer
import `in`.gopalpoddar.kubuddy_app.screen.auth.signup.SignupScreen
import `in`.gopalpoddar.kubuddy_app.screen.auth.signup.SignupViewModel
import `in`.gopalpoddar.kubuddy_app.screen.home.HomeScreen
import `in`.gopalpoddar.kubuddy_app.screen.home.HomeViewModel
import `in`.gopalpoddar.kubuddy_app.screen.list.ListScreen
import `in`.gopalpoddar.kubuddy_app.screen.list.ListViewModel
import `in`.gopalpoddar.kubuddy_app.screen.pdf.PDFScreen
import `in`.gopalpoddar.kubuddy_app.screen.settings.SettingScreen
import `in`.gopalpoddar.kubuddy_app.screen.settings.SettingViewModel
import java.net.URLDecoder

@Composable
fun App(
    appContainer: AppContainer,
    startDestination: String
){

    val navController = rememberNavController()


    NavHost(
        navController = navController,
        startDestination = startDestination,
        ){

        composable(route= Routes.SIGNUP) {

            val viewModel: SignupViewModel = viewModel(
                factory = viewModelFactory {
                    initializer { SignupViewModel(appContainer.userPreferencesRepository) }
                }
            )
            SignupScreen({
                navController.navigate(Routes.HOME){
                    popUpTo(Routes.SIGNUP){inclusive = true}
                }
            },
                viewModel
            )
        }
        composable(route = Routes.HOME) {

            val viewModel: HomeViewModel = viewModel(
                factory = viewModelFactory {
                    initializer {
                        HomeViewModel(
                            appContainer.userPreferencesRepository,
                            appContainer.noticeRepository
                        )
                    }
                }
            )
            HomeScreen(
                 {
                    materialType, semester ->
                    navController.navigate("list/$materialType/$semester")
                },
                viewModel,{
                    navController.navigate(Routes.SETTINGS)
                }
            )
        }

        composable (route = Routes.LIST_WITH_ARGS, arguments = listOf(
            navArgument("materialType"){type = NavType.StringType},
            navArgument("semester"){type = NavType.StringType}
        )){
            val materialType = it.arguments?.getString("materialType")
            val semester = it.arguments?.getString("semester")

            val viewModel: ListViewModel = viewModel(
                factory = viewModelFactory {
                    initializer {
                        ListViewModel(
                            appContainer.studyMaterialRepository,
                            materialType!!,
                            "sem$semester"
                        )
                    }
                }
            )
            ListScreen(
                materialType,
                semester,
                viewModel,{pdfkey, pdfName->
                    navController.navigate("pdf/{$pdfkey}/{$pdfName}")
                },{
                    navController.navigate(Routes.HOME){
                        popUpTo(Routes.HOME){inclusive = true}
                    }
                }
            )
        }

        composable(route = Routes.PDF_WITH_ARGS, arguments = listOf(
            navArgument("pdfkey"){type = NavType.StringType},
            navArgument("pdfName"){type = NavType.StringType}
        )){
            val pdfkey = it.arguments?.getString("pdfkey")
            val pdfName = it.arguments?.getString("pdfName")

            val url = URLDecoder.decode(
                it.arguments?.getString("pdfkey")?:"","UTF-8"
            )
            PDFScreen(url,pdfName?:"")
        }



        composable (route = Routes.SETTINGS){

            val viewModel: SettingViewModel = viewModel(
                factory = viewModelFactory {
                    initializer {
                        SettingViewModel(
                            appContainer.userPreferencesRepository,
                            appContainer.studyMaterialRepository
                        )
                    }
                }
            )
            SettingScreen(
                viewModel,{
                    navController.navigate(Routes.HOME){
                        popUpTo(Routes.HOME){inclusive = true}
                    }
                }
            )
        }


    }

}