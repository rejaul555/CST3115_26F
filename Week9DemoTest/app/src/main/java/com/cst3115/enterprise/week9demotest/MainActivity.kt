package com.cst3115.enterprise.week9demotest

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.localbroadcastmanager.content.LocalBroadcastManager
import com.cst3115.enterprise.week9demotest.ui.theme.Week9DemoTestTheme

class MainActivity : ComponentActivity() {
    private lateinit var broadcastReceiver: BroadcastReceiver
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Set up the broadcast receiver
        broadcastReceiver = object : BroadcastReceiver() {
            override fun onReceive(context: Context?, intent: Intent?) {
                // Handle the received broadcast
                val message = intent?.getStringExtra("message") ?: "No message received"
                Toast.makeText(context, "Received: $message", Toast.LENGTH_LONG).show()

            }
        }
        setContent {
            // Compose UI content
            BroadcastDemoScreen {
                // Call the function to send the broadcast when the button is clicked
                sendLocalBroadcast()
            }
        }
    }

    @Composable
    fun BroadcastDemoScreen(onSendBroadcast: () -> Unit) {
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.Center
        ) {
            // Button to trigger sending the broadcast
            Button(
                onClick = onSendBroadcast,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Send Broadcast")
            }
        }
    }

    // Function to send the local broadcast
    private fun sendLocalBroadcast() {
        val intent = Intent("com.example.localbroadcastdemo.CUSTOM_ACTION")
        intent.putExtra("message", "Hello from MainActivity")
        LocalBroadcastManager.getInstance(this).sendBroadcast(intent)
        Toast.makeText(this, "Broadcast Sent!", Toast.LENGTH_LONG).show()
    }


    override fun onStart() {
        super.onStart()
        // Define the IntentFilter with the custom action
        val intentFilter = IntentFilter("com.example.localbroadcastdemo.CUSTOM_ACTION")

        // for multiple actions
        val filter = IntentFilter().apply {
            addAction("com.example.ACTION_ONE")
            addAction("com.example.ACTION_TWO")
        }
        LocalBroadcastManager.getInstance(this).registerReceiver(broadcastReceiver, intentFilter)
    }

    // Unregister the BroadcastReceiver when the activity stops
    override fun onStop() {
        super.onStop()
        LocalBroadcastManager.getInstance(this).unregisterReceiver(broadcastReceiver)
    }
}