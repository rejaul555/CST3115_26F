package com.cst3115.enterprise.week4demo1test

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.cst3115.enterprise.week4demo1test.ui.theme.Week4Demo1TestTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Week4Demo1TestTheme {
                MessageDisplay()

            }
        }
    }
}

@Composable
fun MessageDisplay(modifier: Modifier = Modifier) {
    var msg by remember { mutableStateOf("Welcome to CST3115") }
    Column {
        Text(msg, modifier =modifier.padding(48.dp))
        Button(onClick = {msg ="Button Clicked"}) {
            Text("Change Message")
        }
        Image(painterResource(R.drawable.beach), "A beach",
            modifier = Modifier.width(200.dp).height(200.dp))

        Button(onClick = {msg ="Image Button Clicked"}) {
            Image(painterResource(R.drawable.beach), "A beach",
                modifier = Modifier.width(200.dp).height(200.dp))
        }

    }


}

@Preview(showBackground = true)
@Composable
fun MessageDisplayPreview() {
    Week4Demo1TestTheme {
        MessageDisplay()
    }
}