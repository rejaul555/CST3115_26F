package com.example.roomdbjunittestprj

import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import io.mockk.*
import io.mockk.just
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.*
import org.junit.*
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class MainActivityTest {

    // Use Test Dispatcher for coroutines
    @OptIn(ExperimentalCoroutinesApi::class)
    private val dispatcher = StandardTestDispatcher()

    private lateinit var activity: MainActivity
    private lateinit var mockRepository: EmployeeRepository

    @OptIn(ExperimentalCoroutinesApi::class)
    @Before
    fun setup() {
        Dispatchers.setMain(dispatcher)

        // Create mock repository
        mockRepository = mockk(relaxed = true)

        // Launch activity
        val controller = Robolectric.buildActivity(MainActivity::class.java)
        activity = controller.setup().get()

        // Inject mock repository
        activity.repository = mockRepository
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    // -------------------------------------------------------
    // TEST 1 — Clicking Add Employee calls repository.insertEmployee()
    // -------------------------------------------------------
    @Test
    fun testAddEmployeeButtonAddsEmployee() = runTest {

        // Given user input
        val nameField = activity.findViewById<EditText>(R.id.employeeNameEditText)
        val emailField = activity.findViewById<EditText>(R.id.employeeEmailEditText)
        val addBtn = activity.findViewById<Button>(R.id.addEmployeeButton)

        nameField.setText("John Doe")
        emailField.setText("john@test.com")

        // Stub repository
        coEvery { mockRepository.insertEmployee(any()) } just Runs
        coEvery { mockRepository.getAllEmployees() } returns listOf(
            Employee(name = "John Doe", email = "john@test.com", departmentId = 1)
        )
        coEvery { mockRepository.getAllDepartments() } returns emptyList()

        // When clicking button
        addBtn.performClick()

        // Run lifecycleScope coroutine
        Shadows.shadowOf(activity.mainLooper).idle()
        dispatcher.scheduler.advanceUntilIdle()

        // Then verify insertion was requested
        coVerify {
            mockRepository.insertEmployee(match {
                it.name == "John Doe" && it.email == "john@test.com"
            })
        }

        // Verify UI updated
        val output = activity.findViewById<TextView>(R.id.displayDataTextView).text.toString()
        Assert.assertTrue(output.contains("John Doe"))
    }

    // -------------------------------------------------------
    // TEST 2 — Clicking Add Department calls repository.insertDepartment()
    // -------------------------------------------------------
    @Test
    fun testAddDepartmentButtonAddsDepartment() = runTest {

        val deptField = activity.findViewById<EditText>(R.id.departmentNameEditText)
        val deptBtn = activity.findViewById<Button>(R.id.addDepartmentButton)

        deptField.setText("Finance")

        // Stub repository
        coEvery { mockRepository.insertDepartment(any()) } just Runs
        coEvery { mockRepository.getAllEmployees() } returns emptyList()
        coEvery { mockRepository.getAllDepartments() } returns listOf(
            Department(name = "Finance")
        )

        // When clicking button
        deptBtn.performClick()

        // Run lifecycleScope coroutine
        Shadows.shadowOf(activity.mainLooper).idle()
        dispatcher.scheduler.advanceUntilIdle()

        // Verify DAO call
        coVerify { mockRepository.insertDepartment(match { it.name == "Finance" }) }

        // Verify UI updated
        val output = activity.findViewById<TextView>(R.id.displayDataTextView).text.toString()
        Assert.assertTrue(output.contains("Finance"))
    }

    // -------------------------------------------------------
    // TEST 3 — displayData() loads employees + departments into UI
    // -------------------------------------------------------
    @Test
    fun testDisplayDataShowsEmployeesAndDepartments() = runTest {

        coEvery { mockRepository.getAllEmployees() } returns listOf(
            Employee(name = "Alicia", email = "a@test.com", departmentId = 1)
        )

        coEvery { mockRepository.getAllDepartments() } returns listOf(
            Department(name = "HR")
        )

        // Call method
        activity.displayData()

        // Run lifecycleScope coroutine
        Shadows.shadowOf(activity.mainLooper).idle()
        dispatcher.scheduler.advanceUntilIdle()

        val output = activity.findViewById<TextView>(R.id.displayDataTextView).text.toString()

        Assert.assertTrue(output.contains("Alicia"))
        Assert.assertTrue(output.contains("HR"))
    }
}
