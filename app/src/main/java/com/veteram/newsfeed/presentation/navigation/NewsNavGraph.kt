package com.veteram.newsfeed.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.veteram.newsfeed.presentation.screen.news.NewsScreen
import com.veteram.newsfeed.presentation.screen.oneNews.OneNewsScreen

object Routes {
    const val NEWS = "news"
    const val ONE_NEWS = "news/{id}"

    fun oneNews(id: Int): String = "news/$id"
}

@Composable
fun Navigations(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = Routes.NEWS
    ) {
        composable(Routes.NEWS) {
            NewsScreen(
                onNewsClick = { id ->
                    navController.navigate(Routes.oneNews(id))
                }
            )
        }

        composable(
            route = Routes.ONE_NEWS,
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) {
            OneNewsScreen(
                onBack = { navController.popBackStack() }
            )
        }
    }
}
