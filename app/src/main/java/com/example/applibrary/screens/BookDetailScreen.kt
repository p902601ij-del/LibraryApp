package com.example.applibrary.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Headset
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.applibrary.books

@Composable
fun BookDetailScreen(
    id: Int
){
    val typography = MaterialTheme.typography
    val book = books.firstOrNull { b -> b.id == id }

    // Colores basados en la imagen proporcionada
    val sageGreen = Color(0xFF889E8C)
    val lightBeige = Color(0xFFF7F3E9)
    val buttonOrange = Color(0xFFD4A044)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(lightBeige)
            .verticalScroll(rememberScrollState())
    ) {
        // Sección Superior (Verde Sage) con gran redondeado inferior izquierdo
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(bottomStart = 80.dp))
                .background(sageGreen)
                .padding(top = 48.dp, bottom = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Imagen del libro con bordes redondeados y sombra (simulada con elevación de clip si fuera posible, pero aquí simple)
            AsyncImage(
                model = book?.imageUrl ?: "",
                contentDescription = book?.title ?: "Sin título",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .width(170.dp)
                    .height(260.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color.LightGray)
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Título (Blanco, Negrita)
            Text(
                text = book?.title ?: "Sin título",
                style = typography.headlineSmall.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 26.sp
                ),
                color = Color.White
            )
            
            // Autor (Blanco semi-transparente)
            Text(
                text = book?.author ?: "Sin autor",
                style = typography.bodyLarge,
                color = Color.White.copy(alpha = 0.9f)
            )

            Spacer(modifier = Modifier.height(28.dp))

            // Fila de Información (Rating, Pag, Audio, Leng)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally)
            ) {
                InfoBox(label = "RATING", value = book?.rating.toString())
                InfoBox(label = "PAG", value = book?.pages ?: "0")
                InfoBox(label = "AUDIO", value = book?.audio ?: "N/A")
                InfoBox(label = "LENG", value = book?.language ?: "N/A")
            }
        }

        // Sección Inferior (Botones y Descripción)
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
        ) {
            // Fila de botones
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Button(
                    onClick = { },
                    modifier = Modifier
                        .height(54.dp)
                        .weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = buttonOrange,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(27.dp)
                ) {
                    Text(
                        text = "Leer ahora",
                        style = typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                    )
                }

                IconButton(
                    onClick = { },
                    modifier = Modifier
                        .size(54.dp)
                        .background(buttonOrange, CircleShape)
                ) {
                    Icon(
                        imageVector = Icons.Default.Headset,
                        contentDescription = "Escuchar",
                        tint = Color.White,
                        modifier = Modifier.size(26.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Título de Descripción
            Text(
                text = "Descripción:",
                style = typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = Color.Black
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            // Texto de Descripción
            Text(
                text = book?.description ?: "No hay descripción disponible para este libro.",
                style = typography.bodyMedium,
                color = Color.DarkGray,
                lineHeight = 22.sp
            )
        }
    }
}

@Composable
fun InfoBox(label: String, value: String) {
    Column(
        modifier = Modifier
            .width(76.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White)
            .padding(vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(
                fontWeight = FontWeight.ExtraBold,
                fontSize = 10.sp
            ),
            color = Color.Black
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
            color = Color.DarkGray,
            maxLines = 1
        )
    }
}

@Preview(showBackground = true)
@Composable
fun BookDetailScreenPreview(){
    BookDetailScreen(1)
}
