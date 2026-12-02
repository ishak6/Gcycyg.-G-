package com.devforge.ai.di
import android.content.Context
import androidx.room.Room
import com.devforge.ai.data.local.DevForgeDatabase
import com.devforge.ai.data.local.TaskDao
import com.devforge.ai.data.repository.RoomTaskRepository
import com.devforge.ai.domain.repository.TaskRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
 @Provides @Singleton
 fun database(@ApplicationContext context:Context):DevForgeDatabase =
  Room.databaseBuilder(context,DevForgeDatabase::class.java,"devforge.db").build()
 @Provides fun taskDao(db:DevForgeDatabase):TaskDao=db.taskDao()
}
@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
 @Binds @Singleton
 abstract fun repository(impl:RoomTaskRepository):TaskRepository
}
