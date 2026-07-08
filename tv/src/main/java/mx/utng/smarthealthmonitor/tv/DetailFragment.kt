package mx.utng.smarthealthmonitor.tv

import android.graphics.PorterDuff
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import androidx.leanback.app.DetailsSupportFragment
import androidx.leanback.widget.*
import kotlinx.coroutines.launch
import mx.utng.smarthealthmonitor.data.db.SmartHealthDatabase
import mx.utng.smarthealthmonitor.data.model.LecturaFC

class DetailFragment : DetailsSupportFragment(),
    OnActionClickedListener {

    companion object {
        const val ARG_LECTURA_ID = "lectura_id"
        const val ACTION_PLAY = 1L
        const val ACTION_BACK = 2L
        const val ACTION_TREND = 3L

        fun newInstance(lecturaId: Int): DetailFragment {
            return DetailFragment().apply {
                arguments = Bundle().also {
                    it.putInt(ARG_LECTURA_ID, lecturaId)
                }
            }
        }
    }

    private var lecturaActual: LecturaFC? = null

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val id = arguments?.getInt(ARG_LECTURA_ID) ?: return

        viewLifecycleOwner.lifecycleScope.launch {
            val database = SmartHealthDatabase.getDatabase(requireContext())
            val lectura = database.lecturaDao().obtenerPorId(id)

            if (lectura != null) {
                lecturaActual = lectura
                construirDetalle(lectura)
            } else {
                Toast.makeText(context, "Error: No se encontró la lectura $id", Toast.LENGTH_SHORT).show()
                parentFragmentManager.popBackStack()
            }
        }
    }

    private fun construirDetalle(lectura: LecturaFC) {
        val selector = ClassPresenterSelector()

        // Fondo dinámico: tono oscuro neutro en normal, tono oscuro con acento
        // rojo en la barra de acciones cuando la lectura es una alerta, para
        // comunicar severidad de un vistazo sin sacrificar legibilidad.
        val dpPresenter = FullWidthDetailsOverviewRowPresenter(
            DetailsDescriptionPresenter()
        ).apply {
            backgroundColor = ContextCompat.getColor(
                requireContext(),
                if (lectura.esNormal) R.color.sh_dark else R.color.sh_error_dark
            )
            actionsBackgroundColor = ContextCompat.getColor(
                requireContext(),
                if (lectura.esNormal) R.color.sh_primary else R.color.sh_error
            )
        }

        dpPresenter.setOnActionClickedListener(this)
        selector.addClassPresenter(DetailsOverviewRow::class.java, dpPresenter)

        val row = DetailsOverviewRow(lectura)

        // Ícono de corazón coloreado según severidad
        val icon = ContextCompat.getDrawable(requireContext(), R.drawable.ic_heart)
        val color = if (lectura.esNormal) {
            ContextCompat.getColor(requireContext(), R.color.sh_success)
        } else {
            ContextCompat.getColor(requireContext(), R.color.sh_error)
        }
        icon?.mutate()?.setColorFilter(color, PorterDuff.Mode.SRC_IN)
        row.imageDrawable = icon

        // Botones de acción con etiquetas más claras
        val actions = ArrayObjectAdapter()
        actions.add(Action(ACTION_PLAY, "▶  Reproducir alerta"))
        actions.add(Action(ACTION_TREND, "📊  Ver tendencia"))
        actions.add(Action(ACTION_BACK, "←  Volver al historial"))
        row.actionsAdapter = actions

        val adapter = ArrayObjectAdapter(selector)
        adapter.add(row)
        this.adapter = adapter
    }

    override fun onActionClicked(action: Action) {
        when (action.id) {
            ACTION_PLAY -> {
                val lectura = lecturaActual ?: return
                val TEST_AUDIO_URL = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-1.mp3"

                val playback = PlaybackFragment.newInstance(
                    url = TEST_AUDIO_URL,
                    title = "ALERTA FC ${lectura.valorBpm} bpm"
                )
                parentFragmentManager.beginTransaction()
                    .replace(R.id.main_browse_fragment, playback)
                    .addToBackStack(null)
                    .commit()
            }
            ACTION_BACK -> {
                parentFragmentManager.popBackStack()
            }
            ACTION_TREND -> {
                verTendencia()
            }
        }
    }

    private fun verTendencia() {
        viewLifecycleOwner.lifecycleScope.launch {
            val database = SmartHealthDatabase.getDatabase(requireContext())
            val ultimos = database.lecturaDao().obtenerUltimos5()

            if (ultimos.isNotEmpty()) {
                val mensaje = ultimos.joinToString("\n") {
                    "${it.valorBpm} bpm - ${it.hora} ${if (!it.esNormal) "⚠" else "✔"}"
                }
                Toast.makeText(context, "Últimos 5 valores:\n$mensaje", Toast.LENGTH_LONG).show()
            } else {
                Toast.makeText(context, "No hay datos históricos", Toast.LENGTH_SHORT).show()
            }
        }
    }
}