package app.tinglan.core

data class Book(
    val id: String,
    val title: String,
    val author: String = "",
    val group: String = "全部",
    val progress: Float = 0f,
    val chapterCount: Int = 0,
    val spineColor: Long = 0xFF8E2432
)

val sampleBooks = listOf(
    Book("1", "让仙门再次伟大", "鹤守月满池", "仙侠", .42f, 532, 0xFFC98A9A),
    Book("2", "苟在初圣魔门当人材", "鹤守月满池", "仙侠", .68f, 480, 0xFFEEF0EA),
    Book("3", "碧阳仙门", "", "仙侠", 0f, 320, 0xFF8E2432),
    Book("4", "玄鉴仙族", "季越人", "仙侠", .31f, 900, 0xFFA8C8A2),
    Book("5", "夜无疆", "辰东", "完本", .12f, 600, 0xFFE6C3C8),
    Book("6", "赤心巡天", "情何以甚", "完本", 1f, 1100, 0xFF7D9B84),
    Book("7", "道诡异仙", "狐尾的笔", "完本", .55f, 700, 0xFFB5C48E),
    Book("8", "诡秘之主", "爱潜水的乌贼", "完本", .8f, 1400, 0xFFF2EEE8),
    Book("9", "牧神记", "宅猪", "完本", .2f, 800, 0xFF22304F),
    Book("10", "完美世界", "辰东", "完本", .1f, 2000, 0xFF9FC6CC),
    Book("11", "圣墟", "辰东", "完本", .05f, 1600, 0xFF2C4A52),
    Book("12", "遮天", "辰东", "完本", .9f, 1800, 0xFFE3CF9A)
)
