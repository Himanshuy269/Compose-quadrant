package com.example.composequadrant

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.composequadrant.ui.theme.ComposeQuadrantTheme
import androidx.compose.material3.Surface
import androidx.compose.foundation.layout.Row
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.background
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.ui.Alignment
import android.R.color

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            ComposeQuadrantTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Group()
                }
            }
        }
    }
}

@Composable
fun Group() {
    Column(modifier = Modifier.fillMaxSize()) {
        Row(modifier = Modifier.weight(1f)){
            Box(modifier = Modifier.weight(1f)){
                TextCompose(
                    heading="Text composable",
                    info="Displays text and follows the recommended Material Design guidlines",
                    background = Color(0xFFEADDFF)
                )
            }
        Box(modifier= Modifier.weight(1f).fillMaxSize()) {
            TextCompose(
                heading="Image composable",
                info="Creates a composable that lays out and draw a given painter class object",
                background =Color(0xFFD0BCFF)

            )
        }
        }
        Row(modifier = Modifier.weight(1f)) {
            Box(modifier=Modifier.weight(1f)){
                TextCompose(
                           heading="Row composable",
                           info="Displays text and follows the recommended Material Design guidlines",
                           background = Color(0xFFB69DF8)
                )
            }
            Box(modifier= Modifier.weight(1f)) {
                TextCompose(
                           heading="Column composable",
                           info="A layout composable that places its children in a vertical sequence",
                           background= Color(0xFFF6EDFF)

                )
            }
        }
    }
}
    @Composable
    fun TextCompose(heading: String , info:String,background:Color,modifier: Modifier= Modifier) {
        Column(modifier=modifier.fillMaxSize().background(background).padding(16.dp),verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = heading,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 16.dp),
            )
            Text(
                text = info,
                textAlign = TextAlign.Justify

            )
        }
    }
@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ComposeQuadrantTheme {
        Group()
    }
}