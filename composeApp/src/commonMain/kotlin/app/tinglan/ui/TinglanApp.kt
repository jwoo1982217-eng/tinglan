package app.tinglan.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Paper = Color(0xFFF4EFE4)
private val InkMain = Color(0xFF2C2620)
private val Accent = Color(0xFF315C4D)

@Composable
fun TinglanApp() {
    var tab by remember { mutableStateOf(0) }
    MaterialTheme(colorScheme = lightColorScheme(primary = Accent, background = Paper, onBackground = InkMain)) {
        Scaffold(
            containerColor = Paper,
            bottomBar = {
                NavigationBar(containerColor = Color.White) {
                    listOf("书架", "发现", "听书", "我的").forEachIndexed { i, label ->
                        NavigationBarItem(selected = tab == i, onClick = { tab = i },
                            icon = {}, label = { Text(label) })
                    }
                }
            }
        ) { padding ->
            Box(Modifier.padding(padding).fillMaxSize()) {
                when (tab) {
                    0 -> BookshelfScreen()
                    1 -> Placeholder("发现", "搜书插件在这里聚合搜索")
                    2 -> Placeholder("听书", "选音色，听当前章节")
                    else -> Placeholder("我的", "插件管理与设置")
                }
            }
        }
    }
}

@Composable
private fun BookshelfScreen() {
    Column(Modifier.padding(20.dp)) {
        Text("书架", fontSize = 26.sp, fontWeight = FontWeight.Bold, color = InkMain)
        Text("继续上次的阅读", fontSize = 13.sp, color = Color.Gray)
        Spacer(Modifier.height(16.dp))
        Card(shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
            Column(Modifier.padding(18.dp)) {
                Text("还没有书", fontWeight = FontWeight.Bold, fontSize = 17.sp)
                Text("去「发现」搜一本，或导入本地 TXT / EPUB", color = Color.Gray, fontSize = 13.sp)
            }
        }
    }
}

@Composable
private fun Placeholder(title: String, sub: String) {
    Column(Modifier.padding(20.dp)) {
        Text(title, fontSize = 26.sp, fontWeight = FontWeight.Bold, color = InkMain)
        Text(sub, fontSize = 13.sp, color = Color.Gray)
    }
}
