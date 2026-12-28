package com.personal.timeflow

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.junit4.v2.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class NavigationTest {

    @get:Rule
    val rule = createAndroidComposeRule<MainActivity>()

    private fun assertSection(route: String) {
        rule.onNodeWithTag("screen_$route").assertIsDisplayed()
        rule.onNodeWithTag("nav_$route").assertIsSelected()
    }

    private fun open(route: String) {
        rule.onNodeWithTag("nav_$route").performClick()
        assertSection(route)
    }

    @Test
    fun startsOnAgenda() = assertSection("agenda")

    @Test
    fun opensEverySection() {
        listOf("activities", "statistics", "settings", "agenda").forEach(::open)
    }

    @Test
    fun backReturnsToAgenda() {
        open("activities")
        open("settings")
        rule.activityRule.scenario.onActivity { it.onBackPressedDispatcher.onBackPressed() }
        rule.waitForIdle()
        assertSection("agenda")
    }
}
