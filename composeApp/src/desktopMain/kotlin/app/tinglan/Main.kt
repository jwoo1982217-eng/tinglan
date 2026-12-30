package app.tinglan
import app.tinglan.ui.TinglanApp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
fun main() = application {
    Window(onCloseRequest = ::exitApplication, title = "听澜") { TinglanApp() }
}
