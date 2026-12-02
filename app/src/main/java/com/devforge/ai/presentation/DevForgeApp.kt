package com.devforge.ai.presentation
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.devforge.ai.domain.model.ProjectTask
private enum class Tab { BUILD,TASKS,SETTINGS }
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DevForgeApp(vm:MainViewModel=hiltViewModel()) {
 var tab by remember { mutableStateOf(Tab.BUILD) }
 var prompt by remember { mutableStateOf("") }
 val tasks by vm.tasks.collectAsStateWithLifecycle()
 Scaffold(
  topBar={TopAppBar(title={Text("DevForge AI")})},
  bottomBar={
   NavigationBar {
    NavigationBarItem(tab==Tab.BUILD,{tab=Tab.BUILD},{Icon(Icons.Default.Add,null)},label={Text("Build")})
    NavigationBarItem(tab==Tab.TASKS,{tab=Tab.TASKS},{Icon(Icons.Default.History,null)},label={Text("Tasks")})
    NavigationBarItem(tab==Tab.SETTINGS,{tab=Tab.SETTINGS},{Icon(Icons.Default.Settings,null)},label={Text("Settings")})
   }
  }
 ) { inset ->
  when(tab) {
   Tab.BUILD -> Column(Modifier.fillMaxSize().padding(inset).padding(20.dp),verticalArrangement=Arrangement.spacedBy(16.dp)) {
    Text("Your autonomous development workspace",fontWeight=FontWeight.Bold)
    Text("Describe what you want to build in Bengali or English.")
    OutlinedTextField(prompt,{prompt=it},Modifier.fillMaxWidth(),minLines=4,label={Text("What should DevForge build?")})
    Button(onClick={vm.submitTask(prompt);prompt=""},enabled=prompt.isNotBlank(),modifier=Modifier.fillMaxWidth()) { Text("Create task") }
    Text("Recent tasks",fontWeight=FontWeight.SemiBold)
    tasks.take(3).forEach { TaskCard(it) }
   }
   Tab.TASKS -> LazyColumn(Modifier.fillMaxSize().padding(inset),contentPadding=PaddingValues(20.dp),verticalArrangement=Arrangement.spacedBy(12.dp)) {
    item { Text("Task history",fontWeight=FontWeight.Bold) }
    items(tasks,key={it.id}) { TaskCard(it) }
    if(tasks.isEmpty()) item { Text("No tasks yet. Create your first task from Build.") }
   }
   Tab.SETTINGS -> Column(Modifier.fillMaxSize().padding(inset).padding(20.dp),verticalArrangement=Arrangement.spacedBy(12.dp)) {
    Text("Settings",fontWeight=FontWeight.Bold)
    Text("AI providers, API keys, agents, GitHub and build-runner setup are not implemented yet.")
    Text("No API keys are embedded in this application.")
   }
  }
 }
}
@Composable
private fun TaskCard(task:ProjectTask) {
 Card(Modifier.fillMaxWidth(),shape=RoundedCornerShape(16.dp),colors=CardDefaults.cardColors()) {
  Column(Modifier.padding(16.dp),verticalArrangement=Arrangement.spacedBy(6.dp)) {
   Text(task.instruction,fontWeight=FontWeight.Medium)
   Text("Status: ${task.status}")
   task.summary?.let { Text(it) }
  }
 }
}
