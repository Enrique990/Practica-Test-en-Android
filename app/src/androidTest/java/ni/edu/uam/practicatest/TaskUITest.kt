package ni.edu.uam.practicatest

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import org.junit.Rule
import org.junit.Test

class TaskUITest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun agregarTarea_ApareceEnLaLista() {
        composeTestRule.onNodeWithTag("campo_entrada").performTextInput("Nueva Tarea UI")
        composeTestRule.onNodeWithTag("boton_agregar").performClick()
        composeTestRule.onNodeWithText("Nueva Tarea UI").assertIsDisplayed()
    }

    @Test
    fun mostrarPendientes_LaCantidadEsCorrecta() {
        // Limpiamos y agregamos una tarea
        composeTestRule.onNodeWithTag("campo_entrada").performTextInput("Tarea de Prueba")
        composeTestRule.onNodeWithTag("boton_agregar").performClick()

        // Usamos assertTextEquals para verificar el texto completo exacto
        composeTestRule.onNodeWithTag("texto_pendientes")
            .assertTextEquals("Tareas pendientes: 1")
    }

    // --- Actividad 6: PRUEBA NEGATIVA ---
    @Test
    fun pruebaFallaIntencionalmente() {
        // Intentamos buscar una tarea que NO existe en la lista
        // Esta prueba va a fallar porque el nodo con este texto no está en la pantalla
        composeTestRule.onNodeWithText("Tarea Fantasma Que No Existe")
            .assertIsDisplayed()
    }
}