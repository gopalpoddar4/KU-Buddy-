package `in`.gopalpoddar.kubuddy_app.domain.model

data class ParentModel(
    val name: String? = "",
    val child: List<ChildModel>? = null
)
