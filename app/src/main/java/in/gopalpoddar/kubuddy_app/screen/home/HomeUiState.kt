package `in`.gopalpoddar.kubuddy_app.screen.home

data class HomeUiState(
    val semester: String = "",
    val notice: String = "",
    val isNoticeLoading: Boolean = false,
    val noticeError: String? = null
)
