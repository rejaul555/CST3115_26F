package com.example.chowdhr

import androidx.test.core.app.ActivityScenario
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.hamcrest.CoreMatchers.containsString
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MainActivityAddEmployeeTest {
    private val fakeRepo = FakeEmployeeRepository()
    @Before
    fun setup() {
        fakeRepo.employees.clear()
        fakeRepo.departments.clear()
    }

    @After
    fun teardown() {
        fakeRepo.employees.clear()
        fakeRepo.departments.clear()
    }

    @Test
    fun testAddEmployeeButtonAddsEmployee() {
        // Launch the activity
        val scenario = ActivityScenario.launch(MainActivity::class.java)
        scenario.onActivity { activity ->
            // inject fake repository
            activity.setTestRepository(fakeRepo)
        }
        // Fill in input fields
        onView(withId(R.id.employeeNameEditText))
            .perform(typeText("John Doe"), closeSoftKeyboard())

        onView(withId(R.id.employeeEmailEditText))
            .perform(typeText("john@test.com"), closeSoftKeyboard())

        // Click button
        onView(withId(R.id.addEmployeeButton))
            .perform(click())

        // Wait for UI thread & lifecycleScope coroutines to update displayDataTextView
        InstrumentationRegistry.getInstrumentation().waitForIdleSync()

        // Verify repository was updated
        assert(fakeRepo.employees.size == 1)
        assert(fakeRepo.employees[0].name == "John Doe")

        // Verify UI updated
        onView(withId(R.id.displayDataTextView))
            .check(matches(withText(containsString("John Doe (john@test.com)"))))
    }
}
