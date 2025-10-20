package com.example.pertemuan3

import android.R
import android.graphics.Color
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.pertemuan3.databinding.ActivityHasilBinding

class HasilActivity : AppCompatActivity() {
    private lateinit var binding: ActivityHasilBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHasilBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)

        // nerima value dari main
        val fullName = intent.getStringExtra(DATA_FULL_NAME)
        val username = intent.getStringExtra(DATA_USERNAME)
        val age = intent.getStringExtra(DATA_AGE)
        val email = intent.getStringExtra(DATA_EMAIL)
        val jk = intent.getStringExtra(DATA_KELAMIN)

        binding.apply {
            tampilFullName.text = fullName
            tampilUsername.text = username
            tampilAge.text = age
            tampilEmail.text = email
            tampilJenisKelamin.text = jk
            if (jk == "Laki-laki") {
                println("Laki - laki")
            } else if (jk == "Perempuan") {
                println("Perempuan")
            }
        }
    }

    // bisa buat semacam variabel
    companion object {
        const val DATA_FULL_NAME = "data_full_name"
        const val DATA_USERNAME = "data_username"
        const val DATA_AGE = "data_age"
        const val DATA_EMAIL = "data_email"
        const val DATA_KELAMIN = "data_kelamin"
    }
}