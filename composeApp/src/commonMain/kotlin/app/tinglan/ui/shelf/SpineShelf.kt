package app.tinglan.ui.shelf

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import app.tinglan.core.Book

private fun inkOn(bg: Color): Color {
    val lum = 0.299f * bg.red + 0.587f * bg.green + 0.114f * bg.blue
    return if (lum > 0.55f) Color(0xFF4A4033) else Color(0xFFE8C97A)
}

@Composable
fun BookSpine(book: Book, lean: Float = 0f, onClick: () -> Unit = {}) {
    val bg = Color(book.spineColor)
    val ink = inkOn(bg)
    val height = (118 + (book.chapterCount % 5) * 7).dp
    val width = (30 + (book.chapterCount % 4) * 3).dp
    Box(
        Modifier
            .padding(horizontal = if (lean != 0f) 10.dp else 1.5.dp)
            .rotate(lean)
            .width(width).height(height)
            .shadow(3.dp, RoundedCornerShape(3.dp, 5.dp, 2.dp, 2.dp))
            .background(bg, RoundedCornerShape(3.dp, 5.dp, 2.dp, 2.dp))
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Column(Modifier.fillMaxSize().padding(vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween) {
            Box(Modifier.fillMaxWidth(.6f).height(2.dp).background(ink.copy(alpha = .5f)))
            Text(book.title, color = ink, fontSize = 12.sp, fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Serif, lineHeight = 15.sp,
                modifier = Modifier.weight(1f).rotate(90f), maxLines = 1)
            Box(Modifier.fillMaxWidth(.6f).height(2.dp).background(ink.copy(alpha = .5f)))
        }
    }
}

@Composable
fun SpineRow(books: List<Book>, onBook: (Book) -> Unit = {}) {
    Column {
        Row(
            Modifier.horizontalScroll(rememberScrollState()).padding(horizontal = 2.dp),
            verticalAlignment = Alignment.Bottom,
            horizontalArrangement = Arrangement.spacedBy(3.dp)
        ) {
            books.forEachIndexed { i, b ->
                BookSpine(b, lean = if (i == books.lastIndex && books.size < 6) 11f else 0f) { onBook(b) }
            }
        }
        Box(
            Modifier.fillMaxWidth().height(10.dp)
                .shadow(6.dp, RoundedCornerShape(2.dp))
                .background(Brush.verticalGradient(listOf(Color(0xFFDCC7A2), Color(0xFFB89A6C))),
                    RoundedCornerShape(2.dp))
        )
    }
}
