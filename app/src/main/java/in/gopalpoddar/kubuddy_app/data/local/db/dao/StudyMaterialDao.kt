package `in`.gopalpoddar.kubuddy_app.data.local.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import `in`.gopalpoddar.kubuddy_app.data.local.db.entity.StudyMaterialEntity

@Dao
interface StudyMaterialDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertStudyMaterial(data: List<StudyMaterialEntity>)

    @Query("SELECT * FROM study_material WHERE type = :type AND semester = :semester")
    suspend fun getStudyMaterial(type: String, semester: String): List<StudyMaterialEntity>

    @Query("DELETE FROM study_material")
    suspend fun deleteStudyMaterial()

    @Transaction
    suspend fun refreshStudyMaterial(data: List<StudyMaterialEntity>) {
        deleteStudyMaterial()
        insertStudyMaterial(data)
    }
}
