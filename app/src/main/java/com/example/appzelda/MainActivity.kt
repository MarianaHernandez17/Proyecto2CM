package com.example.appzelda

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.appzelda.data.Category
import com.example.appzelda.ui.*
import com.example.appzelda.ui.theme.AppZeldaTheme

private object Routes {
    const val LOGIN = "login"
    const val HOME = "home"
    const val LIST = "list/{category}"
    const val DETAIL = "detail/{category}/{id}"
    fun list(c: Category) = "list/${c.name}"
    fun detail(c: Category, id: Int) = "detail/${c.name}/$id"
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppZeldaTheme {
                Surface(color = MaterialTheme.colorScheme.background) { AppNavigation() }
            }
        }
    }
}

@Composable
private fun AppNavigation() {
    val nav = rememberNavController()
    val vm: CompendiumViewModel = viewModel()   // compartido por todas las pantallas

    NavHost(navController = nav, startDestination = Routes.LOGIN) {
        composable(Routes.LOGIN) {
            LoginScreen(onLoginSuccess = {
                nav.navigate(Routes.HOME) { popUpTo(Routes.LOGIN) { inclusive = true } }
            })
        }
        composable(Routes.HOME) {
            HomeScreen(onCategoryClick = { nav.navigate(Routes.list(it)) })
        }
        composable(
            Routes.LIST,
            arguments = listOf(navArgument("category") { type = NavType.StringType })
        ) { backStack ->
            val category = Category.valueOf(backStack.arguments!!.getString("category")!!)
            EntryListScreen(
                category = category,
                viewModel = vm,
                onEntryClick = { nav.navigate(Routes.detail(category, it.id)) },
                onBack = { nav.popBackStack() }
            )
        }
        composable(
            Routes.DETAIL,
            arguments = listOf(
                navArgument("category") { type = NavType.StringType },
                navArgument("id") { type = NavType.IntType }
            )
        ) { backStack ->
            val category = Category.valueOf(backStack.arguments!!.getString("category")!!)
            val id = backStack.arguments!!.getInt("id")
            DetailScreen(category, id, vm, onBack = { nav.popBackStack() })
        }
    }
}