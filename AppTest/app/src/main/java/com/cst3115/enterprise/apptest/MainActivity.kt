package com.cst3115.enterprise.apptest

import android.icu.util.Output
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity() {

    lateinit var btn: Button
    lateinit var output: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        btn = findViewById(R.id.executeButton)
        output = findViewById(R.id.output)
        btn.setOnClickListener () {
            test()
        }


    }

    fun test(){
        var result = "Welcome to Kotlin "
        output.setText(result)
    }


}