package com.example.tp_12___composant

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.closeSoftKeyboard
import androidx.test.espresso.action.ViewActions.typeText
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MainActivityEspressoTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun testInitialUIState() {
        // Verify initial view elements are displayed
        onView(withId(R.id.editTextName)).check(matches(isDisplayed()))
        onView(withId(R.id.buttonClick)).check(matches(isDisplayed()))
        onView(withId(R.id.textViewGreeting)).check(matches(isDisplayed()))
        onView(withId(R.id.textViewGreeting)).check(matches(withText("Bienvenue !")))
    }

    @Test
    fun testGreetingWorkflowWithValidName() {
        // Type a name in EditText and close soft keyboard
        onView(withId(R.id.editTextName)).perform(typeText("Alice"), closeSoftKeyboard())

        // Click the validate button
        onView(withId(R.id.buttonClick)).perform(click())

        // Verify the greeting text updates correctly
        onView(withId(R.id.textViewGreeting)).check(matches(withText("Bonjour, Alice !")))
    }

    @Test
    fun testGreetingWorkflowWithEmptyName() {
        // Click the validate button without entering a name
        onView(withId(R.id.buttonClick)).perform(click())

        // Verify the warning message appears
        onView(withId(R.id.textViewGreeting)).check(matches(withText("Veuillez entrer un nom !")))
    }
}
