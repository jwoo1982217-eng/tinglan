package app.tinglan

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

val ChampagneGold = Color(0xFFB08D57)
val Ink = Color(0xFF33302A)

/** 磨砂玻璃面板：半透明白 + 金边 + 内高光。背景层需另行 blur 后垫底。 */
@Composable
fun GlassPanel(modifier: Modifier = Modifier, content: @Composable BoxScope.() -> Unit) {
    val shape = RoundedCornerShape(16.dp)
    Box(
        modifier
            .clip(shape)
            .background(
                Brush.verticalGradient(
                    listOf(Color.White.copy(alpha = 0.46f), Color.White.copy(alpha = 0.34f))
                )
            )
            .border(1.dp, ChampagneGold.copy(alpha = 0.85f), shape),
        content = content
    )
}

/** 背景插画模糊层：铺满后 blur，玻璃面板浮其上透出晕开的底图。 */
@Composable
fun FrostedBackdrop(modifier: Modifier = Modifier, content: @Composable BoxScope.() -> Unit) {
    Box(modifier.background(Brush.linearGradient(
        listOf(Color(0xFFDFE8EE), Color(0xFFF2EAD9), Color(0xFFCFDCE6))
    ))) {
        // TODO: 换主题背景图 Image(painterResource) 并 .blur(18.dp)
        Box(Modifier.matchParentSize().blur(18.dp))
        content()
    }
}
