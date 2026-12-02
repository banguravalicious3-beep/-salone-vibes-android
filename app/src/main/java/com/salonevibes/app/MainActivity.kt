
package com.salonevibes.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Green = Color(0xFF078A4B)
private val Blue = Color(0xFF087CC1)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SaloneVibesApp()
        }
    }
}

@Composable
fun SaloneVibesApp() {
    var selected by remember { mutableStateOf("Home") }

    val tabs = listOf("Home", "Discover", "Upload", "Library", "Profile")

    Scaffold(
        containerColor = Color(0xFFF5F8F7),
        bottomBar = {
            NavigationBar(containerColor = Color.White) {
                tabs.forEach { tab ->
                    NavigationBarItem(
                        selected = selected == tab,
                        onClick = { selected = tab },
                        icon = {},
                        label = { Text(tab) }
                    )
                }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Green)
                    .padding(22.dp)
            ) {
                Text(
                    "SALONE VIBES",
                    color = Color.White,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "Your music. Your people. Your vibes.",
                    color = Color.White
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                horizontalAlignment = Alignment.Start
            ) {
                Text(
                    selected,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold,
                    color = Blue
                )

                Spacer(Modifier.height(18.dp))

                Text(
                    when (selected) {
                        "Home" -> "Welcome to Salone Vibes!"
                        "Discover" -> "Discover Sierra Leone music."
                        "Upload" -> "Share your music with Sierra Leone."
                        "Library" -> "Your saved songs will appear here."
                        else -> "Your Salone Vibes profile."
                    },
                    fontSize = 17.sp
                )

                Spacer(Modifier.height(20.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    )
                ) {
                    Column(Modifier.padding(20.dp)) {
                        Text(
                            "WELCOME TO SALONE VIBES",
                            color = Green,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            "Listen, discover and support Sierra Leonean artists."
                        )
                    }
                }
            }
        }
    }
}
