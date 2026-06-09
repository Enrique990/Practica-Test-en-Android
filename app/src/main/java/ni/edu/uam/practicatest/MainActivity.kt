package ni.edu.uam.practicatest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import ni.edu.uam.practicatest.ui.theme.PracticaTestTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PracticaTestTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    TaskApp()
                }
            }
        }
    }
}

@Composable
fun TaskApp() {
    val taskManager = remember { TaskManager() }
    var listaTareas by remember { mutableStateOf(taskManager.tareas.toList()) }
    var textoTarea by remember { mutableStateOf("") }
    var filtroActual by remember { mutableStateOf("TODAS") }

    val tareasFiltradas = when (filtroActual) {
        "PENDIENTES" -> taskManager.obtenerTareasPendientes()
        "COMPLETADAS" -> taskManager.obtenerTareasCompletadas()
        else -> listaTareas
    }

    Column(modifier = Modifier.padding(16.dp)) {
        Text(text = "Gestión de Tareas", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(8.dp))

        // Actividad 3: Campo para ingresar el título
        OutlinedTextField(
            value = textoTarea,
            onValueChange = { textoTarea = it },
            label = { Text("Título de la tarea") },
            modifier = Modifier.fillMaxWidth().testTag("campo_entrada")
        )

        // Actividad 3: Botón para agregar tarea
        Button(
            onClick = {
                if (textoTarea.isNotBlank()) {
                    taskManager.agregarTarea(textoTarea, "")
                    listaTareas = taskManager.tareas.toList()
                    textoTarea = ""
                }
            },
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp).testTag("boton_agregar")
        ) {
            Text("Agregar Tarea")
        }

        // Actividad 3 y Reto: Indicador de cantidad y progreso
        Text(
            text = "Tareas pendientes: ${taskManager.contarTareasPendientes()}",
            modifier = Modifier.testTag("texto_pendientes")
        )
        Text(text = "Progreso: ${"%.1f".format(taskManager.obtenerPorcentajeCompletado())}%")

        // Reto: Filtros
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Button(onClick = { filtroActual = "TODAS" }) { Text("Todas") }
            Button(onClick = { filtroActual = "PENDIENTES" }) { Text("Pendientes") }
            Button(onClick = { filtroActual = "COMPLETADAS" }) { Text("Completadas") }
        }

        // Actividad 3: Listado mediante LazyColumn
        LazyColumn(modifier = Modifier.weight(1f).testTag("lista_tareas")) {
            items(tareasFiltradas, key = { it.id }) { tarea ->
                TaskItem(
                    tarea = tarea,
                    onToggle = {
                        taskManager.marcarComoCompletada(tarea.id)
                        listaTareas = taskManager.tareas.toList()
                    },
                    onDelete = {
                        taskManager.eliminarTarea(tarea.id)
                        listaTareas = taskManager.tareas.toList()
                    }
                )
            }
        }
    }
}

@Composable
fun TaskItem(tarea: Tarea, onToggle: () -> Unit, onDelete: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(8.dp).testTag("item_tarea"),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(text = tarea.titulo, style = MaterialTheme.typography.bodyLarge)
            Text(text = tarea.estado.name, style = MaterialTheme.typography.bodySmall)
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(
                checked = tarea.estado == EstadoTarea.COMPLETADA,
                onCheckedChange = { onToggle() },
                modifier = Modifier.testTag("check_completar")
            )
            // Actividad 3: Botón para eliminar tareas
            IconButton(onClick = onDelete, modifier = Modifier.testTag("boton_eliminar")) {
                Text("X")
            }
        }
    }
}
