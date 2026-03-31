package com.example.firstapp.screens.demo

import com.example.firstapp.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp



@Composable
fun firstScreen(){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Cyan)
            .padding(all=20.dp),
            verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "welcome to my app",
            fontSize = 32.sp,
            color= Color.DarkGray,
        )

        Spacer(modifier = Modifier.height(20.dp))
        Image(
            painter = painterResource(id = R.drawable.logo),
            contentDescription = "company logo",
            modifier = Modifier.height(200.dp)
                .fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))
        Row(
            modifier= Modifier.fillMaxWidth(),
            horizontalArrangement= Arrangement.SpaceEvenly
        ){
            Button(onClick = {}) {
                Text("LOGIN")
            }
            Button(onClick = {}) {
                Text("REGISTER")
            }
        }
    }
}



@Preview(showBackground = true)
@Composable
fun firstScreenPreview(){
    firstScreen()
}

