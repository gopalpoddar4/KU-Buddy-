package `in`.gopalpoddar.kubuddy_app.data.local.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "recent_pdf")
data class RecentPdfEntity(
    @PrimaryKey(autoGenerate = false)
    val id: String,
    val name: String,
    val url: String,
    val lastOpenedAT: Long = System.currentTimeMillis()
)