package com.vayrath.launcher

import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private val Obsidian = Color(0xFF090A0C)
private val Graphite = Color(0xFF17191D)
private val Gold = Color(0xFFC6A76A)
private val Muted = Color(0xFF92949A)

data class LaunchableApp(val label: String, val packageName: String)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            VayrathHome(
                apps = remember { loadApps() },
                onLaunch = { packageName ->
                    packageManager.getLaunchIntentForPackage(packageName)?.let(::startActivity)
                }
            )
        }
    }

    @Suppress("DEPRECATION")
    private fun loadApps(): List<LaunchableApp> {
        val intent = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER)
        return packageManager.queryIntentActivities(intent, PackageManager.MATCH_ALL)
            .mapNotNull { info ->
                val name = info.loadLabel(packageManager)?.toString() ?: return@mapNotNull null
                LaunchableApp(name, info.activityInfo.packageName)
            }
            .distinctBy { it.packageName }
            .sortedBy { it.label.lowercase(Locale.getDefault()) }
    }
}

@Composable
private fun VayrathHome(apps: List<LaunchableApp>, onLaunch: (String) -> Unit) {
    var drawerOpen by remember { mutableStateOf(false) }
    var query by remember { mutableStateOf("") }
    var now by remember { mutableStateOf(Date()) }

    LaunchedEffect(Unit) {
        while (true) {
            now = Date()
            kotlinx.coroutines.delay(30_000)
        }
    }

    val time = SimpleDateFormat("HH:mm", Locale.getDefault()).format(now)
    val date = SimpleDateFormat("EEEE, d MMMM", Locale.getDefault()).format(now)
    val filtered = apps.filter { it.label.contains(query, ignoreCase = true) }

    MaterialTheme(colorScheme = darkColorScheme(
        background = Obsidian, surface = Graphite, primary = Gold,
        onBackground = Color.White, onSurface = Color.White
    )) {
        Surface(Modifier.fillMaxSize(), color = Obsidian) {
            Column(
                Modifier.fillMaxSize().padding(horizontal = 24.dp, vertical = 28.dp),
                horizontalAlignment = Alignment.Start
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("V", color = Gold, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.width(10.dp))
                    Text("VAYRATH", color = Color.White, fontSize = 13.sp, letterSpacing = 4.sp)
                    Spacer(Modifier.weight(1f))
                    Text("PERSONAL INTERFACE", color = Muted, fontSize = 9.sp, letterSpacing = 1.5.sp)
                }
                Spacer(Modifier.weight(1f))
                Text(time, color = Color.White, fontSize = 72.sp, fontWeight = FontWeight.Light)
                Text(date.uppercase(Locale.getDefault()), color = Gold, fontSize = 11.sp, letterSpacing = 2.sp)
                Spacer(Modifier.height(28.dp))
                Box(Modifier.fillMaxWidth().height(1.dp).background(Gold.copy(alpha = 0.45f)))
                Spacer(Modifier.height(22.dp))
                if (!drawerOpen) {
                    Text("THE IMPERIUM AWAITS", color = Muted, fontSize = 10.sp, letterSpacing = 2.sp)
                    Spacer(Modifier.height(20.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        listOf("APPLICATIONS", "SYSTEM").forEachIndexed { index, label ->
                            Box(
                                Modifier.weight(1f).background(Graphite, RoundedCornerShape(14.dp))
                                    .clickable { if (index == 0) drawerOpen = true }
                                    .padding(vertical = 22.dp, horizontal = 14.dp)
                            ) {
                                Column {
                                    Text(if (index == 0) "01" else "02", color = Gold, fontSize = 20.sp)
                                    Spacer(Modifier.height(8.dp))
                                    Text(label, color = Color.White, fontSize = 10.sp, letterSpacing = 1.5.sp)
                                }
                            }
                        }
                    }
                } else {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("APPLICATIONS", color = Gold, letterSpacing = 2.sp, fontSize = 12.sp)
                        Spacer(Modifier.weight(1f))
                        TextButton(onClick = { drawerOpen = false }) { Text("CLOSE", color = Muted) }
                    }
                    Spacer(Modifier.height(8.dp))
                    BasicTextField(
                        value = query, onValueChange = { query = it },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().background(Graphite, RoundedCornerShape(10.dp)).padding(14.dp),
                        textStyle = androidx.compose.ui.text.TextStyle(color = Color.White, fontSize = 14.sp),
                        decorationBox = { inner ->
                            if (query.isEmpty()) Text("Search applications", color = Muted, fontSize = 14.sp)
                            inner()
                        }
                    )
                    Spacer(Modifier.height(12.dp))
                    LazyVerticalGrid(columns = GridCells.Adaptive(minSize = 104.dp), verticalArrangement = Arrangement.spacedBy(8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(filtered, key = { it.packageName }) { app ->
                            Column(
                                Modifier.background(Graphite, RoundedCornerShape(12.dp))
                                    .clickable { onLaunch(app.packageName) }.padding(12.dp)
                            ) {
                                Text(app.label.take(2).uppercase(), color = Gold, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
                                Spacer(Modifier.height(8.dp))
                                Text(app.label, color = Color.White, fontSize = 11.sp, maxLines = 2)
                            }
                        }
                    }
                }
                Spacer(Modifier.weight(1f))
                Text(
                    if (drawerOpen) "SELECT AN APPLICATION TO DEPLOY" else "DISCIPLINE  •  PURPOSE  •  RESOLVE",
                    color = Muted, fontSize = 9.sp, letterSpacing = 1.5.sp,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
            }
        }
    }
}
