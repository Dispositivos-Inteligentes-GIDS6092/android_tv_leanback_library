package mx.utng.smarthealthmonitor.tv

import android.graphics.Color
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.leanback.widget.ImageCardView
import androidx.leanback.widget.Presenter
import mx.utng.smarthealthmonitor.data.model.LecturaFC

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
        
        card.titleText = "${lectura.valorBpm} BPM"
        card.contentText = "Hora: ${lectura.hora}"
        
        // Color de la zona de información según el estado
        val colorRes = if (lectura.esNormal) R.color.sh_primary else R.color.sh_error
        val color = ContextCompat.getColor(card.context, colorRes)
        
        card.infoAreaBackground = android.graphics.drawable.ColorDrawable(color)
        
        // Colocamos un color sólido como "imagen" temporal para que se vea la tarjeta
        card.mainImage = android.graphics.drawable.ColorDrawable(
            if (lectura.esNormal) Color.LTGRAY else Color.RED
        )
    }

    override fun onUnbindViewHolder(viewHolder: ViewHolder) {
        val card = viewHolder.view as ImageCardView
        card.mainImage = null
    }
}
