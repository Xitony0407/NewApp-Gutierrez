package com.example.newapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.CheckboxDefaults.colors
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.newapp.ui.theme.Morado04
import com.example.newapp.ui.theme.NewAppTheme

@Composable
fun HomeScreen(innerPadding : PaddingValues) {
    var value by remember {
        mutableStateOf("")
    }

    Column (
        modifier = Modifier
            .fillMaxWidth()
            .padding(innerPadding)
            .padding(20.dp)
    ) {
        //SEARCH BAR
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                modifier = Modifier
                    .weight(4f),
                value = value,
                onValueChange = {
                    value = it
                },
                placeholder = {
                    Text(
                        text = "Buscar"
                    )
                },
                shape = RoundedCornerShape(16.dp),
                leadingIcon = { //PONE EL ICONO AL PRINCIPIO
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = null
                    )
                },
                //trailingIcon = { //PONE EL ICONO AL FINAL
                //Icon(
                //imageVector = Icons.Default.Search,
                //contentDescription = null
                //)
                //}
            )

        }

        //ROW CON TABS
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 15.dp)
        ) {
            Text(
                text = "Noticias",
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .padding(end = 40.dp)
            )
            Text(
                text = "Eventos",
                fontSize = 25.sp,
                color = Color.Gray,
                modifier = Modifier
                    .padding(end = 40.dp)
            )
            Text(
                text = "Clima",
                fontSize = 25.sp,
                color = Color.Gray,
                modifier = Modifier
                    .padding(end = 20.dp)
            )

        }

        //LINEA MORADA
        Column (
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 20.dp)
        ){
        Box(
            modifier = Modifier
                .height(6.dp)
                .width(50.dp)
                .background(color = Morado04)
        ) {
        }
        }

        //ULTIMAS NOTICIAS
        Column (
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 20.dp)
        )
        {
            Text(
                text = "Ultimas noticias",
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold
            )
        }
        Column (
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 250.dp)

        ){
            Text(
                text = "Alrededor del mundo",
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold
            )
        }
        }


    LazyRow {
        items(4) {
            ItemCard()
        }
    }

    Final()

        }



//CARDS



//GRID FINAL






@Preview(
    showBackground = true,
    showSystemUi = true,
    device = Devices.PIXEL_7

)

@Composable
fun HomeScreenPreview() {
    NewAppTheme {
        HomeScreen(
            innerPadding = PaddingValues(0.dp)
        )
    }
}