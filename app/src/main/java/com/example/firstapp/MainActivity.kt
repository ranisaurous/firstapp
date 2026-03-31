package com.example.firstapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.firstapp.screens.demo.firstScreen
import com.example.firstapp.ui.theme.FirstappTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            firstScreen()
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Composable
fun demo(){
    Column(
        modifier = Modifier.fillMaxSize().background(Color.Cyan),
        horizontalAlignment=Alignment.CenterHorizontally,
        verticalArrangement =Arrangement.Center
    ) {
        Text(
            text = "hello good morning",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color.DarkGray

        )
        Text(
            text = "this is a jetpack",
            fontFamily = FontFamily.Cursive,
            fontSize = 20.sp,
            color = Color.Magenta
            )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    FirstappTheme {
        Greeting("Android")
    }
}

@Preview(showBackground = true)
@Composable
fun demoPreview(){
    demo()
}

