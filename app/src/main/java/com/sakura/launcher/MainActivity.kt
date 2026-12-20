package com.sakura.launcher

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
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
    Surface(Modifier.fillMaxSize(), color = Color(0xFFFFF7FA)) {
        Column(
            Modifier.fillMaxSize().background(
                Brush.verticalGradient(listOf(Color(0xFFFFF7FA), Color(0xFFFFE6EF), Color(0xFFFFF7FA)))
            ).padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("SAKURA LAUNCHER", color = Ink, fontWeight = FontWeight.Bold)
                Text("🌸", fontSize = 26.sp)
            }
            Spacer(Modifier.height(12.dp))
            Text("Твой мир.\nТвоя история.", color = Ink, fontSize = 34.sp, lineHeight = 40.sp, fontWeight = FontWeight.ExtraBold)
            Text("Нежный портал в Minecraft Java Edition", color = Color(0xFF9D6078))
            Box(
                Modifier.fillMaxWidth().weight(1f)
                    .background(Brush.linearGradient(listOf(Color(0xFFFFD6E5), Color(0xFFFFEEF4), Color(0xFFF7C2D5))), RoundedCornerShape(28.dp))
                    .padding(22.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("🌸  ☁️  🌸", fontSize = 32.sp)
                    Spacer(Modifier.height(16.dp))
                    Text("Добро пожаловать!", color = Ink, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                    Text("Здесь появятся версии игры, профили и настройки запуска.", color = Color(0xFF765464))
                }
            }
            Button(
                onClick = { },
                Modifier.fillMaxWidth().height(54.dp),
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Rose)
            ) { Text("Запуск игры — скоро", color = Color.White, fontWeight = FontWeight.Bold) }
            Text("Прототип интерфейса • версия 0.1.0", Modifier.align(Alignment.CenterHorizontally), color = Color(0xFF9D8290), fontSize = 12.sp)
        }
    }
}
