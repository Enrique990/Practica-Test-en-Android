package ni.edu.uam.practicatest

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class TaskManagerTest {

    private lateinit var taskManager: TaskManager

    @Before
    fun setup() {
        taskManager = TaskManager()
    }

    @Test
    fun agregarUnaTarea_IncrementaElTamano() {
        taskManager.agregarTarea("Estudiar Kotlin", "Repasar pruebas unitarias")
        assertEquals(1, taskManager.tareas.size)
    }

    @Test
    fun eliminarUnaTarea_LaQuitaDeLaLista() {
        taskManager.agregarTarea("Tarea a eliminar", "")
        val id = taskManager.tareas[0].id
        taskManager.eliminarTarea(id)
        assertTrue(taskManager.tareas.isEmpty())
    }

    @Test
    fun completarUnaTarea_CambiaSuEstado() {
        taskManager.agregarTarea("Tarea incompleta", "")
        val id = taskManager.tareas[0].id
        taskManager.marcarComoCompletada(id)
        assertEquals(EstadoTarea.COMPLETADA, taskManager.tareas[0].estado)
    }

    @Test
    fun contarTareasPendientes_RetornaValorCorrecto() {
        taskManager.agregarTarea("T1", "") // Pendiente
        taskManager.agregarTarea("T2", "") // Pendiente
        taskManager.agregarTarea("T3", "")
        taskManager.marcarComoCompletada(taskManager.tareas[2].id) // 1 Completada, 2 Pendientes

        assertEquals(2, taskManager.contarTareasPendientes())
    }

    @Test
    fun listaVacia_RetornaCeroPendientes() {
        assertEquals(0, taskManager.contarTareasPendientes())
    }
}