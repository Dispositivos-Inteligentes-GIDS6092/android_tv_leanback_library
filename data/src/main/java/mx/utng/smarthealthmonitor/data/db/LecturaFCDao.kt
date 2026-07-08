package mx.utng.smarthealthmonitor.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow
import mx.utng.smarthealthmonitor.data.model.LecturaFC

@Dao
interface LecturaFCDao {
    
    @Insert
    suspend fun insertar(lectura: LecturaFC): Long
    
    @Query("SELECT * FROM lecturas_fc ORDER BY timestamp DESC")
    fun obtenerHistorial(): Flow<List<LecturaFC>>
    
    // NUEVO: Obtener por ID para el DetailFragment
    @Query("SELECT * FROM lecturas_fc WHERE id = :id LIMIT 1")
    suspend fun obtenerPorId(id: Int): LecturaFC?
    
    // NUEVO: Últimos 5 registros para tendencia
    @Query("SELECT * FROM lecturas_fc ORDER BY timestamp DESC LIMIT 5")
    suspend fun obtenerUltimos5(): List<LecturaFC>
}
