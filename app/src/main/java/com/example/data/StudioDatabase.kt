package com.example.data

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "clip_progress")
data class ClipProgressEntity(
    @PrimaryKey val clipKey: String,
    val isDone: Boolean,
    val note: String = "",
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "saved_prompts")
data class SavedPromptEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val toolLabel: String,
    val aspectRatio: String,
    val content: String,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "checklist_state")
data class ChecklistStateEntity(
    @PrimaryKey val itemId: String,
    val isChecked: Boolean
)

@Dao
interface StudioDao {
    @Query("SELECT * FROM clip_progress")
    fun observeClipProgress(): Flow<List<ClipProgressEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertClipProgress(entity: ClipProgressEntity)

    @Query("SELECT * FROM clip_progress WHERE clipKey = :clipKey LIMIT 1")
    suspend fun getClipProgress(clipKey: String): ClipProgressEntity?

    @Query("SELECT * FROM saved_prompts ORDER BY createdAt DESC")
    fun observeSavedPrompts(): Flow<List<SavedPromptEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSavedPrompt(entity: SavedPromptEntity): Long

    @Query("DELETE FROM saved_prompts WHERE id = :id")
    suspend fun deleteSavedPrompt(id: Long)

    @Query("SELECT * FROM checklist_state")
    fun observeChecklistState(): Flow<List<ChecklistStateEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertChecklistState(entity: ChecklistStateEntity)
}

@Database(
    entities = [
        ClipProgressEntity::class,
        SavedPromptEntity::class,
        ChecklistStateEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class StudioDatabase : RoomDatabase() {
    abstract fun studioDao(): StudioDao

    companion object {
        @Volatile
        private var INSTANCE: StudioDatabase? = null

        fun getInstance(context: Context): StudioDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    StudioDatabase::class.java,
                    "mundo_dos_pequeninos.db"
                ).build().also { INSTANCE = it }
            }
    }
}
