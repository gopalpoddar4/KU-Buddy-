package `in`.gopalpoddar.kubuddy_app.screen.auth.signup

data class SignUpUiState(
    val semester: String = "",
    val semesterError: String? = null,
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
    val errorMessage: String? = null
)
