package com.aleynabozkurt.kitapligim

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.aleynabozkurt.kitapligim.databinding.ActivityKitapDetayBinding

class KitapDetayActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val b = ActivityKitapDetayBinding.inflate(layoutInflater)
        setContentView(b.root)

        val id = intent.getIntExtra(KITAP_ID, -1)
        val kitap = KitapDeposu.kitapBul(id)

        if (kitap == null) {
            finish()
            return
        }

        b.txtAd.text = kitap.ad
        b.txtYazar.text = kitap.yazar
        b.txtTur.text = kitap.tur

        b.btnGuncelle.setOnClickListener {
            val sayfa = b.edtSayfa.text.toString().toIntOrNull()

            if (sayfa != null && sayfa in 0..kitap.sayfaSayisi) {
                KitapDeposu.sayfaGuncelle(id, sayfa)
            } else {
                b.edtSayfa.error = getString(R.string.sayfa_hata)
            }
        }

        b.btnSil.setOnClickListener {
            KitapDeposu.kitapSil(id)
            finish()
        }
    }
}
