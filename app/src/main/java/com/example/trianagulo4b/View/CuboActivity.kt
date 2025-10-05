package com.example.trianagulo4b.View

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.trianagulo4b.R
import com.example.trianagulo4b.Contract.ContractCubo
import com.example.trianagulo4b.Presenter.PresenterCubo

class CuboActivity : AppCompatActivity(), ContractCubo.CuboView {

    private lateinit var txvRes: TextView
    private lateinit var presentador: ContractCubo.PresenterCubo

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cubo)

        val edtLado = findViewById<EditText>(R.id.edtLado)
        val btnVolumen = findViewById<Button>(R.id.btnVolumen)
        val btnArea = findViewById<Button>(R.id.btnArea)
        val btnTipo = findViewById<Button>(R.id.btnTipo)
        txvRes = findViewById(R.id.txvRes)

        presentador = PresenterCubo(this)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainCubo)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        btnVolumen.setOnClickListener {
            val lado = edtLado.text.toString().toFloatOrNull()
            if (lado != null) presentador.CalcularVolumen(lado)
            else ShowError("Ingresa un valor válido")
        }

        btnArea.setOnClickListener {
            val lado = edtLado.text.toString().toFloatOrNull()
            if (lado != null) presentador.CalcularAreaSuperficial(lado)
            else ShowError("Ingresa un valor válido")
        }

        btnTipo.setOnClickListener {
            val lado = edtLado.text.toString().toFloatOrNull()
            if (lado != null) presentador.CalcularTipo(lado)
            else ShowError("Ingresa un valor válido")
        }
    }

    override fun ShowVolumen(volumen: Float) {
        txvRes.text = "Volumen: $volumen"
    }

    override fun ShowAreaSuperficial(area: Float) {
        txvRes.text = "Área superficial: $area"
    }

    override fun ShowTipo(tipo: String) {
        txvRes.text = "Tipo: $tipo"
    }

    override fun ShowError(msg: String) {
        txvRes.text = "Error: $msg"
    }
}