package mx.utng.smarthealthmonitor.tv

import android.app.Application
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import mx.utng.smarthealthmonitor.data.SmartHealthRepository

class SmartHealthTVApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        SmartHealthRepository.init(this)
        
        // Iniciar simulador para ver movimiento en la UI
        CoroutineScope(Dispatchers.Main).launch {
            SmartHealthRepository.iniciarSimulador()
        }
    }
}
