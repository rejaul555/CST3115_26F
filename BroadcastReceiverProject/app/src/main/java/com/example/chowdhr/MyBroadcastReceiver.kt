package com.example.chowdhr

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.widget.Toast

open class MyBroadcastReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context?, intent: Intent?) {
        // Retrieve the message from the broadcast intent
        val message = intent?.getStringExtra("message") ?: "No message received"
        // Show a toast message when the broadcast is received
        Toast.makeText(context, "Received from class MyBroadcastReceiver: $message", Toast.LENGTH_LONG).show()
    }
}
