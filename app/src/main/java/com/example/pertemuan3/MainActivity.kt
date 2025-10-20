package com.example.pertemuan3

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.pertemuan3.HasilActivity.Companion.DATA_FULL_NAME
import com.example.pertemuan3.HasilActivity.Companion.DATA_USERNAME
import com.example.pertemuan3.HasilActivity.Companion.DATA_AGE
import com.example.pertemuan3.HasilActivity.Companion.DATA_EMAIL
import com.example.pertemuan3.HasilActivity.Companion.DATA_KELAMIN
import com.example.pertemuan3.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private var jenisKelamin = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)

        binding.apply {
            btnSubmit.setOnClickListener {
                val fullName = isiNama.text.toString()
                val username = isiUser.text.toString()
                val age = isiAge.text.toString()
                val email = isiEmail.text.toString()

                if (rdb1.isChecked) {
                    jenisKelamin = "Laki - laki"
                } else if (rdb2.isChecked) {
                    jenisKelamin = "Perempuan"
                }

                // ngirim value ke hasil
                val intent = Intent(this@MainActivity, HasilActivity::class.java)
                    .putExtra(DATA_FULL_NAME, fullName)
                    .putExtra(DATA_USERNAME, username)
                    .putExtra(DATA_AGE, age)
                    .putExtra(DATA_EMAIL, email)
                    .putExtra(DATA_KELAMIN, jenisKelamin)

                startActivity(intent)
            }
        }
    }
}