package com.example.trianagulo4b.View

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.trianagulo4b.MainActivity
import com.example.trianagulo4b.R
import com.example.trianagulo4b.RectanguloActivity

class MenuFiguras : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_menu_figuras)

        val spinner = findViewById<Spinner>(R.id.spnOpcion)
        val boton = findViewById<Button>(R.id.btnIr)

        val opciones = arrayOf("Triangulo", "Rectangulo", "Circulo", "Cubo")
        val adaptador = ArrayAdapter(this, androidx.appcompat.R.layout.support_simple_spinner_dropdown_item, opciones)
        spinner.adapter = adaptador

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        boton.setOnClickListener {
            when (spinner.selectedItem.toString()) {
                "Triangulo" -> {
                    val intent = Intent(this, MainActivity::class.java)
                    startActivity(intent)
                }
                "Rectangulo" -> {
                    val intent = Intent(this, RectanguloActivity::class.java)
                    startActivity(intent)
                }
                "Circulo" -> {
                    val intent = Intent(this, CirculoActivity::class.java)
                    startActivity(intent)
                }
                "Cubo" -> {
                    val intent = Intent(this, CuboActivity::class.java)
                    startActivity(intent)
                }
                else -> {
                    // Puedes mostrar un mensaje si no se selecciona nada válido
                }
            }
        }
    }
}