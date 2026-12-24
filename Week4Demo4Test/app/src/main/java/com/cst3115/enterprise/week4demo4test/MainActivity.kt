package com.cst3115.enterprise.week4demo4test

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

import com.cst3115.enterprise.week4demo4test.ui.theme.Week4Demo4TestTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Week4Demo4TestTheme {
                Conversation(SampleData.conversationSample)
            }
        }
    }
}

data class Message (val author: String, val body: String)
@Composable
fun MessageCard(msg: Message) {
    Row {
        Spacer(modifier = Modifier.width(8.dp))
        var isExpanded by remember { mutableStateOf(false) }
        Column (Modifier.clickable{ isExpanded =!isExpanded }) {
            Text(
                text = msg.author
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(text = msg.body,
               maxLines = if (isExpanded) Int.MAX_VALUE else 1 )
        }
    }
}

@Composable
fun Conversation (messages: List<Message>) {
    LazyColumn {
        items(messages){ message ->
            MessageCard (message)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Preview() {
    Week4Demo4TestTheme {
       Conversation(SampleData.conversationSample)
    }
}