package com.example.aeriscute

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class ItemModel(val title: String, val description: String)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    TugasScreen()
                }
            }
        }
    }
}

@Composable
fun TugasScreen() {
    val dataList = List(20) { index ->
        val urutan = index + 1
        ItemModel(
            title = "Item Ke-$urutan",
            description = "Deskripsi item ke-$urutan"
        )
    }

    Column(modifier = Modifier.fillMaxSize()) {
        Text(
            text = "Tugas Lazy List",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(16.dp)
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            itemsIndexed(dataList) { index, item ->
                ItemRow(item = item, index = index)
            }
        }
    }
}

@Composable
fun ItemRow(item: ItemModel, index: Int) {
    val context = LocalContext.current
    val itemNumber = index + 1

    var isChecked by remember { mutableStateOf(false) }

    val backgroundColor = if (index % 2 == 0) Color.White else Color(0xFFE8F5E9) // Hijau muda

    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = backgroundColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clickable {
                Toast.makeText(context, "Item telah ditekan untuk $itemNumber", Toast.LENGTH_SHORT).show()
            }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .background(Color(0xFFCFD8DC), RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(text = "Gambar\n$itemNumber", fontSize = 10.sp)
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(text = item.title, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text(text = item.description, fontSize = 14.sp)
            }

            Column(horizontalAlignment = Alignment.End) {
                Switch(
                    checked = isChecked,
                    onCheckedChange = { checked ->
                        isChecked = checked
                        if (checked) {
                            Toast.makeText(context, "Switch hidup pada item $itemNumber", Toast.LENGTH_SHORT).show()
                        }
                    }
                )
                Button(
                    onClick = {
                        Toast.makeText(context, "Tombol telah ditekan untuk tombol $itemNumber", Toast.LENGTH_SHORT).show()
                    },
                    modifier = Modifier.height(35.dp),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 0.dp)
                ) {
                    Text("Aksi", fontSize = 12.sp)
                }
            }
        }
    }
}