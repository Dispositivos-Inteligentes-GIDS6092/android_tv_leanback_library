package mx.utng.smarthealthmonitor.data

import android.content.Context
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import mx.utng.smarthealthmonitor.data.db.SmartHealthDatabase
import mx.utng.smarthealthmonitor.data.model.LecturaFC
import java.text.SimpleDateFormat
import java.util.*

object SmartHealthRepository {
    private val _fcFlow = MutableStateFlow(0)
    val fcFlow: StateFlow<Int> = _fcFlow.asStateFlow()

    private var database: SmartHealthDatabase? = null

    fun init(context: Context) {
        database = SmartHealthDatabase.getDatabase(context)
    }

    fun actualizarFC(valor: Int) {
        _fcFlow.value = valor
        val lectura = LecturaFC(
            valorBpm = valor,
            hora = SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(Date()),
            esNormal = valor <= 100
        )
        insertarLectura(lectura)
    }

    fun insertarLectura(lectura: LecturaFC) {
        CoroutineScope(Dispatchers.IO).launch {
            database?.lecturaDao()?.insertar(lectura)
        }
    }

    // Ahora el historial viene directamente de la base de datos de Room
    fun obtenerHistorial(): Flow<List<LecturaFC>> {
        return database?.lecturaDao()?.obtenerHistorial() ?: flowOf(emptyList())
    }

    suspend fun iniciarSimulador() {
        while (true) {
            delay(5000)
            val nuevoValor = (60..120).random()
            actualizarFC(nuevoValor)
        }
    }
}
