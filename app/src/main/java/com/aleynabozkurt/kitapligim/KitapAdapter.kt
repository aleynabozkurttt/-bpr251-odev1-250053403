package com.aleynabozkurt.kitapligim

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import androidx.core.content.ContextCompat
import com.aleynabozkurt.kitapligim.databinding.ItemKitapBinding

class KitapAdapter(
    val kitaplar: MutableList<Kitap>,
    val tiklama: (Kitap) -> Unit
) : RecyclerView.Adapter<KitapAdapter.Holder>() {

    class Holder(val binding: ItemKitapBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        val binding = ItemKitapBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return Holder(binding)
    }

    override fun getItemCount() = kitaplar.size

    override fun onBindViewHolder(holder: Holder, position: Int) {
        val kitap = kitaplar[position]
        val b = holder.binding
        val context = b.root.context

        b.txtAd.text = kitap.ad
        b.txtYazar.text = kitap.yazar
        b.txtTur.text = kitap.tur

        if (kitap.okunduMu()) {
            val yildiz = context.getString(R.string.yildiz)
                .repeat(kitap.puan ?: 0)

            b.txtDurum.text = context.getString(R.string.okundu, yildiz)
            b.root.setBackgroundColor(
                ContextCompat.getColor(context, R.color.durum_bitti)
            )
        } else {
            b.root.setBackgroundColor(
                ContextCompat.getColor(context, R.color.durum_yarim)
            )

            if (kitap.okunanSayfa == 0) {
                b.txtDurum.text = context.getString(R.string.baslanmadi)
            } else {
                val yuzde = kitap.okunanSayfa * 100 / kitap.sayfaSayisi
                b.txtDurum.text = context.getString(
                    R.string.ilerleme,
                    kitap.okunanSayfa,
                    kitap.sayfaSayisi,
                    yuzde
                )
            }
        }

        b.root.setOnClickListener {
            tiklama(kitap)
        }
    }
}
