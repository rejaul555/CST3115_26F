package com.cst3115.enterprise.wee4inclassappdemo

import ads_mobile_sdk.h5
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.Card
import androidx.compose.material3.Button

import androidx.compose.material3.Surface
import androidx.compose.material3.Text

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip

import androidx.compose.ui.res.painterResource

import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.cst3115.enterprise.wee4inclassappdemo.ui.theme.Wee4InClassAppDemoTheme




class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Wee4InClassAppDemoTheme {
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    UserProfileScreen()
                }

            }
        }
    }
}



@Composable
fun UserProfileScreen() {
    var isFollowed by remember { mutableStateOf(false) }
    val user = User(
        name = "Rejaul Chowdhury",
        status = "Tech Lead",
        profilePictureUrl = null // Use default image
    )
    UserProfileCard(
        user = user,
        isFollowed = isFollowed,
        onFollowClick = { isFollowed = !isFollowed }
    )
}

@Composable
fun UserProfileCard(user: User, isFollowed: Boolean, onFollowClick: () -> Unit) {
    Card(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth(),
        elevation = 4.dp
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Profile Picture
            Image(
                painter = painterResource(
                    id = R.drawable.samplepicture
                ),
                contentDescription = "Profile picture",
                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape)
            )
            Spacer(modifier = Modifier.height(16.dp))
            // User Name
            Text(
                text = user.name
            )
            Spacer(modifier = Modifier.height(4.dp))
            // User Status
            Text(
                text = user.status
            )
            Spacer(modifier = Modifier.height(16.dp))
            // Follow/Unfollow Button
            Button(onClick = onFollowClick) {
                Text(text = if (isFollowed) "Unfollow" else "Follow")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    Wee4InClassAppDemoTheme {
        UserProfileScreen()
    }
}