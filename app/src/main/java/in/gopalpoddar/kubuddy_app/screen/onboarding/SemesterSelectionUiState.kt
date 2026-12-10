package `in`.gopalpoddar.kubuddy_app.screen.onboarding

data class SemesterSelectionUiState(
    val semester: String = "",
    val semesterError: String? = null,
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
    val errorMessage: String? = null
)
