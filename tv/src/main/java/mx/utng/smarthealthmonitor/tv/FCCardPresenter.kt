package mx.utng.smarthealthmonitor.tv

import android.graphics.PorterDuff
import android.graphics.drawable.ColorDrawable
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.leanback.widget.ImageCardView
import androidx.leanback.widget.Presenter
import mx.utng.smarthealthmonitor.data.model.LecturaFC

/**
 * Tarjeta de lectura de frecuencia cardíaca para las filas del Browse.
 *
 * Mejoras de diseño respecto a la versión original:
 *  - Ícono de corazón (en vez de un rectángulo de color plano) teñido según el estado.
 *  - Fondo del área de imagen oscuro y consistente (sh_dark) para que el ícono resalte.
 *  - Texto de contenido más informativo: "Normal · 14:32" / "⚠ Alerta · 14:32".
 *  - Badge visual en la esquina quan la lectura es una alerta.
 */
class FCCardPresenter : Presenter() {

    override fun onCreateViewHolder(parent: ViewGroup): ViewHolder {
        val cardView = ImageCardView(parent.context).apply {
            isFocusable = true
            isFocusableInTouchMode = true
            // CARD_TYPE_INFO_UNDER_WITH_EXTRA permite ver el texto debajo de la imagen
            cardType = ImageCardView.CARD_TYPE_INFO_UNDER_WITH_EXTRA
            setMainImageDimensions(240, 160)
        }
        return ViewHolder(cardView)
    }

    override fun onBindViewHolder(viewHolder: ViewHolder, item: Any?) {
        val card = viewHolder.view as ImageCardView
        val lectura = item as? LecturaFC ?: return
        val context = card.context

        card.titleText = "${lectura.valorBpm} BPM"
        card.contentText = if (lectura.esNormal) {
            "Normal · ${lectura.hora}"
        } else {
            "⚠ Alerta · ${lectura.hora}"
        }

        // Color semántico: verde éxito para normal, rojo error para alerta
        val estadoColor = ContextCompat.getColor(
            context,
            if (lectura.esNormal) R.color.sh_success else R.color.sh_error
        )
        card.infoAreaBackground = ColorDrawable(estadoColor)

        // Ícono de corazón coloreado en vez de un bloque de color plano
        val icon = ContextCompat.getDrawable(context, R.drawable.ic_heart)?.mutate()
        icon?.setColorFilter(estadoColor, PorterDuff.Mode.SRC_IN)
        card.mainImage = icon
        card.mainImageView?.setBackgroundColor(
            ContextCompat.getColor(context, R.color.sh_dark)
        )

        // Badge de alerta visible solo cuando la lectura está fuera de rango
        card.badgeImage = if (!lectura.esNormal) {
            ContextCompat.getDrawable(context, R.drawable.ic_alert_badge)
        } else {
            null
        }
    }

    override fun onUnbindViewHolder(viewHolder: ViewHolder) {
        val card = viewHolder.view as ImageCardView
        card.mainImage = null
        card.badgeImage = null
    }
}