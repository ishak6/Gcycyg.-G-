package com.devforge.ai.data.local
import androidx.room.Database
import androidx.room.RoomDatabase
@Database(entities=[TaskEntity::class],version=1,exportSchema=false)
abstract class DevForgeDatabase:RoomDatabase() {
 abstract fun taskDao():TaskDao
}
