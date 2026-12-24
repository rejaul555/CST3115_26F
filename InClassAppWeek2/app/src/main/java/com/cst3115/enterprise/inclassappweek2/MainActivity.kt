package com.cst3115.enterprise.inclassappweek2

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity(), View.OnClickListener {

    lateinit var btn: Button
    lateinit var output: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        btn = findViewById(R.id.ExecuteButton)
        output = findViewById(R.id.outputText)

        btn.setOnClickListener (this)

    }

    override fun onClick(v: View?) {
        var res = "InClass App"
        output.setText(res)
    }
}