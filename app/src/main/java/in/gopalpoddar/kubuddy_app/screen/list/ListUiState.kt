package `in`.gopalpoddar.kubuddy_app.screen.list

import `in`.gopalpoddar.kubuddy_app.domain.model.ParentModel

data class ListUiState(
    val isLoading: Boolean = false,
    val data: List<ParentModel> = emptyList(),
    val error: String? = null
)
