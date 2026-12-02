package com.devforge.ai.data.local
import androidx.room.Entity
import androidx.room.PrimaryKey
@Entity(tableName="project_tasks")
data class TaskEntity(
 @PrimaryKey(autoGenerate=true) val id:Long=0,
 val instruction:String,
 val status:String="QUEUED",
 val createdAt:Long=System.currentTimeMillis(),
 val summary:String?=null
)
