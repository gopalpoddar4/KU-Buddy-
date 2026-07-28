package `in`.gopalpoddar.kubuddy_app.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import `in`.gopalpoddar.kubuddy_app.data.local.LocalDataSource
import `in`.gopalpoddar.kubuddy_app.data.remote.RemoteDataSource
import `in`.gopalpoddar.kubuddy_app.data.user.UserRepository
import `in`.gopalpoddar.kubuddy_app.db.dao.StudyMaterialDao
import `in`.gopalpoddar.kubuddy_app.screen.auth.signup.SignupScreen
import `in`.gopalpoddar.kubuddy_app.screen.auth.signup.SignupViewModel
import `in`.gopalpoddar.kubuddy_app.screen.auth.signup.SignupViewModelFactory
import `in`.gopalpoddar.kubuddy_app.screen.home.HomeScreen
import `in`.gopalpoddar.kubuddy_app.screen.home.HomeViewModel
import `in`.gopalpoddar.kubuddy_app.screen.home.HomeViewModelFactory
import `in`.gopalpoddar.kubuddy_app.screen.list.ListRepository
import `in`.gopalpoddar.kubuddy_app.screen.list.ListScreen
import `in`.gopalpoddar.kubuddy_app.screen.list.ListViewModel
import `in`.gopalpoddar.kubuddy_app.screen.list.ListViewModelFactory
import `in`.gopalpoddar.kubuddy_app.screen.pdf.PDFScreen
import `in`.gopalpoddar.kubuddy_app.screen.settings.SettingScreen
import `in`.gopalpoddar.kubuddy_app.screen.settings.SettingViewModel
import `in`.gopalpoddar.kubuddy_app.screen.settings.SettingViewModelFactory
import java.net.URLDecoder

@Composable
fun App(
    userRepository: UserRepository,
    startDestination: String,
    remote: RemoteDataSource,
    dao: StudyMaterialDao,
    local: LocalDataSource
){

    val navController = rememberNavController()


    NavHost(
        navController = navController,
        startDestination = startDestination,
        ){

        composable(route= Routes.SIGNUP) {

            val viewModel: SignupViewModel=viewModel(
                factory = SignupViewModelFactory(userRepository)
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
                factory = HomeViewModelFactory(userRepository)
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

            val listRepository = ListRepository(remote,materialType!!,"sem$semester",dao,local)

            val viewModel: ListViewModel = viewModel(
                factory = ListViewModelFactory(listRepository)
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
                factory = SettingViewModelFactory(userRepository)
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