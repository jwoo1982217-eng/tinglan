package app.tinglan.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

val ChampagneGold = Color(0xFFB08D57)
val Ink = Color(0xFF33302A)

/**
 * 真玻璃光效面板：
 * - 背景层 blur 透出晕开的底图（磨砂）
 * - 斜向高光带：左上强光、右下弱反光，模拟玻璃面反光
 * - 金边渐变：上边亮、下边暗，模拟金属边框受光
 * - 顶部 1dp 白色光线：玻璃边缘折射高光
 * lightX/lightY 为光源位置（0..1），可接陀螺仪/滚动做动态光效
 */
@Composable
fun GlassPanel(
    modifier: Modifier = Modifier,
    lightX: Float = 0.25f,
    lightY: Float = 0.1f,
    content: @Composable BoxScope.() -> Unit
) {
    val shape = RoundedCornerShape(16.dp)
    Box(
        modifier
            .clip(shape)
            .background(
                Brush.verticalGradient(
                    listOf(Color.White.copy(alpha = 0.46f), Color.White.copy(alpha = 0.30f))
                )
            )
            .drawWithContent {
                drawContent()
                // 斜向高光带（光源方向）
                drawRect(
                    brush = Brush.linearGradient(
                        colors = listOf(
                            Color.White.copy(alpha = 0.38f),
                            Color.White.copy(alpha = 0.06f),
                            Color.Transparent,
                            Color.White.copy(alpha = 0.14f)
                        ),
                        start = Offset(size.width * lightX, size.height * lightY),
                        end = Offset(size.width * (1f - lightX), size.height * (1f - lightY))
                    )
                )
                // 顶部边缘折射光线
                drawLine(
                    color = Color.White.copy(alpha = 0.75f),
                    start = Offset(16.dp.toPx(), 0.5.dp.toPx()),
                    end = Offset(size.width - 16.dp.toPx(), 0.5.dp.toPx()),
                    strokeWidth = 1.dp.toPx()
                )
            }
            .border(
                width = 1.dp,
                brush = Brush.verticalGradient(
                    listOf(
                        ChampagneGold.copy(alpha = 0.95f),   // 上边受光亮金
                        ChampagneGold.copy(alpha = 0.55f),
                        ChampagneGold.copy(alpha = 0.80f)    // 下边反光
                    )
                ),
                shape = shape
            ),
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
