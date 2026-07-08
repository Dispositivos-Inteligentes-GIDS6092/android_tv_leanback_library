package mx.utng.smarthealthmonitor.tv

import android.graphics.Color
import androidx.core.content.ContextCompat
import androidx.leanback.widget.AbstractDetailsDescriptionPresenter
import mx.utng.smarthealthmonitor.data.model.LecturaFC

/**
 * Presenta la descripción central de la fila de detalle (título, subtítulo y cuerpo).
 * Antes no existía esta clase pese a estar referenciada en DetailFragment.
 *
 * Diseño:
 *  - title  -> BPM grande y en blanco (alto contraste sobre el fondo oscuro)
 *  - subtitle -> estado (Normal / Fuera de rango) coloreado según severidad
 *  - body   -> hora de la lectura + mensaje contextual de salud
 */
class DetailsDescriptionPresenter : AbstractDetailsDescriptionPresenter() {

    override fun onBindDescription(viewHolder: ViewHolder, item: Any) {
        val lectura = item as? LecturaFC ?: return
        val context = viewHolder.view.context

        // Título: valor BPM en grande
        viewHolder.title.text = "${lectura.valorBpm} BPM"
        viewHolder.title.setTextColor(Color.WHITE)

        // Subtítulo: estado con color semántico
        val estadoTexto = if (lectura.esNormal) "✔  Ritmo normal" else "⚠  Ritmo fuera de rango"
        val estadoColor = ContextCompat.getColor(
            context,
            if (lectura.esNormal) R.color.sh_success else R.color.sh_error
        )
        viewHolder.subtitle.text = estadoTexto
        viewHolder.subtitle.setTextColor(estadoColor)

        // Cuerpo: hora + mensaje contextual
        viewHolder.body.text = buildString {
            append("Hora de lectura: ${lectura.hora}\n\n")
            append(
                if (lectura.esNormal) {
                    "Este valor se encuentra dentro del rango saludable (60-100 bpm)."
                } else {
                    "Este valor está fuera del rango saludable. Revisa el historial reciente y consulta a un profesional si la condición persiste."
                }
            )
        }
    }
}