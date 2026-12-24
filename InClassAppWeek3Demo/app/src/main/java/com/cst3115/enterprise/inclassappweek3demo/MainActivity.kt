package com.cst3115.enterprise.inclassappweek3demo

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity(), View.OnClickListener {

    lateinit var  btnAdd: Button
    lateinit var  btnSub: Button
    lateinit var  btnMul: Button
    lateinit var  btnDiv: Button

    lateinit var etA: EditText
    lateinit var etB: EditText

    lateinit var resultOutput: TextView


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        btnAdd = findViewById(R.id.addButton)
        btnSub = findViewById(R.id.subtractButton)
        btnMul = findViewById(R.id.multiplyButton)
        btnDiv = findViewById(R.id.divButton)

        etA = findViewById(R.id.editTextNumber1)
        etB = findViewById(R.id.editTextNumber2)

        resultOutput = findViewById(R.id.textViewResult)

        btnAdd.setOnClickListener (this)
        btnSub.setOnClickListener (this)
        btnMul.setOnClickListener (this)
        btnDiv.setOnClickListener (this)
        
    }

    override fun onClick(v: View?) {
        val a = etA.text.toString().toDouble()
        val b = etB.text.toString().toDouble()

        var res = 0.0

        when (v?.id) {
            R.id.addButton -> {
                res = a+b
            }
            R.id.subtractButton -> {
                res = a-b
            }
            R.id.multiplyButton -> {
                res = a*b
            }
            R.id.divButton -> {
                res = a/b
            }
        }
        resultOutput.text = "$res"
    }
}