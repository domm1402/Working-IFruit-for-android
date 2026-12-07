package com.example.ifruit

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.weight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Dialpad
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private data class Contact(val name: String, val initials: String, val tint: Color)

private val contacts = listOf(
    Contact("Mechanic", "LS", Color(0xFF27374B)),
    Contact("Mors Mutual Insurance", "MM", Color(0xFFE65B91)),
    Contact("Mutt", "MU", Color(0xFF6E9BA9)),
    Contact("Raf", "RA", Color(0xFF98765A)),
    Contact("Lester", "LE", Color(0xFF43515B))
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = android.graphics.Color.BLACK
        window.navigationBarColor = android.graphics.Color.BLACK
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = Color.Black) {
                    ContactsScreen(
                        onCall = { name ->
                            Toast.makeText(this, "Calling $name…", Toast.LENGTH_SHORT).show()
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun ContactsScreen(onCall: (String) -> Unit) {
    var selected by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(horizontal = 12.dp)
    ) {
        // iFruit device wordmark and status strip
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(76.dp)
                .background(Color.Black),
            contentAlignment = Alignment.Center
        ) {
            Text("◒ iFruit", color = Color(0xFFE2E2E2), fontSize = 24.sp, fontWeight = FontWeight.SemiBold)
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(42.dp)
                .background(Color.Black)
                .padding(horizontal = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("▮▮▮", color = Color.White, fontSize = 17.sp)
            Text("  ◕", color = Color.White, fontSize = 18.sp)
            Text("  Fri", color = Color.White, fontSize = 18.sp)
            Spacer(Modifier.weight(1f))
            Text("09:35", color = Color.White, fontSize = 19.sp)
            Spacer(Modifier.weight(1f))
            Text("▰", color = Color.White, fontSize = 22.sp)
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(66.dp)
                .background(
                    Brush.verticalGradient(
                        listOf(Color(0xFF7F9FCE), Color(0xFF5276AA), Color(0xFF405E8C))
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Text("Contacts", color = Color.White, fontSize = 30.sp, fontWeight = FontWeight.Light)
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .background(Color(0xFFE5F0F5))
        ) {
            items(contacts, key = { it.name }) { contact ->
                val isSelected = selected == contact.name
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(88.dp)
                        .background(if (isSelected) Color(0xFF347BC5) else Color(0xFFF7F8F8))
                        .clickable { selected = contact.name }
                        .padding(horizontal = 10.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(68.dp)
                            .clip(RoundedCornerShape(2.dp))
                            .background(contact.tint),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            contact.initials,
                            color = Color.White,
                            fontSize = 23.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Text(
                        contact.name,
                        modifier = Modifier.padding(start = 14.dp),
                        color = if (isSelected) Color.White else Color(0xFF16191B),
                        fontSize = 25.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Box(
                    Modifier
                        .fillMaxWidth()
                        .height(2.dp)
                        .background(Color(0xFFD7E1E5))
                )
            }
        }

        // In-app phone controls
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(62.dp)
                .background(Color(0xFF17191B)),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            androidx.compose.material3.Icon(
                Icons.Filled.Dialpad, contentDescription = "Keypad",
                tint = Color(0xFF36BDEB), modifier = Modifier.size(34.dp)
            )
            androidx.compose.material3.Icon(
                Icons.Filled.Call, contentDescription = "Call selected contact",
                tint = Color(0xFF5BDF75), modifier = Modifier.size(36.dp)
                    .clickable { selected?.let(onCall) }
            )
            androidx.compose.material3.Icon(
                Icons.Filled.ArrowBack, contentDescription = "Back",
                tint = Color(0xFFE53935), modifier = Modifier.size(36.dp)
                    .clickable { selected = null }
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(58.dp)
                .background(Color.Black),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            androidx.compose.material3.Icon(Icons.Filled.Search, "Search", tint = Color.LightGray, modifier = Modifier.size(30.dp))
            Text("◒", color = Color.LightGray, fontSize = 34.sp)
            androidx.compose.material3.Icon(Icons.Filled.ArrowBack, "System back", tint = Color.LightGray, modifier = Modifier.size(30.dp))
        }
    }
}
