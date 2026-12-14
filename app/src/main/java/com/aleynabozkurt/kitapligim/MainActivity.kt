package com.aleynabozkurt.kitapligim

import android.os.Bundle
import android.content.Intent
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.aleynabozkurt.kitapligim.databinding.ActivityMainBinding

const val KITAP_ID = "kitap_id"

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val b = ActivityMainBinding.inflate(layoutInflater)
        setContentView(b.root)

        b.txtKimlik.text = getString(R.string.kimlik)
        Log.d("ODEV", b.txtKimlik.text.toString())

        b.recyclerView.layoutManager = LinearLayoutManager(this)

        b.recyclerView.adapter = KitapAdapter(KitapDeposu.kitaplar) {
            val intent = Intent(this, KitapDetayActivity::class.java)
            intent.putExtra(KITAP_ID, it.id)
            startActivity(intent)
        }

        b.btnEkle.setOnClickListener {
            startActivity(Intent(this, KitapEkleActivity::class.java))
        }
    }
}
