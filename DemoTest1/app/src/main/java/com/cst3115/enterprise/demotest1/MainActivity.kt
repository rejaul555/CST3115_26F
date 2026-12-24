package com.cst3115.enterprise.demotest1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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
import com.cst3115.enterprise.demotest1.ui.theme.DemoTest1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DemoTest1Theme {
                MessageCard (Message("Android", "Jetpack Compose"))
            }
        }
    }
}

data class Message(val aut:String, val body: String)

@Composable
fun  MessageCard(msg: Message){
    Row {
        Column {
            Text(text = msg.aut)
            Text(text = msg.body)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MessageCardPreview(){
    DemoTest1Theme {
        MessageCard (Message("Android", "Jetpack Compose"))
    }
}


@Composable
fun Greeting(modifier: Modifier = Modifier) {
    var msg by remember { mutableStateOf("Welcome to CST3115") }

    Column {
        Text(text = msg, modifier = modifier.padding(48.dp))
        Button(onClick = {msg="Button Clicked"}) {
            Text("Change Message")
        }
        Image(painterResource(R.drawable.beach), "A beach")
        Button(onClick = {msg="Button Clicked"}) {
            Image(painterResource(R.drawable.beach), "A beach")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    DemoTest1Theme {
        Greeting ()
    }
}