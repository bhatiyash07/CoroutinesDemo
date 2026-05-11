package com.example.coroutinesdemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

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

    var quote by remember {
        mutableStateOf("Click button to load quote")
    }

    var loading by remember {
        mutableStateOf(false)
    }

    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),

        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = quote,
            fontSize = 24.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {

                scope.launch {

                    loading = true

                    try {

                        val result =
                            withContext(Dispatchers.IO) {

                                RetrofitInstance
                                    .api
                                    .getQuote()
                            }

                        quote = "${result.quote}\n\n- ${result.author}"

                    } catch (e: Exception) {

                        quote = "Failed to load quote"

                    }

                    loading = false
                }
            }
        ) {

            if(loading) {
                Text("Loading...")
            } else {
                Text("Get Quote")
            }
        }
    }
}