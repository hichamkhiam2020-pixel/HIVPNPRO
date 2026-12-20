package com.hivpnpro.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Midnight = Color(0xFF101827)
private val Neon = Color(0xFF00D6A0)
private val Purple = Color(0xFF6558F5)
private val Blue = Color(0xFF20BFFF)
private val Cloud = Color(0xFFF4F7FB)
private val Slate = Color(0xFF263449)
private val Muted = Color(0xFF9AA9BC)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { HIVPNPROApp() }
    }
}

@Composable
fun HIVPNPROApp() {
    var page by remember { mutableStateOf(0) }
    var connected by remember { mutableStateOf(false) }
    var selectedServer by remember { mutableStateOf("Auto Select") }

    MaterialTheme(colorScheme = darkColorScheme(
        background = Midnight, surface = Slate, primary = Neon,
        secondary = Purple, onBackground = Cloud, onSurface = Cloud
    )) {
        Scaffold(
            containerColor = Midnight,
            bottomBar = {
                NavigationBar(containerColor = Color(0xFF172235), contentColor = Cloud) {
                    NavigationBarItem(selected = page == 0, onClick = { page = 0 },
                        icon = { Icon(Icons.Default.Home, null) }, label = { Text("Home") })
                    NavigationBarItem(selected = page == 1, onClick = { page = 1 },
                        icon = { Icon(Icons.Default.Public, null) }, label = { Text("Servers") })
                    NavigationBarItem(selected = page == 2, onClick = { page = 2 },
                        icon = { Icon(Icons.Default.Settings, null) }, label = { Text("Settings") })
                }
            }
        ) { padding ->
            Box(Modifier.fillMaxSize().padding(padding)) {
                when (page) {
                    0 -> HomeScreen(connected, selectedServer) { connected = !connected }
                    1 -> ServersScreen(selectedServer) { selectedServer = it; page = 0 }
                    else -> SettingsScreen()
                }
            }
        }
    }
}

@Composable
fun Header() {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(42.dp).background(Neon.copy(alpha = .14f), RoundedCornerShape(14.dp)),
            contentAlignment = Alignment.Center) {
            Icon(Icons.Default.Shield, null, tint = Neon, modifier = Modifier.size(25.dp))
        }
        Spacer(Modifier.width(11.dp))
        Column {
            Text("HI", color = Neon, fontSize = 23.sp, fontWeight = FontWeight.Black)
            Text("VPNPRO", color = Cloud, fontSize = 13.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
        }
        Spacer(Modifier.weight(1f))
        Icon(Icons.Default.Bolt, null, tint = Blue)
    }
}

@Composable
fun HomeScreen(connected: Boolean, selectedServer: String, onToggle: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(horizontal = 22.dp, vertical = 20.dp)) {
        Header()
        Spacer(Modifier.height(32.dp))
        Text("Your privacy,", color = Cloud, fontSize = 27.sp, fontWeight = FontWeight.Bold)
        Text("one tap away.", color = Neon, fontSize = 27.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(30.dp))
        Box(Modifier.fillMaxWidth().background(Slate, RoundedCornerShape(26.dp)).padding(20.dp)) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                Text(if (connected) "PROTECTED" else "NOT CONNECTED",
                    color = if (connected) Neon else Muted, fontSize = 12.sp, letterSpacing = 2.sp,
                    fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(22.dp))
                Box(Modifier.size(174.dp).background(
                    if (connected) Neon.copy(alpha = .12f) else Purple.copy(alpha = .13f), CircleShape
                ).padding(12.dp).background(Midnight, CircleShape).clickable { onToggle() },
                    contentAlignment = Alignment.Center) {
                    Box(Modifier.size(124.dp).background(
                        if (connected) Neon else Purple, CircleShape
                    ), contentAlignment = Alignment.Center) {
                        Icon(if (connected) Icons.Default.Lock else Icons.Default.PowerSettingsNew,
                            contentDescription = "Toggle VPN", tint = Midnight, modifier = Modifier.size(54.dp))
                    }
                }
                Spacer(Modifier.height(18.dp))
                Text(if (connected) "Connected" else "Tap to connect", color = Cloud,
                    fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                Text("Demo interface · VPN service not configured", color = Muted, fontSize = 11.sp)
                Spacer(Modifier.height(22.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    InfoPill("SERVER", selectedServer)
                    InfoPill("STATUS", if (connected) "ON" else "OFF")
                }
            }
        }
        Spacer(Modifier.height(18.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            MiniCard("Secure", "Privacy first", Icons.Default.VerifiedUser, Neon, Modifier.weight(1f))
            MiniCard("Fast", "Optimized UI", Icons.Default.Speed, Blue, Modifier.weight(1f))
        }
        Spacer(Modifier.weight(1f))
        Text("HIVPNPRO  •  Version 1.0", color = Muted, fontSize = 11.sp,
            modifier = Modifier.align(Alignment.CenterHorizontally))
    }
}

@Composable
fun InfoPill(label: String, value: String) {
    Column(Modifier.widthIn(min = 110.dp)) {
        Text(label, color = Muted, fontSize = 10.sp, letterSpacing = 1.sp)
        Text(value, color = Cloud, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
    }
}

@Composable
fun MiniCard(title: String, subtitle: String, icon: androidx.compose.ui.graphics.vector.ImageVector,
             tint: Color, modifier: Modifier = Modifier) {
    Row(modifier.background(Slate, RoundedCornerShape(18.dp)).padding(14.dp),
        verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, null, tint = tint, modifier = Modifier.size(25.dp))
        Spacer(Modifier.width(9.dp))
        Column {
            Text(title, color = Cloud, fontWeight = FontWeight.Bold)
            Text(subtitle, color = Muted, fontSize = 10.sp)
        }
    }
}

@Composable
fun ServersScreen(selected: String, onSelect: (String) -> Unit) {
    val servers = listOf(
        "Auto Select",
        "Germany · Frankfurt",
        "Netherlands · Amsterdam",
        "France · Paris",
        "United Kingdom · London",
        "United States · New York"
    )
    Column(Modifier.fillMaxSize().padding(22.dp)) {
        Header()
        Spacer(Modifier.height(28.dp))
        Text("Choose server", color = Cloud, fontSize = 25.sp, fontWeight = FontWeight.Bold)
        Text("Select a location for your connection", color = Muted, fontSize = 13.sp)
        Spacer(Modifier.height(20.dp))
        LazyColumn(verticalArrangement = Arrangement.spacedBy(11.dp)) {
            items(servers.size) { i ->
                val name = servers[i]
                Row(Modifier.fillMaxWidth().background(Slate, RoundedCornerShape(17.dp))
                    .clickable { onSelect(name) }.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(40.dp).background(Midnight, CircleShape), contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.Public, null, tint = if (name == selected) Neon else Blue)
                    }
                    Spacer(Modifier.width(13.dp))
                    Text(name, color = Cloud, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
                    if (name == selected) Icon(Icons.Default.CheckCircle, null, tint = Neon)
                }
            }
        }
        Spacer(Modifier.height(12.dp))
        Text("Sample locations only — add your authorized VPN server profiles to enable connections.",
            color = Muted, fontSize = 11.sp)
    }
}

@Composable
fun SettingsScreen() {
    var notifications by remember { mutableStateOf(true) }
    var autoConnect by remember { mutableStateOf(false) }
    Column(Modifier.fillMaxSize().padding(22.dp)) {
        Header()
        Spacer(Modifier.height(28.dp))
        Text("Settings", color = Cloud, fontSize = 25.sp, fontWeight = FontWeight.Bold)
        Text("Manage your app preferences", color = Muted, fontSize = 13.sp)
        Spacer(Modifier.height(22.dp))
        SettingSwitch("Notifications", "Connection status alerts", notifications) { notifications = it }
        SettingSwitch("Auto connect", "Connect when the app opens", autoConnect) { autoConnect = it }
        Spacer(Modifier.height(16.dp))
        Row(Modifier.fillMaxWidth().background(Slate, RoundedCornerShape(16.dp)).padding(16.dp),
            verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Palette, null, tint = Purple)
            Spacer(Modifier.width(12.dp))
            Column {
                Text("Appearance", color = Cloud, fontWeight = FontWeight.SemiBold)
                Text("HIVPNPRO dark palette", color = Muted, fontSize = 12.sp)
            }
        }
        Spacer(Modifier.weight(1f))
        Text("HIVPNPRO · 1.0.0", color = Muted, fontSize = 11.sp,
            modifier = Modifier.align(Alignment.CenterHorizontally))
    }
}

@Composable
fun SettingSwitch(title: String, subtitle: String, checked: Boolean, onChecked: (Boolean) -> Unit) {
    Row(Modifier.fillMaxWidth().padding(vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f)) {
            Text(title, color = Cloud, fontWeight = FontWeight.SemiBold)
            Text(subtitle, color = Muted, fontSize = 12.sp)
        }
        Switch(checked = checked, onCheckedChange = onChecked,
            colors = SwitchDefaults.colors(checkedThumbColor = Midnight, checkedTrackColor = Neon))
    }
}
