package com.cst3115.enterprise.chowdhr


import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.work.*
import com.example.techfix.data.TaskEntity
import com.example.techfix.data.TechFixDatabase
import com.example.techfix.repository.AuthRepository
import com.example.techfix.repository.TaskRepository
import com.example.techfix.worker.TaskRefreshWorker
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.tasks.CancellationTokenSource
import com.google.android.gms.maps.model.CameraPosition
import com.google.maps.android.compose.*
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.concurrent.TimeUnit

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val db = TechFixDatabase.get(this)
        val repo = TaskRepository(db.taskDao())
        val auth = AuthRepository(this)
        val vm = ViewModelProvider(this, TechFixViewModel.Factory(repo))[TechFixViewModel::class.java]
        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
            "techfix-task-refresh", ExistingPeriodicWorkPolicy.UPDATE,
            PeriodicWorkRequestBuilder<TaskRefreshWorker>(6, TimeUnit.HOURS)
                .setConstraints(Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build()).build()
        )
        setContent { MaterialTheme { TechFixApp(auth, vm) } }
    }
}

class TechFixViewModel(private val repository: TaskRepository) : ViewModel() {
    val tasks = repository.observeTasks().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    init { viewModelScope.launch { repository.seedIfEmpty() } }
    fun complete(task: TaskEntity, notes: String) { viewModelScope.launch { repository.complete(task, notes) } }
    class Factory(private val repository: TaskRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST") override fun <T : ViewModel> create(modelClass: Class<T>): T = TechFixViewModel(repository) as T
    }
}

@Composable
private fun TechFixApp(auth: AuthRepository, vm: TechFixViewModel) {
    var page by remember { mutableStateOf(if (auth.isLoggedIn()) "tasks" else "login") }
    when (page) {
        "register" -> AuthScreen(title = "Technician registration", submitLabel = "Register", showName = true,
            onSubmit = { name, email, pass -> if (auth.register(name, email, pass)) { page = "login"; "Registration successful. Please log in." } else "Registration failed. Use a new email and a password of at least 8 characters." },
            onSwitch = { page = "login" }, switchText = "Already registered? Sign in")
        "login" -> AuthScreen(title = "TechFix sign in", submitLabel = "Sign in", showName = false,
            onSubmit = { _, email, pass -> if (auth.login(email, pass)) { page = "tasks"; "Welcome to TechFix." } else "Invalid credentials. Register first or check your details." },
            onSwitch = { page = "register" }, switchText = "New technician? Register")
        else -> TaskHome(vm = vm, onLogout = { auth.logout(); page = "login" })
    }
}

@Composable
private fun AuthScreen(title: String, submitLabel: String, showName: Boolean, onSubmit: (String, String, String) -> String, onSwitch: () -> Unit, switchText: String) {
    var name by remember { mutableStateOf("") }; var email by remember { mutableStateOf("") }; var password by remember { mutableStateOf("") }; var message by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.Center) {
        Text(title, style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(20.dp))
        if (showName) OutlinedTextField(name, { name = it }, label = { Text("Full name") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(email, { email = it }, label = { Text("Company email") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(password, { password = it }, label = { Text("Password (8+ characters)") }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(12.dp))
        Button(onClick = { message = onSubmit(name, email, password) }, modifier = Modifier.fillMaxWidth()) { Text(submitLabel) }
        TextButton(onClick = onSwitch) { Text(switchText) }
        if (message.isNotBlank()) Text(message, style = MaterialTheme.typography.bodyMedium)
        Text("Prototype only: credentials are stored on this device. Connect a secure backend before production.", style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
private fun TaskHome(vm: TechFixViewModel, onLogout: () -> Unit) {
    val tasks by vm.tasks.collectAsState()
    var tab by remember { mutableStateOf("Tasks") }
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("TechFix Field Service", style = MaterialTheme.typography.headlineSmall)
            TextButton(onClick = onLogout) { Text("Log out") }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(selected = tab == "Tasks", onClick = { tab = "Tasks" }, label = { Text("Daily tasks") })
            FilterChip(selected = tab == "Map", onClick = { tab = "Map" }, label = { Text("Client map") })
            FilterChip(selected = tab == "Location", onClick = { tab = "Location" }, label = { Text("My location") })
        }
        Spacer(Modifier.height(8.dp))
        when (tab) {
            "Tasks" -> LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(tasks, key = { it.id }) { task -> TaskCard(task, onComplete = { notes -> vm.complete(task, notes) }) }
            }
            "Map" -> ClientMap(tasks)
            else -> CurrentLocationPanel()
        }
    }
}

@Composable
private fun TaskCard(task: TaskEntity, onComplete: (String) -> Unit) {
    var expanded by remember(task.id) { mutableStateOf(false) }
    var notes by remember(task.id) { mutableStateOf("") }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp)) {
            Text(task.clientName, style = MaterialTheme.typography.titleMedium)
            Text(task.address, style = MaterialTheme.typography.bodyMedium)
            Text(task.description, modifier = Modifier.padding(top = 6.dp))
            Text(if (task.completed) "Completed" else "Pending", color = if (task.completed) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error)
            if (!task.completed) {
                TextButton(onClick = { expanded = !expanded }) { Text(if (expanded) "Cancel" else "Mark complete") }
                if (expanded) {
                    OutlinedTextField(notes, { notes = it }, label = { Text("Completion notes") }, modifier = Modifier.fillMaxWidth())
                    Button(onClick = { onComplete(notes); expanded = false }, modifier = Modifier.padding(top = 8.dp)) { Text("Confirm completion") }
                }
            } else if (task.completionNotes.isNotBlank()) Text("Notes: ${task.completionNotes}")
        }
    }
}

@Composable
private fun ClientMap(tasks: List<TaskEntity>) {
    val first = tasks.firstOrNull()
    if (first == null) { Text("No client locations available yet."); return }
    val camera = rememberCameraPositionState { position = CameraPosition.fromLatLngZoom(com.google.android.gms.maps.model.LatLng(first.latitude, first.longitude), 12f) }
    GoogleMap(modifier = Modifier.fillMaxSize(), cameraPositionState = camera) {
        tasks.forEach { task -> Marker(state = MarkerState(position = com.google.android.gms.maps.model.LatLng(task.latitude, task.longitude)), title = task.clientName, snippet = task.address) }
    }
}

@Composable
private fun CurrentLocationPanel() {
    val context = LocalContext.current
    var locationText by remember { mutableStateOf("Location not requested yet.") }
    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { permissions ->
        if (permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true || permissions[Manifest.permission.ACCESS_COARSE_LOCATION] == true) fetchLocation(context) { locationText = it }
        else locationText = "Location permission denied. Enable it in Android Settings to continue."
    }
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Technician location", style = MaterialTheme.typography.titleLarge)
        Text(locationText)
        Button(onClick = {
            val fine = ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED
            val coarse = ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_COARSE_LOCATION) == PackageManager.PERMISSION_GRANTED
            if (fine || coarse) fetchLocation(context) { locationText = it }
            else launcher.launch(arrayOf(Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION))
        }) { Text("Get current location") }
        Text("Location is read only when you request it; this prototype does not track in the background.", style = MaterialTheme.typography.bodySmall)
    }
}

private fun fetchLocation(context: android.content.Context, result: (String) -> Unit) {
    val client = LocationServices.getFusedLocationProviderClient(context)
    try {
        client.getCurrentLocation(Priority.PRIORITY_BALANCED_POWER_ACCURACY, CancellationTokenSource().token)
            .addOnSuccessListener { location -> result(if (location == null) "Location unavailable. Check device location settings." else "Latitude: ${location.latitude}\nLongitude: ${location.longitude}") }
            .addOnFailureListener { result("Could not read location: ${it.localizedMessage ?: "unknown error"}") }
    } catch (_: SecurityException) { result("Location permission is required.") }
}
