package `in`.gopalpoddar.kubuddy_app.data.local.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import `in`.gopalpoddar.kubuddy_app.data.local.db.dao.RecentPdfDao
import `in`.gopalpoddar.kubuddy_app.data.local.db.dao.StudyMaterialDao
import `in`.gopalpoddar.kubuddy_app.data.local.db.entity.RecentPdfEntity
import `in`.gopalpoddar.kubuddy_app.data.local.db.entity.StudyMaterialEntity

@Database(entities = [StudyMaterialEntity::class, RecentPdfEntity::class], version = 2, exportSchema = true)
abstract class AppDatabase : RoomDatabase() {

    abstract fun studyMaterialDao(): StudyMaterialDao
    abstract fun recentPdfDAo(): RecentPdfDao


    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "kubuddy_db"
                ).addMigrations(MIGRATION_1_2).build()
                INSTANCE = instance
                instance
            }
        }

        val MIGRATION_1_2 = object : Migration(1,2){
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                CREATE TABLE IF NOT EXISTS `recent_pdf` (
                `id` TEXT NOT NULL,
                `name` TEXT NOT NULL,
                `url` TEXT NOT NULL,
                `lastOpenedAT` INTEGER NOT NULL,
                PRIMARY KEY(`id`)
              )
              """.trimIndent()
                )
            }

        }
    }
}
