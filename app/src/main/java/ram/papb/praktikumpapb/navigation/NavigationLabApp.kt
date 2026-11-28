package ram.papb.praktikumpapb.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.google.android.gms.location.LocationServices
import ram.papb.praktikumpapb.data.local.DatabaseProvider
import ram.papb.praktikumpapb.data.location.DefaultLocationRepository
import ram.papb.praktikumpapb.data.preferences.UserPreferencesRepository
import ram.papb.praktikumpapb.data.remote.RetrofitClient
import ram.papb.praktikumpapb.data.remote.StudentRemoteDataSource
import ram.papb.praktikumpapb.data.repository.DefaultStudentRepository
import ram.papb.praktikumpapb.data.repository.FavoriteRepository
import ram.papb.praktikumpapb.ui.detail.DetailViewModel
import ram.papb.praktikumpapb.ui.favorites.FavoritesViewModel
import ram.papb.praktikumpapb.ui.home.HomeViewModel
import ram.papb.praktikumpapb.ui.location.LocationScreen
import ram.papb.praktikumpapb.ui.location.LocationViewModel
import ram.papb.praktikumpapb.ui.screen.AboutScreen
import ram.papb.praktikumpapb.ui.screen.DetailScreen
import ram.papb.praktikumpapb.ui.screen.FavoritesScreen
import ram.papb.praktikumpapb.ui.screen.HomeScreen
import ram.papb.praktikumpapb.ui.screen.ProfileScreen

@Composable
fun NavigationLabApp() {
    val context = LocalContext.current.applicationContext
    val remoteDataSource = remember { StudentRemoteDataSource(RetrofitClient.apiService) }
    val repository = remember { DefaultStudentRepository(remoteDataSource) }
    val preferencesRepository = remember { UserPreferencesRepository(context) }
    val favoriteRepository = remember {
        FavoriteRepository(DatabaseProvider.getDatabase(context).favoriteStudentDao())
    }
    val locationRepository = remember {
        DefaultLocationRepository(
            context = context,
            client = LocationServices.getFusedLocationProviderClient(context)
        )
    }
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.HOME
    ) {
        composable(Routes.HOME) {
            val viewModel: HomeViewModel = viewModel(
                factory = HomeViewModel.factory(repository, preferencesRepository)
            )
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()
            val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()

            HomeScreen(
                uiState = uiState,
                searchQuery = searchQuery,
                onSearchQueryChange = viewModel::onSearchQueryChange,
                onToggleSort = viewModel::toggleSortAscending,
                onRefresh = viewModel::refresh,
                onOpenDetail = { id ->
                    navController.navigate(Routes.detail(id))
                },
                onOpenFavorites = {
                    navController.navigate(Routes.FAVORITES)
                },
                onOpenLocation = {
                    navController.navigate(Routes.LOCATION)
                },
                onOpenProfile = {
                    navController.navigate(Routes.PROFILE)
                },
                onOpenAbout = {
                    navController.navigate(Routes.ABOUT)
                }
            )
        }
        composable(Routes.FAVORITES) {
            val viewModel: FavoritesViewModel = viewModel(
                factory = FavoritesViewModel.factory(favoriteRepository)
            )
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()

            FavoritesScreen(
                uiState = uiState,
                onOpenDetail = { id ->
                    navController.navigate(Routes.detail(id))
                },
                onBack = { navController.popBackStack() }
            )
        }
        composable(Routes.LOCATION) {
            val viewModel: LocationViewModel = viewModel(
                factory = LocationViewModel.factory(locationRepository)
            )
            LocationScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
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
                factory = DetailViewModel.factory(repository, favoriteRepository)
            )
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()

            LaunchedEffect(studentId) {
                viewModel.loadStudent(studentId)
            }
            DetailScreen(
                uiState = uiState,
                onToggleFavorite = viewModel::toggleFavorite,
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