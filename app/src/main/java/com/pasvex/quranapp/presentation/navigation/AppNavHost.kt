package com.pasvex.quranapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.pasvex.quranapp.presentation.screens.bookmarks.BookmarksScreen
import com.pasvex.quranapp.presentation.screens.search.SearchScreen
import com.pasvex.quranapp.presentation.screens.settings.SettingsScreen
import com.pasvex.quranapp.presentation.screens.splash.SplashScreen
import com.pasvex.quranapp.presentation.screens.surah_detail.SurahDetailScreen
import com.pasvex.quranapp.presentation.screens.surah_list.SurahListScreen

@Composable
fun AppNavHost() {
    val nav = rememberNavController()

    NavHost(
        navController = nav,
        startDestination = Routes.Splash
    ) {
        composable(Routes.Splash) {
            SplashScreen(
                onDone = {
                    nav.navigate(Routes.SurahList) {
                        popUpTo(Routes.Splash) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.SurahList) {
            SurahListScreen(
                onOpenSurah = { surahNumber ->
                    nav.navigate("${Routes.SurahDetail}/$surahNumber?ayah=-1")
                },
                onOpenSurahWithAyah = { s, a ->
                    nav.navigate("${Routes.SurahDetail}/$s?ayah=$a")
                },
                onOpenBookmarks = { nav.navigate(Routes.Bookmarks) },
                onOpenSearch = { nav.navigate(Routes.Search) },
                onOpenSettings = { nav.navigate(Routes.Settings) }
            )
        }

        composable(
            route = "${Routes.SurahDetail}/{surahNumber}?ayah={ayah}",
            arguments = listOf(
                navArgument("surahNumber") { type = NavType.IntType },
                navArgument("ayah") {
                    type = NavType.IntType
                    defaultValue = -1
                }
            )
        ) { backStack ->
            val surahNumber = backStack.arguments?.getInt("surahNumber") ?: 1
            val ayah = backStack.arguments?.getInt("ayah") ?: -1

            SurahDetailScreen(
                surahNumber = surahNumber,
                scrollToAyah = ayah,
                onBack = { nav.popBackStack() }
            )
        }


        composable(Routes.Bookmarks) {
            BookmarksScreen(
                onBack = { nav.popBackStack() },
                onOpenAyah = { surah,ayah ->
                    nav.navigate("${Routes.SurahDetail}/$surah?ayah=$ayah")
                }
            )
        }

        composable(Routes.Search) {
            SearchScreen(
                onBack = { nav.popBackStack() },
                onOpenAyah = { surah,ayah  ->
                    nav.navigate("${Routes.SurahDetail}/$surah?ayah=$ayah")
                }
            )
        }

        composable(Routes.Settings) {
            SettingsScreen(onBack = { nav.popBackStack() })
        }
    }
}
