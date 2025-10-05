package com.example.trianagulo4b.View

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.trianagulo4b.R
import com.example.trianagulo4b.Contract.ContractCirculo
import com.example.trianagulo4b.Presenter.PresenterCirculo

class CirculoActivity : AppCompatActivity(), ContractCirculo.CirculoView {

    private lateinit var txvRes: TextView
    private lateinit var presentador: ContractCirculo.PresenterCirculo

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_circulo)

        val edtRadio = findViewById<EditText>(R.id.edtRadio)
        val btnArea = findViewById<Button>(R.id.btnArea)
        val btnPerimetro = findViewById<Button>(R.id.btnPerimetro)
        val btnTipo = findViewById<Button>(R.id.btnTipo)
        txvRes = findViewById(R.id.txvRes)

        presentador = PresenterCirculo(this)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        btnArea.setOnClickListener {
            val r = edtRadio.text.toString().toFloatOrNull()
            if (r != null) {
                presentador.CalcularArea(r)
            } else {
                ShowError("Ingresa un valor válido")
            }
        }

        btnPerimetro.setOnClickListener {
            val r = edtRadio.text.toString().toFloatOrNull()
            if (r != null) {
                presentador.CalcularPerimetro(r)
            } else {
                ShowError("Ingresa un valor válido")
            }
        }

        btnTipo.setOnClickListener {
            val r = edtRadio.text.toString().toFloatOrNull()
            if (r != null) {
                presentador.CalcularTipo(r)
            } else {
                ShowError("Ingresa un valor válido")
            }
        }
    }

    override fun ShowArea(area: Float) {
        txvRes.text = "El área es: $area"
    }

    override fun ShowPerimetro(perimetro: Float) {
        txvRes.text = "El perímetro es: $perimetro"
    }

    override fun ShowTipo(tipo: String) {
        txvRes.text = "Tipo: $tipo"
    }

    override fun ShowError(msg: String) {
        txvRes.text = "Error: $msg"
    }
}