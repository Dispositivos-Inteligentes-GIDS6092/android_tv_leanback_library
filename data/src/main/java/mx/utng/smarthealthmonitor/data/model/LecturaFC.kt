package mx.utng.smarthealthmonitor.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "lecturas_fc")
data class LecturaFC(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val valorBpm: Int,
    val hora: String,
    val esNormal: Boolean = true,
    val timestamp: Long = System.currentTimeMillis()
)
