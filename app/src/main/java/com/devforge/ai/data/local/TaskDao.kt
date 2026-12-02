package com.devforge.ai.data.local
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow
@Dao
interface TaskDao {
 @Query("SELECT * FROM project_tasks ORDER BY createdAt DESC")
 fun observeAll():Flow<List<TaskEntity>>
 @Insert
 suspend fun insert(task:TaskEntity):Long
}
