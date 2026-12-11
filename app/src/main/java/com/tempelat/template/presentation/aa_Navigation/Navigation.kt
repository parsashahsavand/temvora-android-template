package com.example.jade.presentation.aa_Navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.tempelat.template.presentation.screens.about.About
import com.tempelat.template.presentation.screens.support.Support
import com.tempelat.template.presentation.screens.home.Home
import com.tempelat.template.presentation.screens.offline.Offline
import com.tempelat.template.presentation.screens.settings.Settings

@Composable
fun Navigation(
    navController: NavHostController,
) {
    NavHost(
        navController = navController,
        startDestination = Home
    ) {
        composable<Home> {
            Home(navController)
        }

        composable<Support> {
            Support(navController)
        }

        composable<About> {
            About(navController)
        }

        composable<Settings> {
            Settings(navController)
        }
    }
}
