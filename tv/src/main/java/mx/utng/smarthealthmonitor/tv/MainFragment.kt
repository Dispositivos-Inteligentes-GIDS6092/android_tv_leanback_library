package mx.utng.smarthealthmonitor.tv

import android.os.Bundle
import android.view.View
import androidx.core.content.ContextCompat
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.leanback.app.BrowseSupportFragment
import androidx.leanback.widget.ArrayObjectAdapter
import androidx.leanback.widget.HeaderItem
import androidx.leanback.widget.ListRow
import androidx.leanback.widget.ListRowPresenter
import androidx.leanback.widget.OnItemViewClickedListener
import kotlinx.coroutines.launch
import mx.utng.smarthealthmonitor.data.model.LecturaFC

class MainFragment : BrowseSupportFragment() {

    private val viewModel: TvViewModel by viewModels()
    private lateinit var historialAdapter: ArrayObjectAdapter
    private lateinit var alertasAdapter: ArrayObjectAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        title = "SmartHealth TV"
        headersState = HEADERS_ENABLED
        brandColor = ContextCompat.getColor(requireContext(), R.color.sh_primary)
        
        cargarFilas()
        observarDatos()
        setupEventListeners()
    }

    private fun setupEventListeners() {
        onItemViewClickedListener = OnItemViewClickedListener { _, item, _, _ ->
            if (item is LecturaFC) {
                val status = if (item.esNormal) "Normal" else "¡ALERTA!"
                Toast.makeText(
                    requireContext(),
                    "Lectura: ${item.valorBpm} BPM ($status) a las ${item.hora}",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    private fun cargarFilas() {
        val rowsAdapter = ArrayObjectAdapter(ListRowPresenter())
        
        // Fila historial - reactiva
        historialAdapter = ArrayObjectAdapter(FCCardPresenter())
        rowsAdapter.add(ListRow(HeaderItem("Historial FC"), historialAdapter))
        
        // Fila alertas - reactiva
        alertasAdapter = ArrayObjectAdapter(FCCardPresenter())
        rowsAdapter.add(ListRow(HeaderItem("Alertas recientes"), alertasAdapter))
        
        this.adapter = rowsAdapter
    }

    private fun observarDatos() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                // Observar historial
                launch {
                    viewModel.historial.collect { lecturas ->
                        actualizarAdapter(historialAdapter, lecturas)
                    }
                }
                
                // Observar alertas (filtrar lecturas anormales)
                launch {
                    viewModel.historial.collect { lecturas ->
                        val alertas = lecturas.filter { !it.esNormal }.take(5)
                        actualizarAdapter(alertasAdapter, alertas)
                    }
                }
            }
        }
    }

    private fun actualizarAdapter(adapter: ArrayObjectAdapter, data: List<LecturaFC>) {
        adapter.clear()
        data.forEach { adapter.add(it) }
    }
}
