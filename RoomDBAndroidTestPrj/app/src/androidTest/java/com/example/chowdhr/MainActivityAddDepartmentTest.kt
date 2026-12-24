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
class MainActivityAddDepartmentTest {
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
    fun testAddDepartmentButtonAddsDepartment() {
        val scenario = ActivityScenario.launch(MainActivity::class.java)
        scenario.onActivity { activity ->
            activity.setTestRepository(fakeRepo)
        }
        // Type department name
        onView(withId(R.id.departmentNameEditText))
            .perform(typeText("Finance"), closeSoftKeyboard())
        // Click button
        onView(withId(R.id.addDepartmentButton))
            .perform(click())
        // Wait for lifecycleScope coroutines to finish
        InstrumentationRegistry.getInstrumentation().waitForIdleSync()
        // Verify fake repository updated
        assert(fakeRepo.departments.size == 1)
        assert(fakeRepo.departments[0].name == "Finance")
        // Verify UI updated
        onView(withId(R.id.displayDataTextView))
            .check(matches(withText(containsString("Finance"))))
    }
}
