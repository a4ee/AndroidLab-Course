package com.example.myfirstproject

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.sp


class SecondActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent{
            val context = LocalContext.current
            val message = intent.getStringExtra("message") ?: stringResource(R.string.screen_2)
            Column(modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally){

                Text(message, fontSize = 40.sp)
                Row{
                    Button(onClick = {
                        val intent = Intent(context, MainActivity::class.java)
                        intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT)
                        intent.putExtra("message", message)
                        context.startActivity(intent)
                }
                ){Text(stringResource(R.string.button_1))}
                    Button(onClick = {
                        val intent = Intent(context, ThirdActivity::class.java)
                        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                        if (message.isNotBlank() && (message != "Экран 2")) {
                            intent.putExtra("message", message)
                        }
                        context.startActivity(intent)
                    }) {Text(stringResource(R.string.button_3)) }
                }
            }
        }
    }
}