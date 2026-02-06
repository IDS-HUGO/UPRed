package com.hugodev.upred.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.hugodev.upred.UPRedApplication
import com.hugodev.upred.features.auth.presentation.screens.LoginScreen
import com.hugodev.upred.features.auth.presentation.screens.RegisterScreen
import com.hugodev.upred.features.auth.presentation.viewmodels.LoginViewModel
import com.hugodev.upred.features.auth.presentation.viewmodels.RegisterViewModel
import com.hugodev.upred.features.publicaciones.presentation.screens.PublicacionesListScreen
import com.hugodev.upred.features.publicaciones.presentation.screens.CreatePublicacionScreen
import com.hugodev.upred.features.publicaciones.presentation.screens.EditPublicacionScreen
import com.hugodev.upred.features.publicaciones.presentation.viewmodels.PublicacionesListViewModel
import com.hugodev.upred.features.publicaciones.presentation.viewmodels.CreatePublicacionViewModel
import com.hugodev.upred.features.publicaciones.presentation.viewmodels.EditPublicacionViewModel

@Composable
fun NavigationGraph(
    navController: NavHostController,
    application: UPRedApplication
) {
    val authRepository = application.appContainer.authRepository
    val publicacionRepository = application.appContainer.publicacionRepository
    val authSessionManager = application.appContainer.authSessionManager
    val startDestination = if (authSessionManager.getAccessToken().isNullOrBlank()) {
        Screen.Login.route
    } else {
        Screen.Home.route
    }
    
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Screen.Login.route) {
            val loginViewModel: LoginViewModel = viewModel(
                factory = LoginViewModelFactory(authRepository)
            )
            LoginScreen(
                viewModel = loginViewModel,
                onNavigateToRegister = {
                    navController.navigate(Screen.Register.route)
                },
                onLoginSuccess = { authToken ->
                    authSessionManager.saveToken(
                        accessToken = authToken.accessToken,
                        tokenType = authToken.tokenType
                    )
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }
        
        composable(Screen.Register.route) {
            val registerViewModel: RegisterViewModel = viewModel(
                factory = RegisterViewModelFactory(authRepository)
            )
            RegisterScreen(
                viewModel = registerViewModel,
                onNavigateToLogin = {
                    navController.popBackStack()
                },
                onRegisterSuccess = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Register.route) { inclusive = true }
                    }
                }
            )
        }
        
        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToPublicaciones = {
                    navController.navigate(Screen.PublicacionesList.route)
                },
                onLogout = {
                    authSessionManager.clear()
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Home.route) { inclusive = true }
                    }
                }
            )
        }
        
        composable(Screen.PublicacionesList.route) {
            val publicacionesListViewModel: PublicacionesListViewModel = viewModel(
                factory = PublicacionesListViewModelFactory(publicacionRepository)
            )
            val token = authSessionManager.getAccessToken()
            if (token.isNullOrBlank()) {
                LaunchedEffect(Unit) {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.PublicacionesList.route) { inclusive = true }
                    }
                }
            } else {
                PublicacionesListScreen(
                    token = token,
                    viewModel = publicacionesListViewModel,
                    onNavigateToCreate = {
                        navController.navigate(Screen.CreatePublicacion.route)
                    },
                    onNavigateToEdit = { publicacionId ->
                        navController.navigate(Screen.EditPublicacion.createRoute(publicacionId))
                    },
                    onNavigateToBack = {
                        navController.popBackStack()
                    }
                )
            }
        }
        
        composable(Screen.CreatePublicacion.route) {
            val createPublicacionViewModel: CreatePublicacionViewModel = viewModel(
                factory = CreatePublicacionViewModelFactory(publicacionRepository)
            )
            val token = authSessionManager.getAccessToken()
            if (token.isNullOrBlank()) {
                LaunchedEffect(Unit) {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.CreatePublicacion.route) { inclusive = true }
                    }
                }
            } else {
                CreatePublicacionScreen(
                    token = token,
                    viewModel = createPublicacionViewModel,
                    onNavigateBack = {
                        navController.popBackStack()
                    },
                    onSuccess = {
                        navController.popBackStack()
                    }
                )
            }
        }
        
        composable(Screen.EditPublicacion.route) { backStackEntry ->
            val publicacionId = backStackEntry.arguments?.getString("publicacionId")?.toIntOrNull() ?: 0
            val editPublicacionViewModel: EditPublicacionViewModel = viewModel(
                factory = EditPublicacionViewModelFactory(publicacionRepository)
            )
            val token = authSessionManager.getAccessToken()
            if (token.isNullOrBlank()) {
                LaunchedEffect(Unit) {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.EditPublicacion.route) { inclusive = true }
                    }
                }
            } else {
                EditPublicacionScreen(
                    token = token,
                    publicacionId = publicacionId,
                    viewModel = editPublicacionViewModel,
                    onNavigateBack = {
                        navController.popBackStack()
                    },
                    onSuccess = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}

@Composable
fun HomeScreen(
    onNavigateToPublicaciones: () -> Unit,
    onLogout: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "¡Bienvenido a UPRed!",
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Button(
                onClick = onNavigateToPublicaciones,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowForward,
                    contentDescription = "Continuar",
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Ver Publicaciones",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedButton(
                onClick = onLogout,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                Text(
                    text = "Cerrar sesion",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}
