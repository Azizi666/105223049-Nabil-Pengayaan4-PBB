package com.nabilganteng.intentlab1

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_NAMA = "com.nabilganteng.intentlab1.EXTRA_NAMA"
        const val EXTRA_NIM = "com.nabilganteng.intentlab1.EXTRA_NIM"
        const val EXTRA_AKTIF = "com.nabilganteng.intentlab1.EXTRA_AKTIF"
    }

    private val formLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        val tvHasil = findViewById<TextView>(R.id.tvHasil)
        if (result.resultCode == Activity.RESULT_OK) {
            val nama = result.data?.getStringExtra("HASIL_NAMA")
            tvHasil.text = "Nama dari form: $nama"
        } else {
            tvHasil.text = "Pengguna membatalkan form"
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnGo = findViewById<Button>(R.id.btnGo)
        val btnOpenUrl = findViewById<Button>(R.id.btnOpenUrl)
        val btnDialPhone = findViewById<Button>(R.id.btnDialPhone)
        val btnShare = findViewById<Button>(R.id.btnShare)
        val btnIsiForm = findViewById<Button>(R.id.btnIsiForm)

        btnGo.setOnClickListener {
            val intent = Intent(this, SecondActivity::class.java).apply {
                putExtra(EXTRA_NAMA, "Nabil Hafizuddin A")
                putExtra(EXTRA_NIM, 105223049)
                putExtra(EXTRA_AKTIF, true)
            }
            startActivity(intent)
        }

        btnOpenUrl.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.pertamina-university.ac.id"))
            startActivity(intent)
        }

        btnDialPhone.setOnClickListener {
            val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:+62211234567"))
            startActivity(intent)
        }

        btnShare.setOnClickListener {
            val intent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_SUBJECT, "Info Perkuliahan")
                putExtra(Intent.EXTRA_TEXT, "Halo! Ini pesan dari IntentLab App.")
            }
            startActivity(Intent.createChooser(intent, "Bagikan melalui..."))
        }

        btnIsiForm.setOnClickListener {
            val intent = Intent(this, FormActivity::class.java)
            formLauncher.launch(intent)
        }
    }
}