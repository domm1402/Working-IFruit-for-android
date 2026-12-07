package com.example.ifruit

import android.graphics.BitmapFactory
import android.os.Bundle
import android.util.Base64
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private data class Contact(val name: String, val image: String)

private val contacts = listOf(
    Contact("Mechanic", "mechanic"),
    Contact("Mors Mutual Insurance", "mors_mutual"),
    Contact("Mutt", "mutt"),
    Contact("Raf", "raf"),
    Contact("Lester", "lester")
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = android.graphics.Color.BLACK
        window.navigationBarColor = android.graphics.Color.BLACK
        setContent {
            MaterialTheme {
                Surface(Modifier.fillMaxSize(), color = Color.Black) {
                    ContactsScreen { name ->
                        Toast.makeText(this, "Calling $name…", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }
}

@Composable
private fun ContactPortrait(assetName: String, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val bitmap = remember(assetName) {
        runCatching {
            val encoded = context.assets.open("contacts/$assetName.jpg.b64")
                .bufferedReader().use { it.readText() }
            val bytes = Base64.decode(encoded, Base64.DEFAULT)
            BitmapFactory.decodeByteArray(bytes, 0, bytes.size)?.asImageBitmap()
        }.getOrNull()
    }
    if (bitmap != null) {
        Image(bitmap, contentDescription = "$assetName contact portrait",
            modifier = modifier, contentScale = ContentScale.Crop)
    } else {
        Box(modifier.background(Color.DarkGray), contentAlignment = Alignment.Center) {
            Text("?", color = Color.White)
        }
    }
}

@Composable
private fun ContactsScreen(onCall: (String) -> Unit) {
    var selected by remember { mutableStateOf<String?>(null) }

    Column(
        Modifier.fillMaxSize().background(Color.Black).padding(horizontal = 12.dp)
    ) {
        Box(
            Modifier.fillMaxWidth().height(76.dp).background(Color.Black),
            contentAlignment = Alignment.Center
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center) {
                Image(painter = painterResource(id = R.drawable.ifruit_icon), contentDescription = "iFruit logo", modifier = Modifier.size(34.dp))
                Text("iFruit", color = Color(0xFFE2E2E2), fontSize = 25.sp, fontWeight = FontWeight.SemiBold)
            }
        }

        Row(
            Modifier.fillMaxWidth().height(42.dp).background(Color.Black)
                .padding(horizontal = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("▮▮▮", color = Color.White, fontSize = 17.sp)
            Text("  ◕  Fri", color = Color.White, fontSize = 18.sp)
            Spacer(Modifier.weight(1f))
            Text("09:35", color = Color.White, fontSize = 19.sp)
            Spacer(Modifier.weight(1f))
            Text("▰", color = Color.White, fontSize = 22.sp)
        }

        Box(
            Modifier.fillMaxWidth().height(66.dp).background(
                Brush.verticalGradient(listOf(
                    Color(0xFF7F9FCE), Color(0xFF5276AA), Color(0xFF405E8C)
                ))
            ),
            contentAlignment = Alignment.Center
        ) {
            Text("Contacts", color = Color.White, fontSize = 30.sp, fontWeight = FontWeight.Light)
        }

        LazyColumn(
            Modifier.fillMaxWidth().weight(1f).background(Color(0xFFE5F0F5))
        ) {
            items(contacts, key = { it.name }) { contact ->
                val isSelected = selected == contact.name
                val defaultRow = contact.name == "Mechanic" && selected == null
                Row(
                    Modifier.fillMaxWidth().height(88.dp)
                        .background(
                            when {
                                isSelected -> Color(0xFF347BC5)
                                defaultRow -> Color(0xFF62666A)
                                else -> Color(0xFFF7F8F8)
                            }
                        )
                        .clickable { selected = contact.name }
                        .padding(horizontal = 10.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    ContactPortrait(contact.image, Modifier.size(68.dp))
                    Text(
                        contact.name,
                        Modifier.padding(start = 14.dp),
                        color = if (isSelected || defaultRow) Color.White else Color(0xFF16191B),
                        fontSize = 25.sp, maxLines = 1, overflow = TextOverflow.Ellipsis
                    )
                }
                Box(Modifier.fillMaxWidth().height(2.dp).background(Color(0xFFD7E1E5)))
            }
        }

        Row(
            Modifier.fillMaxWidth().height(62.dp).background(Color(0xFF17191B)),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            androidx.compose.material3.Icon(
                Icons.Filled.Dialpad, "Keypad", tint = Color(0xFF36BDEB),
                modifier = Modifier.size(34.dp)
            )
            androidx.compose.material3.Icon(
                Icons.Filled.Call, "Call selected contact", tint = Color(0xFF5BDF75),
                modifier = Modifier.size(36.dp).clickable { selected?.let(onCall) }
            )
            androidx.compose.material3.Icon(
                Icons.Filled.ArrowBack, "Clear selection", tint = Color(0xFFE53935),
                modifier = Modifier.size(36.dp).clickable { selected = null }
            )
        }

        Row(
            Modifier.fillMaxWidth().height(58.dp).background(Color.Black),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            androidx.compose.material3.Icon(Icons.Filled.Search, "Search",
                tint = Color.LightGray, modifier = Modifier.size(30.dp))
            Text("◒", color = Color.LightGray, fontSize = 34.sp)
            androidx.compose.material3.Icon(Icons.Filled.ArrowBack, "Back",
                tint = Color.LightGray, modifier = Modifier.size(30.dp))
        }
    }
}
