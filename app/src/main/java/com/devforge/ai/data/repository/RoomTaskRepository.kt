package com.devforge.ai.data.repository
import com.devforge.ai.data.local.TaskDao
import com.devforge.ai.data.local.TaskEntity
import com.devforge.ai.domain.model.ProjectTask
import com.devforge.ai.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
class RoomTaskRepository @Inject constructor(private val dao:TaskDao):TaskRepository {
 override fun observeTasks():Flow<List<ProjectTask>> =
  dao.observeAll().map { rows -> rows.map { ProjectTask(it.id,it.instruction,it.status,it.createdAt,it.summary) } }
 override suspend fun createTask(instruction:String):Long =
  dao.insert(TaskEntity(instruction=instruction.trim()))
}
