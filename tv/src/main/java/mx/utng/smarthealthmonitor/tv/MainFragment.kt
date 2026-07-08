package mx.utng.smarthealthmonitor.tv

import android.os.Bundle
import android.view.View
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.leanback.app.BackgroundManager
import androidx.leanback.app.BrowseSupportFragment
import androidx.leanback.widget.*
import androidx.core.content.ContextCompat
import kotlinx.coroutines.launch
import mx.utng.smarthealthmonitor.data.model.LecturaFC

class MainFragment : BrowseSupportFragment() {

    private val viewModel: TvViewModel by viewModels()
    private lateinit var historialAdapter: ArrayObjectAdapter
    private lateinit var alertasAdapter: ArrayObjectAdapter
    private lateinit var backgroundManager: BackgroundManager

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        title = "SmartHealth TV"
        headersState = HEADERS_ENABLED
        brandColor = ContextCompat.getColor(requireContext(), R.color.sh_primary)
        // Franja de fondo por defecto: oscuro sobrio en vez del gris genérico de Leanback
        setDefaultBackground(R.color.sh_dark)

        prepararBackgroundManager()
        cargarFilas()
        observarDatos()

        // Cambia el color de fondo según el estado de la lectura enfocada,
        // dando una señal visual inmediata de "todo normal" vs "atención".
        setOnItemViewSelectedListener { _, item, _, _ ->
            if (item is LecturaFC) {
                val colorRes = if (item.esNormal) R.color.sh_dark else R.color.sh_error_dark
                backgroundManager.color = ContextCompat.getColor(requireContext(), colorRes)
            }
        }

        onItemViewClickedListener = OnItemViewClickedListener { _, item, _, _ ->
            if (item is LecturaFC) {
                val detail = DetailFragment.newInstance(item.id)
                parentFragmentManager.beginTransaction()
                    .replace(R.id.main_browse_fragment, detail)
                    .addToBackStack(null)
                    .commit()
            }
        }
    }

    private fun prepararBackgroundManager() {
        backgroundManager = BackgroundManager.getInstance(requireActivity())
        if (!backgroundManager.isAttached) {
            backgroundManager.attach(requireActivity().window)
        }
        backgroundManager.color = ContextCompat.getColor(requireContext(), R.color.sh_dark)
    }

    private fun setDefaultBackground(colorRes: Int) {
        view?.setBackgroundColor(ContextCompat.getColor(requireContext(), colorRes))
    }

    private fun cargarFilas() {
        val rowsAdapter = ArrayObjectAdapter(ListRowPresenter())

        historialAdapter = ArrayObjectAdapter(FCCardPresenter())
        rowsAdapter.add(ListRow(HeaderItem(0, "Historial FC"), historialAdapter))

        alertasAdapter = ArrayObjectAdapter(FCCardPresenter())
        rowsAdapter.add(ListRow(HeaderItem(1, "Alertas recientes"), alertasAdapter))

        this.adapter = rowsAdapter
    }

    private fun observarDatos() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    viewModel.historial.collect { lecturas ->
                        actualizarAdapter(historialAdapter, lecturas)
                    }
                }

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