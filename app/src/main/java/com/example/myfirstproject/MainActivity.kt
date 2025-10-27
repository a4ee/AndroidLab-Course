package com.example.myfirstproject
import android.content.Intent
import android.os.Bundle
import android.content.Context

import com.example.myfirstproject.R
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.sp


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val context = LocalContext.current
            val message = remember{mutableStateOf("")}
            Column(modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
                TextField(
                    value = message.value,
                    textStyle = TextStyle(fontSize = 25.sp),
                    onValueChange = {message.value = it}
                )
                Row {
                    Button(onClick = {
                        val intent = Intent(context, SecondActivity::class.java)
                        if (message.value.isNotBlank()) {
                            intent.putExtra("message", message.value)
                        }
                        context.startActivity(intent)
                    }) { Text(stringResource(R.string.button_2)) }
                    Button(onClick = {
                        val intent = Intent(context, ThirdActivity::class.java)
                        if (message.value.isNotBlank()) {
                            intent.putExtra("message", message.value)
                        }
                        context.startActivity(intent)
                    }) { Text(stringResource(R.string.button_3))
                    }

                }

            }
        }
    }

}

