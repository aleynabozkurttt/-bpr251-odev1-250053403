package com.aleynabozkurt.kitapligim

object KitapDeposu {

    val kitaplar = mutableListOf(
        Kitap(1, "Mücella", "Nazan Bekiroğlu", "Roman", 350, 350, 5),
        Kitap(2, "Malma İstasyonu", "Alex Schulman", "Roman", 250, 250, 4),
        Kitap(3, "Mete Han", "Okay Tiryakioğlu", "Tarih", 300, 120),
        Kitap(4, "Kanuni", "Okay Tiryakioğlu", "Tarih", 400, 150),
        Kitap(5, "Göktürkler", "Ahmet Taşağıl", "Tarih", 300),
        Kitap(6, "Kimsenin Kuşları", "Şermin Yaşar", "Roman", 200),
        Kitap(7, "Atomik Alışkanlıklar", "James Clear", "Kişisel Gelişim", 320),
        Kitap(8, "İnsan Olmak", "Engin Geçtan", "Kişisel Gelişim", 180)
    )

    private var yeniId = 9

    fun kitapBul(id: Int): Kitap? {
        return kitaplar.find { it.id == id }
    }

    fun kitapEkle(ad: String, yazar: String, tur: String, sayfa: Int): Kitap {
        val kitap = Kitap(yeniId, ad, yazar, tur, sayfa)
        kitaplar.add(kitap)
        yeniId++
        return kitap
    }

    fun sayfaGuncelle(id: Int, sayfa: Int) {
        val kitap = kitapBul(id)

        if (kitap != null && sayfa in 0..kitap.sayfaSayisi) {
            kitap.okunanSayfa = sayfa

            if (!kitap.okunduMu()) {
                kitap.puan = null
            }
        }
    }

    fun puanVer(id: Int, puan: Int) {
        val kitap = kitapBul(id)

        if (kitap != null && kitap.okunduMu() && puan in 1..5) {
            kitap.puan = puan
        }
    }

    fun kitapSil(id: Int) {
        kitaplar.removeAll { it.id == id }
    }
}
