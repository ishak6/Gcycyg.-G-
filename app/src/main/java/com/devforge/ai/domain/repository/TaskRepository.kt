package com.devforge.ai.domain.repository
import com.devforge.ai.domain.model.ProjectTask
import kotlinx.coroutines.flow.Flow
interface TaskRepository {
 fun observeTasks():Flow<List<ProjectTask>>
 suspend fun createTask(instruction:String):Long
}
