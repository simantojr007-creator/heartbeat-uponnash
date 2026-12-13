package com.heartbeat.uponnash

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

private val Ink = Color(0xFF100B17)
private val Panel = Color(0xFF21162D)
private val Purple = Color(0xFF9B62D5)
private val Gold = Color(0xFFE5BD72)
private val Paper = Color(0xFFF7EFFF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { HeartbeatApp() }
    }
}

@Composable
fun HeartbeatApp() {
    val nav = rememberNavController()
    MaterialTheme(colorScheme = darkColorScheme(
        primary = Purple, secondary = Gold, background = Ink,
        surface = Panel, onBackground = Paper, onSurface = Paper
    )) {
        Surface(Modifier.fillMaxSize(), color = Ink) {
            NavHost(navController = nav, startDestination = "welcome") {
                composable("welcome") { WelcomeScreen(nav) }
                composable("home") { HomeScreen(nav) }
                composable("episodes") { SimpleScreen(nav, "Episode", "এখানে অধ্যায় ও নতুন পর্বের তালিকা থাকবে।") }
                composable("categories") { SimpleScreen(nav, "Categories", "রোমান্স • পারিবারিক • সামাজিক • রহস্য") }
                composable("library") { SimpleScreen(nav, "Library", "তোমার বুকমার্ক ও পড়ার ইতিহাস এখানে থাকবে।") }
                composable("details") { DetailsScreen(nav) }
                composable("reader") { ReaderScreen(nav) }
                composable("writer") { SimpleScreen(nav, "Writer Zone", "Writer registration, login ও dashboard এখানে যুক্ত হবে।") }
                composable("admin") { SimpleScreen(nav, "Admin Panel", "Owner/Admin secure access এখানে যুক্ত হবে।") }
            }
        }
    }
}

@Composable
private fun WelcomeScreen(nav: NavHostController) {
    var readerName by remember { mutableStateOf("") }
    Column(
        Modifier.fillMaxSize().background(Ink).padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("♡", color = Gold, fontSize = 72.sp)
        Text("HEARTBEAT", color = Paper, fontSize = 27.sp, fontWeight = FontWeight.Bold)
        Text("UPONNASH", color = Gold, fontSize = 27.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(24.dp))
        Text("শুধু তোমার পড়ার নামটি লিখো", color = Paper)
        OutlinedTextField(
            value = readerName, onValueChange = { readerName = it },
            label = { Text("তোমার নাম") }, singleLine = true
        )
        Spacer(Modifier.height(14.dp))
        Button(onClick = { if (readerName.isNotBlank()) nav.navigate("home") }) {
            Text("শুরু করি")
        }
    }
}

@Composable
private fun HomeScreen(nav: NavHostController) {
    BackHandler { /* Home is the root screen; system back exits normally. */ }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(18.dp)) {
        Text("♡ HEARTBEAT", color = Gold, fontSize = 15.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(22.dp))
        Text("তোমার প্রিয় উপন্যাস,", color = Paper, fontSize = 25.sp, fontWeight = FontWeight.Bold)
        Text("এক জায়গায়।", color = Gold, fontSize = 25.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(24.dp))
        NovelCard("চৈত্র শেষে চাঁদের হাসি", "Simanto JR") { nav.navigate("details") }
        NovelCard("অচেনা অনুভূতি", "Heartbeat Studio") { nav.navigate("details") }
        Spacer(Modifier.height(24.dp))
        Text("অন্যান্য পেজ", color = Gold, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            SmallNav("Episode") { nav.navigate("episodes") }
            SmallNav("Categories") { nav.navigate("categories") }
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            SmallNav("Library") { nav.navigate("library") }
            SmallNav("Writer Zone") { nav.navigate("writer") }
        }
        SmallNav("Admin Panel") { nav.navigate("admin") }
        Spacer(Modifier.height(20.dp))
        Text("প্রতিটি অপশন আলাদা স্ক্রিনে খুলবে।", color = Color.LightGray, fontSize = 12.sp)
    }
}

@Composable
private fun NovelCard(title: String, author: String, onClick: () -> Unit) {
    Card(
        Modifier.fillMaxWidth().padding(bottom = 12.dp).clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = Panel),
        shape = RoundedCornerShape(18.dp)
    ) {
        Row(Modifier.padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(64.dp).background(Color(0xFF4A2A5C), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center) {
                Text("♡", color = Gold, fontSize = 34.sp)
            }
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(title, color = Paper, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                Text(author, color = Gold, fontSize = 12.sp)
            }
            Text("›", color = Gold, fontSize = 30.sp)
        }
    }
}

@Composable
private fun SmallNav(label: String, onClick: () -> Unit) {
    Card(
        Modifier.weight(1f).padding(vertical = 5.dp).clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = Panel)
    ) {
        Box(Modifier.fillMaxWidth().padding(17.dp), contentAlignment = Alignment.Center) {
            Text(label, color = Paper, fontWeight = FontWeight.Medium)
        }
    }
}

@Composable
private fun DetailsScreen(nav: NavHostController) {
    PageScaffold(nav, "উপন্যাসের বিস্তারিত") {
        Text("চৈত্র শেষে চাঁদের হাসি", color = Gold, fontSize = 25.sp, fontWeight = FontWeight.Bold)
        Text("লেখক: Simanto JR", color = Paper)
        Text("এখানে বইয়ের পরিচিতি, লেখক, অধ্যায় এবং বুকমার্ক থাকবে।", color = Paper)
        Button(onClick = { nav.navigate("reader") }) { Text("পড়া শুরু করো") }
    }
}

@Composable
private fun ReaderScreen(nav: NavHostController) {
    PageScaffold(nav, "উপন্যাস পড়ুন") {
        Text("চৈত্র শেষে চাঁদের হাসি", color = Gold, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Text("প্রথম অধ্যায়", color = Gold, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        val paragraphs = listOf(
            "বিকেলের আলোটা ধীরে ধীরে নরম হয়ে আসছিল। জানালার পাশে বসে থাকা মেয়েটি বাইরের আকাশের দিকে তাকিয়ে ছিল। দিনের শেষে আকাশের রং বদলে যাওয়ার মধ্যে অদ্ভুত এক মায়া থাকে—যেন অনেক না বলা কথা সেখানে জমে আছে।",
            "দূরে কোথাও পাখির ডাক শোনা যাচ্ছিল। চারপাশের পরিচিত শব্দগুলোও আজ কেমন অন্যরকম লাগছিল। সে জানত না, এই সাধারণ বিকেলটাই একদিন তার স্মৃতির পাতায় আলাদা জায়গা করে নেবে।",
            "কিছু মানুষ জীবনে ধীরে ধীরে পরিচিত হয়। প্রথমে অল্প কিছু কথা, তারপর ছোট ছোট অভ্যাস, আর একসময় তাদের উপস্থিতি দিনের স্বাভাবিক অংশ হয়ে যায়।",
            "সে বইয়ের পাতায় চোখ রাখল, কিন্তু মন পড়ে রইল জানালার বাইরে। গল্পের চরিত্রগুলো যেন আজ তার নিজের জীবনের সঙ্গেই কোথাও মিশে যাচ্ছিল।"
        )
        repeat(4) {
            paragraphs.forEach { Text(it, color = Paper, fontSize = 18.sp, lineHeight = 32.sp) }
        }
        Text("— অধ্যায়ের সমাপ্তি —", color = Gold)
    }
}

@Composable
private fun SimpleScreen(nav: NavHostController, title: String, message: String) {
    PageScaffold(nav, title) { Text(message, color = Paper, fontSize = 18.sp) }
}

@Composable
private fun PageScaffold(nav: NavHostController, title: String, content: @Composable ColumnScope.() -> Unit) {
    BackHandler { nav.popBackStack() }
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("← ফিরে যাও", color = Gold, modifier = Modifier.clickable { nav.popBackStack() })
        Text(title, color = Paper, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        content()
    }
}
