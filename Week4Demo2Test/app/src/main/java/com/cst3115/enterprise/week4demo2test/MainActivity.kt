package com.cst3115.enterprise.week4demo2test

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.cst3115.enterprise.week4demo2test.ui.theme.Week4Demo2TestTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Week4Demo2TestTheme {
                MessageCard(Message("Android", "Jetpack Compose"))
            }
        }
    }
}

data class Message(val author: String, val body: String)


@Composable
fun MessageCard(msg: Message, modifier: Modifier = Modifier) {
    Column {
        Text(text = msg.author, modifier = modifier.padding(24.dp) )
        Text(text = msg.body, modifier = modifier.padding(24.dp) )
    }

}

@Preview(showBackground = true)
@Composable
fun MessageCardPreview() {
    Week4Demo2TestTheme {
        MessageCard(Message("Android", "Jetpack Compose"))
    }
}