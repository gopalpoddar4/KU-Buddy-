package `in`.gopalpoddar.kubuddy_app.data.local.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import `in`.gopalpoddar.kubuddy_app.data.local.db.entity.RecentPdfEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface RecentPdfDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRecentPdf(pdfEntity: RecentPdfEntity)

    @Query("SELECT * FROM recent_pdf ORDER BY lastOpenedAT DESC LIMIT 5")
    fun getRecentPdf(): Flow<List<RecentPdfEntity>>
}