package mx.utng.smarthealthmonitor.data

import mx.utng.smarthealthmonitor.data.model.LecturaFC
import java.text.SimpleDateFormat
import java.util.*

object MockData {
    fun obtenerLecturasPrueba(): List<LecturaFC> {
        val format = SimpleDateFormat("HH:mm:ss", Locale.getDefault())
        val now = Date()
        
        return listOf(
            LecturaFC(
                id = 1,
                valorBpm = 72,
                hora = format.format(Date(now.time - 600000)),
                esNormal = true
            ),
            LecturaFC(
                id = 2,
                valorBpm = 68,
                hora = format.format(Date(now.time - 1200000)),
                esNormal = true
            ),
            LecturaFC(
                id = 3,
                valorBpm = 105,
                hora = format.format(Date(now.time - 1800000)),
                esNormal = false
            ),
            LecturaFC(
                id = 4,
                valorBpm = 75,
                hora = format.format(Date(now.time - 2400000)),
                esNormal = true
            ),
            LecturaFC(
                id = 5,
                valorBpm = 110,
                hora = format.format(Date(now.time - 3000000)),
                esNormal = false
            )
        )
    }
    
    fun obtenerAlertasPrueba(): List<LecturaFC> {
        val format = SimpleDateFormat("HH:mm:ss", Locale.getDefault())
        val now = Date()
        
        return listOf(
            LecturaFC(
                id = 10,
                valorBpm = 115,
                hora = format.format(Date(now.time - 300000)),
                esNormal = false
            ),
            LecturaFC(
                id = 11,
                valorBpm = 108,
                hora = format.format(Date(now.time - 900000)),
                esNormal = false
            ),
            LecturaFC(
                id = 12,
                valorBpm = 120,
                hora = format.format(Date(now.time - 1500000)),
                esNormal = false
            )
        )
    }
}
