package app.tinglan.ui

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import app.tinglan.core.sampleBooks
import app.tinglan.ui.shelf.SpineRow
import kotlin.math.roundToInt

private val Paper = Color(0xFFF4EFE6)
private val InkMain = Color(0xFF2C2620)
private val Accent = Color(0xFF8E2432)
private val Gold = Color(0xFFC9A227)

@Composable
fun TinglanApp() {
    var tab by remember { mutableStateOf(0) }
    MaterialTheme(colorScheme = lightColorScheme(primary = Accent, background = Paper, onBackground = InkMain)) {
        Box(Modifier.fillMaxSize().background(
            Brush.verticalGradient(listOf(Color(0xFFF7F2E9), Color(0xFFEEE4D2))))) {
            Column(Modifier.fillMaxSize().padding(bottom = 96.dp)) {
                when (tab) {
                    0 -> ShelfPage()
                    1 -> Placeholder("发现", "导入搜书插件或 JS 书源后，在这里搜书")
                    2 -> Placeholder("听书", "选一本书，配上音色开始听")
                    else -> Placeholder("我的", "插件、书源、音色、API 与主题都在这里管")
                }
            }
            GlassNav(tab, { tab = it }, Modifier.align(Alignment.BottomCenter).padding(bottom = 22.dp))
        }
    }
}

@Composable
private fun ShelfPage() {
    var filter by remember { mutableStateOf("全部") }
    val groups = listOf("全部", "在读", "仙侠", "完本")
    val books = sampleBooks.filter {
        when (filter) {
            "全部" -> true
            "在读" -> it.progress in 0.01f..0.99f
            else -> it.group == filter
        }
    }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 20.dp)) {
        Spacer(Modifier.height(52.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(38.dp).clip(CircleShape)
                .background(Brush.linearGradient(listOf(Color(0xFF8E2432), Color(0xFFC9A227)))),
                contentAlignment = Alignment.Center) {
                Text("澜", color = Color.White, fontSize = 17.sp, fontFamily = FontFamily.Serif, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.width(10.dp))
            Column {
                Text("听澜", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = InkMain)
                Text("${sampleBooks.size} 本 · 在读 ${sampleBooks.count { it.progress in 0.01f..0.99f }} 本",
                    fontSize = 12.sp, color = InkMain.copy(alpha = .55f))
            }
            Spacer(Modifier.weight(1f))
            Box(Modifier.size(34.dp).clip(CircleShape).background(Color.White.copy(alpha = .65f))
                .border(1.dp, Gold.copy(alpha = .5f), CircleShape), contentAlignment = Alignment.Center) {
                Text("+", fontSize = 20.sp, color = InkMain)
            }
        }
        Spacer(Modifier.height(18.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            groups.forEach { g ->
                val sel = g == filter
                Box(Modifier.clip(RoundedCornerShape(50))
                    .background(if (sel) InkMain else Color.White.copy(alpha = .6f))
                    .border(1.dp, if (sel) InkMain else Gold.copy(alpha = .45f), RoundedCornerShape(50))
                    .clickable { filter = g }.padding(horizontal = 16.dp, vertical = 7.dp)) {
                    Text(g, fontSize = 13.sp, color = if (sel) Paper else InkMain)
                }
            }
        }
        Spacer(Modifier.height(22.dp))
        books.chunked(6).forEach { row ->
            SpineRow(row)
            Spacer(Modifier.height(26.dp))
        }
        if (books.isEmpty()) Text("这一组还没有书", color = InkMain.copy(alpha = .5f), fontSize = 14.sp)
    }
}

@Composable
private fun Placeholder(title: String, hint: String) {
    Column(Modifier.fillMaxSize().padding(horizontal = 20.dp)) {
        Spacer(Modifier.height(64.dp))
        Text(title, fontSize = 26.sp, fontWeight = FontWeight.Bold, color = InkMain, fontFamily = FontFamily.Serif)
        Spacer(Modifier.height(10.dp))
        Text(hint, fontSize = 14.sp, color = InkMain.copy(alpha = .55f))
    }
}

@Composable
private fun GlassNav(tab: Int, onTab: (Int) -> Unit, modifier: Modifier = Modifier) {
    val labels = listOf("书架", "发现", "听书", "我的")
    var widthPx by remember { mutableStateOf(1f) }
    var dragX by remember { mutableStateOf<Float?>(null) }
    val density = LocalDensity.current
    val itemW = widthPx / labels.size
    val target = dragX ?: (tab * itemW)
    val animX by animateFloatAsState(target, spring(dampingRatio = 0.55f, stiffness = 320f), label = "drop")
    val stretch = if (dragX != null) 1.25f else 1f
    Box(modifier.width(320.dp).height(62.dp)
        .onSizeChanged { widthPx = it.width.toFloat() }
        .clip(RoundedCornerShape(50))
        .background(Color.White.copy(alpha = .55f))
        .border(1.dp, Color.White.copy(alpha = .8f), RoundedCornerShape(50))
        .pointerInput(Unit) {
            detectHorizontalDragGestures(
                onDragStart = { dragX = (it.x - itemW / 2).coerceIn(0f, widthPx - itemW) },
                onHorizontalDrag = { change, _ ->
                    dragX = (change.position.x - itemW / 2).coerceIn(0f, widthPx - itemW)
                },
                onDragEnd = {
                    val idx = ((dragX ?: 0f) / itemW).roundToInt().coerceIn(0, labels.lastIndex)
                    onTab(idx); dragX = null
                },
                onDragCancel = { dragX = null }
            )
        }) {
        Box(Modifier.offset { IntOffset(animX.roundToInt(), 0) }
            .width(with(density) { (itemW * stretch).toDp() }).fillMaxHeight().padding(5.dp)
            .clip(RoundedCornerShape(50))
            .background(Brush.verticalGradient(listOf(Color.White.copy(alpha = .95f), Color.White.copy(alpha = .55f))))
            .border(1.dp, Gold.copy(alpha = .65f), RoundedCornerShape(50)))
        Row(Modifier.fillMaxSize()) {
            labels.forEachIndexed { i, label ->
                Box(Modifier.weight(1f).fillMaxHeight().clickable { onTab(i) },
                    contentAlignment = Alignment.Center) {
                    Text(label, fontSize = 14.sp,
                        fontWeight = if (i == tab) FontWeight.Bold else FontWeight.Normal,
                        color = InkMain.copy(alpha = if (i == tab) 1f else .6f))
                }
            }
        }
    }
}
