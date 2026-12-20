package com.sakura.launcher

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF442B38)
private val Rose = Color(0xFFE88EAF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { SakuraHome() } }
    }
}

@Composable
private fun SakuraHome() {
    var showSettings by remember { mutableStateOf(false) }
    var petals by remember { mutableStateOf(true) }
    var glow by remember { mutableStateOf(true) }
    var animations by remember { mutableStateOf(true) }
    var powerSave by remember { mutableStateOf(false) }

    Surface(Modifier.fillMaxSize(), color = Color(0xFFFFF7FA)) {
        Column(
            Modifier.fillMaxSize().background(
                Brush.verticalGradient(listOf(Color(0xFFFFF7FA), Color(0xFFFFE6EF), Color(0xFFFFF7FA)))
            ).padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("SAKURA LAUNCHER", color = Ink, fontWeight = FontWeight.Bold)
                Text("🌸", fontSize = 26.sp)
            }
            Spacer(Modifier.height(8.dp))
            Text("Твой мир.\nТвоя история.", color = Ink, fontSize = 34.sp, lineHeight = 40.sp, fontWeight = FontWeight.ExtraBold)
            Text("Нежный портал в Minecraft Java Edition", color = Color(0xFF9D6078))
            Box(
                Modifier.fillMaxWidth().weight(1f)
                    .background(
                        Brush.linearGradient(listOf(Color(0xFFFFD6E5), Color(0xFFFFEEF4), Color(0xFFF7C2D5))),
                        RoundedCornerShape(28.dp)
                    ).padding(22.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(
                        Modifier.size(124.dp)
                            .background(
                                Brush.linearGradient(listOf(Color(0xFFFFBFD5), Color(0xFFFFEAF1))),
                                CircleShape
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("👧🏻", fontSize = 76.sp)
                        Text("🌸", Modifier.align(Alignment.TopEnd), fontSize = 25.sp)
                    }
                    Spacer(Modifier.height(12.dp))
                    Text("Сакура ждёт тебя!", color = Ink, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    Text("Твоя спутница в мире Minecraft", color = Color(0xFF9D6078), fontSize = 13.sp)
                    Spacer(Modifier.height(12.dp))
                    Text(if (petals) "🌸  ☁️  🌸" else "☁️  🌷  ☁️", fontSize = 30.sp)
                    Spacer(Modifier.height(12.dp))
                    Text("Добро пожаловать!", color = Ink, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Text(
                        "Здесь появятся версии игры, профили и настройки запуска.",
                        color = Color(0xFF765464)
                    )
                    Spacer(Modifier.height(12.dp))
                    Text(
                        if (powerSave) "Режим экономии выбран" else "Тема сакуры включена",
                        color = Color(0xFF9D6078),
                        fontSize = 12.sp
                    )
                }
            }
            Button(
                onClick = { },
                Modifier.fillMaxWidth().height(54.dp),
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Rose)
            ) { Text("Запуск игры — скоро", color = Color.White, fontWeight = FontWeight.Bold) }
            OutlinedButton(
                onClick = { showSettings = true },
                Modifier.fillMaxWidth().height(50.dp),
                shape = RoundedCornerShape(18.dp)
            ) { Text("🌸  Настройки Sakura", color = Ink, fontWeight = FontWeight.SemiBold) }
            Text(
                "Прототип интерфейса • версия 0.3.0",
                Modifier.align(Alignment.CenterHorizontally),
                color = Color(0xFF9D8290),
                fontSize = 12.sp
            )
        }
    }

    if (showSettings) {
        AlertDialog(
            onDismissRequest = { showSettings = false },
            title = { Text("Настройки Sakura 🌸", color = Ink, fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Внешний вид", color = Color(0xFF9D6078), fontWeight = FontWeight.Bold)
                    SettingSwitch("Лепестки сакуры", petals) { petals = it }
                    SettingSwitch("Розовое свечение", glow) { glow = it }
                    SettingSwitch("Анимации интерфейса", animations) { animations = it }
                    HorizontalDivider()
                    SettingSwitch("Режим экономии", powerSave) {
                        powerSave = it
                        if (it) {
                            petals = false
                            glow = false
                            animations = false
                        }
                    }
                    Text(
                        "Это настройки прототипа лаунчера. Игровые эффекты Minecraft пока не подключены.",
                        color = Color(0xFF8A7180),
                        fontSize = 12.sp
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = { showSettings = false }) {
                    Text("Готово", color = Rose, fontWeight = FontWeight.Bold)
                }
            },
            shape = RoundedCornerShape(24.dp),
            containerColor = Color(0xFFFFF7FA)
        )
    }
}

@Composable
private fun SettingSwitch(label: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, color = Ink, fontSize = 14.sp)
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}
