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
import `in`.gopalpoddar.kubuddy_app.screen.home.HomeScreen
import `in`.gopalpoddar.kubuddy_app.screen.home.HomeViewModel
import `in`.gopalpoddar.kubuddy_app.screen.list.ListScreen
import `in`.gopalpoddar.kubuddy_app.screen.list.ListViewModel
import `in`.gopalpoddar.kubuddy_app.screen.onboarding.SemesterSelectionScreen
import `in`.gopalpoddar.kubuddy_app.screen.onboarding.SemesterSelectionViewModel
import `in`.gopalpoddar.kubuddy_app.screen.pdf.PDFScreen
import `in`.gopalpoddar.kubuddy_app.screen.pdf.PdfViewModel
import `in`.gopalpoddar.kubuddy_app.screen.settings.SettingScreen
import `in`.gopalpoddar.kubuddy_app.screen.settings.SettingViewModel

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

        composable(route = Routes.SEMESTER_SELECTION) {

            val viewModel: SemesterSelectionViewModel = viewModel(
                factory = viewModelFactory {
                    initializer { SemesterSelectionViewModel(appContainer.userPreferencesRepository) }
                }
            )
            SemesterSelectionScreen(
                onSuccess = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.SEMESTER_SELECTION) { inclusive = true }
                    }
                },
                viewModel = viewModel
            )
        }
        composable(route = Routes.HOME) {

            val viewModel: HomeViewModel = viewModel(
                factory = viewModelFactory {
                    initializer {
                        HomeViewModel(
                            appContainer.userPreferencesRepository,
                            appContainer.noticeRepository,
                            appContainer.recentPdfRepository
                        )
                    }
                }
            )
            HomeScreen(
                goToListScreen = { materialType, semester ->
                    navController.navigate(Routes.listRoute(materialType, semester))
                },
                viewModel = viewModel,
                goToSettings = {
                    navController.navigate(Routes.SETTINGS)
                },
                goToPdfScreen = {id,name->
                    navController.navigate(Routes.pdfRoute(id,name))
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
                materialType = materialType,
                semester = semester,
                viewModel = viewModel,
                goToPdfScreen = { pdfKey, pdfName ->
                    navController.navigate(Routes.pdfRoute(pdfKey, pdfName))
                },
                onBackPress = {
                    navController.popBackStack()
                }
            )
        }

        composable(route = Routes.PDF_WITH_ARGS, arguments = listOf(
            navArgument("pdfKey"){type = NavType.StringType},
            navArgument("pdfName"){type = NavType.StringType}
        )){
            val pdfKey = it.arguments?.getString("pdfKey").orEmpty()
            val pdfName = it.arguments?.getString("pdfName").orEmpty()

            val viewModel: PdfViewModel=viewModel(
                factory = viewModelFactory {
                    initializer {
                        PdfViewModel(
                            appContainer.recentPdfRepository
                        )
                    }
                }
            )
            PDFScreen(pdfKey, pdfName,viewModel)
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
                viewModel = viewModel,
                onBackPress = {
                    navController.popBackStack()
                }
            )
        }


    }

}