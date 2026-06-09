package ni.edu.uam.practicatest

class TaskManager {
    private val _tareas = mutableListOf<Tarea>()
    val tareas: List<Tarea> get() = _tareas

    fun agregarTarea(titulo: String, descripcion: String) {
        val nuevaTarea = Tarea(
            id = if (_tareas.isEmpty()) 1 else _tareas.maxOf { it.id } + 1,
            titulo = titulo,
            descripcion = descripcion
        )
        _tareas.add(nuevaTarea)
    }

    fun eliminarTarea(id: Int) {
        _tareas.removeAll { it.id == id }
    }

    fun marcarComoCompletada(id: Int) {
        _tareas.find { it.id == id }?.estado = EstadoTarea.COMPLETADA
    }

    fun obtenerTareasPendientes(): List<Tarea> {
        return _tareas.filter { it.estado == EstadoTarea.PENDIENTE }
    }

    fun contarTareasPendientes(): Int {
        return obtenerTareasPendientes().size
    }
    
    // Funciones para el Reto Adicional (Actividad 7)
    fun obtenerTareasCompletadas(): List<Tarea> {
        return _tareas.filter { it.estado == EstadoTarea.COMPLETADA }
    }

    fun obtenerTareasOrdenadas(): List<Tarea> {
        return _tareas.sortedBy { it.titulo }
    }

    fun obtenerPorcentajeCompletado(): Float {
        if (_tareas.isEmpty()) return 0f
        return (obtenerTareasCompletadas().size.toFloat() / _tareas.size.toFloat()) * 100
    }
}
