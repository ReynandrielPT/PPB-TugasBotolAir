package com.example.botolair

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.botolair.ui.theme.BotolAirTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BotolAirTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {

                    var airTerminum by remember {
                        mutableStateOf(100)
                    }
                    val totalAir = remember {
                        2500
                    }
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {

                        BotolAir(
                            totalAir = totalAir,
                            unit = "ml",
                            airTerminum = airTerminum
                        )
                        Spacer(modifier = Modifier.height(20.dp))
                        Text(
                            text = "Total Air : $totalAir",
                            textAlign = TextAlign.Center
                        )
                        Button(
                            onClick = {
                                airTerminum = (airTerminum + 200).coerceAtMost(totalAir)
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xff279EFF))
                        ) {
                            Text(text = "Minum")
                        }
                    }


                }
            }
        }
    }
}

