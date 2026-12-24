package com.cst3115.enterprise.week5apptest

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private  lateinit var repo: UserRepository
    private lateinit var uNameEditText: EditText
    private lateinit var uEmailEditText: EditText

    private lateinit var addUserBtn: Button
    private lateinit var displayDataTextView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        repo = UserRepository (this)
        uNameEditText = findViewById(R.id.userNameEditText)
        uEmailEditText  = findViewById(R.id.userEmailEditText)
        addUserBtn = findViewById(R.id.addUserButton)
        displayDataTextView = findViewById(R.id.displayDataTextView)
        addUserBtn.setOnClickListener { addUser() }

        displayData()
    }

    private  fun displayData(){
        lifecycleScope.launch {
            val employees = repo.getAllUsers()
            val displayText = buildString {
                append("Users:\n")
                employees.forEach {
                    append("${it.name} (${it.email})\n")
                }
            }
            displayDataTextView.text = displayText
        }
    }

    private fun addUser(){
        val name =uNameEditText.text.toString()
        val email = uEmailEditText.text.toString()
        if (name.isNotEmpty() && email.isNotEmpty()) {
            lifecycleScope.launch {
                repo.insertUserProfile(User(name=name, email=email))
                displayData()
            }
        }
    }



}