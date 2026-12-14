package com.aleynabozkurt.kitapligim

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.aleynabozkurt.kitapligim.databinding.ActivityKitapEkleBinding

class KitapEkleActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val b = ActivityKitapEkleBinding.inflate(layoutInflater)
        setContentView(b.root)

        b.btnKaydet.setOnClickListener {
            val ad = b.edtAd.text.toString()
            val yazar = b.edtYazar.text.toString()
            val sayfa = b.edtSayfa.text.toString().toIntOrNull()

            val tur = when (b.turGrubu.checkedRadioButtonId) {
                R.id.rbTarih -> "Tarih"
                R.id.rbKisisel -> "Kişisel Gelişim"
                else -> "Roman"
            }

            if (ad.isBlank())
                b.edtAd.error = getString(R.string.bos_hata)

            if (yazar.isBlank())
                b.edtYazar.error = getString(R.string.bos_hata)

            if (sayfa == null || sayfa !in 1..5000)
                b.edtSayfa.error = getString(R.string.sayfa_hata)
            else if (ad.isNotBlank() && yazar.isNotBlank()) {
                KitapDeposu.kitapEkle(ad, yazar, tur, sayfa)
                finish()
            }
        }
    }
}
