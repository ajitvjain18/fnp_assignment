package com.ajitjain.fnp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ajitjain.fnp.ui.theme.FnpTheme
import com.ajitjain.fnp.view.DashboardScreen
import com.ajitjain.fnp.view.NotificationsSettingsScreen
import com.ajitjain.fnp.view.SingInScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FnpTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AppNavigation()
                }
            }
        }
    }
}
@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.LoginScreen.route
    ) {
        // Sign In Screen
        composable(Routes.LoginScreen.route) {
            SingInScreen(navHostController = navController)
        }

        // Dashboard Screen
        composable(Routes.DashBoardScreen.route) {
            DashboardScreen(navController)
        }
        //notificationScreen
        composable(Routes.NotificationScreen.route) {
            NotificationsSettingsScreen(navController)
        }
    }
}

sealed class Routes(val route:String){
    object LoginScreen: Routes("signIn")
    object DashBoardScreen: Routes("dashboard")
    object NotificationScreen: Routes("notifications")


}