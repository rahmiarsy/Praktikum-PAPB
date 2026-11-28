package ram.papb.praktikumpapb

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import ram.papb.praktikumpapb.data.remote.RetrofitClient
import ram.papb.praktikumpapb.data.remote.StudentRemoteDataSource
import ram.papb.praktikumpapb.data.repository.DefaultStudentRepository
import ram.papb.praktikumpapb.navigation.Routes
import ram.papb.praktikumpapb.ui.detail.DetailViewModel
import ram.papb.praktikumpapb.ui.home.HomeViewModel
import ram.papb.praktikumpapb.ui.screen.AboutScreen
import ram.papb.praktikumpapb.ui.screen.DetailScreen
import ram.papb.praktikumpapb.ui.screen.HomeScreen
import ram.papb.praktikumpapb.ui.screen.ProfileScreen

@Composable
fun MainScreen() {
    val remoteDataSource = remember { StudentRemoteDataSource(RetrofitClient.apiService) }
    val repository = remember { DefaultStudentRepository(remoteDataSource) }
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.HOME
    ) {
        composable(Routes.HOME) {
            val viewModel: HomeViewModel = viewModel(
                factory = HomeViewModel.factory(repository)
            )
            HomeScreen(
                uiState = viewModel.uiState,
                onSearchQueryChange = viewModel::onSearchQueryChange,
                onSearchClick = viewModel::searchStudents,
                onOpenDetail = { id ->
                    navController.navigate(Routes.detail(id))
                },
                onRetry = viewModel::loadStudents,
                onOpenProfile = {
                    navController.navigate(Routes.PROFILE)
                },
                onOpenAbout = {
                    navController.navigate(Routes.ABOUT)
                }
            )
        }
        composable(
            route = Routes.DETAIL,
            arguments = listOf(
                navArgument("studentId") { type = NavType.LongType }
            )
        ) { backStackEntry ->
            val studentId = backStackEntry.arguments?.getLong("studentId") ?: -1L
            val viewModel: DetailViewModel = viewModel(
                factory = DetailViewModel.factory(repository)
            )
            LaunchedEffect(studentId) {
                viewModel.loadStudent(studentId)
            }
            DetailScreen(
                uiState = viewModel.uiState,
                onBack = { navController.popBackStack() }
            )
        }
        composable(Routes.PROFILE) {
            ProfileScreen(
                onBack = { navController.popBackStack() }
            )
        }
        composable(Routes.ABOUT) {
            AboutScreen(
                onBack = { navController.popBackStack() }
            )
        }
    }
}