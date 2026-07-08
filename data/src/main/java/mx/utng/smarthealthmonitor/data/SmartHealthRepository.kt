package mx.utng.smarthealthmonitor.data

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import mx.utng.smarthealthmonitor.data.model.LecturaFC
import java.text.SimpleDateFormat
import java.util.*

object SmartHealthRepository {
    private val _fcFlow = MutableStateFlow(0)
    val fcFlow: StateFlow<Int> = _fcFlow.asStateFlow()

    // Lista en memoria para simular Room
    private val _historial = MutableStateFlow<List<LecturaFC>>(MockData.obtenerLecturasPrueba())

    fun init(context: Context) {
        // No hace nada por ahora
    }

    fun actualizarFC(valor: Int) {
        _fcFlow.value = valor
        val lectura = LecturaFC(
            id = (System.currentTimeMillis() % 10000).toInt(),
            valorBpm = valor,
            hora = SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(Date()),
            esNormal = valor <= 100
        )
        insertarLectura(lectura)
    }

    fun insertarLectura(lectura: LecturaFC) {
        val currentList = _historial.value.toMutableList()
        currentList.add(0, lectura) // Insertar al inicio
        _historial.value = currentList.take(20) // Mantener solo las últimas 20
    }

    fun obtenerHistorial(): Flow<List<LecturaFC>> = _historial.asStateFlow()

    // Simulador de datos para que la app "se mueva"
    suspend fun iniciarSimulador() {
        while (true) {
            delay(5000) // Cada 5 segundos
            val nuevoValor = (60..120).random()
            actualizarFC(nuevoValor)
        }
    }
}
