package com.devforge.ai.presentation
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.devforge.ai.domain.repository.TaskRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
@HiltViewModel
class MainViewModel @Inject constructor(private val repository:TaskRepository):ViewModel() {
 val tasks=repository.observeTasks().stateIn(viewModelScope,SharingStarted.WhileSubscribed(5_000),emptyList())
 fun submitTask(instruction:String) {
  if(instruction.isBlank()) return
  viewModelScope.launch { repository.createTask(instruction) }
 }
}
