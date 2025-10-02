package com.example.practica2

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController
import com.example.practica2.databinding.ActivityMain3Binding

class MainActivity3 : AppCompatActivity() {

    private lateinit var binding: ActivityMain3Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMain3Binding.inflate(layoutInflater)
        setContentView(binding.root)

        val navController = findNavController(R.id.nav_host_fragment_main3) // 👈 CORREGIDO

        val appBarConfiguration = AppBarConfiguration(
            setOf(
                R.id.navigation_smile3,
                R.id.navigation_info3,
                R.id.navigation_video3
            )
        )
        setupActionBarWithNavController(navController, appBarConfiguration)
        binding.navView.setupWithNavController(navController)

        // Botón de regreso
        binding.btnRegresar.setOnClickListener {
            finish() // Cierra MainActivity3
            overridePendingTransition(
                R.anim.slide_in_left,   // Entrada de MainActivity2
                R.anim.slide_out_right  // Salida de MainActivity3
            )
        }
    }
}
