package com.example.quotevault

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalContext
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            QuoteApp()
        }
    }
}

@Composable
fun QuoteApp() {
    val quotes = listOf(
        "Believe in yourself.",
        "Dream big, work hard.",
        "Success comes from consistency.",
        "Stay positive and strong.",
        "Your future starts today."
    )

    var currentQuote by remember { mutableStateOf(quotes.random()) }
    var favorites by remember { mutableStateOf(listOf<String>()) }
    val context = LocalContext.current

    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier.padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(currentQuote, style = MaterialTheme.typography.headlineSmall)
            Spacer(Modifier.height(20.dp))

            Button(onClick = {
                currentQuote = quotes[Random.nextInt(quotes.size)]
            }) { Text("New Quote") }

            Spacer(Modifier.height(10.dp))

            Button(onClick = {
                if (!favorites.contains(currentQuote))
                    favorites = favorites + currentQuote
            }) { Text("Add to Favorites") }

            Spacer(Modifier.height(10.dp))

            Button(onClick = {
                val share = Intent(Intent.ACTION_SEND)
                share.type = "text/plain"
                share.putExtra(Intent.EXTRA_TEXT, currentQuote)
                context.startActivity(Intent.createChooser(share, "Share Quote"))
            }) { Text("Share") }

            if (favorites.isNotEmpty()) {
                Spacer(Modifier.height(20.dp))
                Text("Favorites:", style = MaterialTheme.typography.titleMedium)
                favorites.forEach { Text("• $it") }
            }
        }
    }
}