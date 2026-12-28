package com.personal.timeflow.presentation.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.personal.timeflow.presentation.components.TimeFlowBottomBar
import com.personal.timeflow.presentation.screens.activity.ActivitiesScreen
import com.personal.timeflow.presentation.screens.settings.SettingsScreen
import com.personal.timeflow.presentation.screens.statistics.StatisticsScreen
import com.personal.timeflow.presentation.screens.week.WeekScreen

@Composable
fun TimeFlowNavHost() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            TimeFlowBottomBar(currentRoute = currentRoute) { destination ->
                navController.navigate(destination.route) {
                    popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                    launchSingleTop = true
                    restoreState = true
                }
            }
        },
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = TimeFlowDestination.AGENDA.route,
            modifier = Modifier.padding(innerPadding),
        ) {
            composable(TimeFlowDestination.AGENDA.route) { WeekScreen() }
            composable(TimeFlowDestination.ACTIVITIES.route) { ActivitiesScreen() }
            composable(TimeFlowDestination.STATISTICS.route) { StatisticsScreen() }
            composable(TimeFlowDestination.SETTINGS.route) { SettingsScreen() }
        }
    }
}
