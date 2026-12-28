package com.personal.timeflow.presentation.navigation

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.personal.timeflow.R

enum class TimeFlowDestination(
    val route: String,
    @StringRes val label: Int,
    @DrawableRes val icon: Int,
) {
    AGENDA("agenda", R.string.nav_agenda, R.drawable.ic_agenda),
    ACTIVITIES("activities", R.string.nav_activities, R.drawable.ic_activities),
    STATISTICS("statistics", R.string.nav_statistics, R.drawable.ic_statistics),
    SETTINGS("settings", R.string.nav_settings, R.drawable.ic_settings),
}
