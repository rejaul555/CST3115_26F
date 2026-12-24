package com.cst3115.enterprise.week4demo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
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
import com.cst3115.enterprise.week4demo.ui.theme.Week4DemoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Week4DemoTheme {
                    Greeting()

            }
        }
    }
}

@Composable
fun Greeting( modifier: Modifier = Modifier) {
    var msg by remember { mutableStateOf("Welcome to 3115") }

    Column {
        Text(text = msg, modifier = modifier.padding(24.dp))
        Button(onClick = {msg= "BUtton Clicked"}) {
            Image(painterResource(R.drawable.beach), "A beach")
        }

    }

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Week4DemoTheme {
        Greeting()
    }
}