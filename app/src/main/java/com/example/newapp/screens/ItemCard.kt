package com.example.newapp.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

//CARDS
@Composable
fun ItemCard(){
    val colors = listOf(
        Color(0xFF3328FA)
    )
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp)
            .padding(vertical = 200.dp)
            .height(200.dp)
            .width(300.dp),

        colors = CardDefaults.cardColors(
            containerColor = colors.random() // COLOR ALEATORIO DE LA LISTA
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 30.dp, start = 10.dp),
        ){
            Column(
                modifier = Modifier
                    .fillMaxHeight()
                    .weight(1f), // OCUPA TODO EL ESPACIO POSIBLE
            ) {

                Text (
                    text = "El presidente de EE.UU. no muestra signos de arrepentimiento...",
                    fontSize = 28.sp,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .padding(top = 20.dp)

                )
                Text(
                    text = "febrero 08 - 2024",
                    fontSize = 14.sp,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .padding(top = 10.dp)
                )
            }
        }
    }

}