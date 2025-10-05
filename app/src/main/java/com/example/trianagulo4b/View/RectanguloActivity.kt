package com.example.trianagulo4b

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.trianagulo4b.Contract.ContractRectangulo
import com.example.trianagulo4b.Contract.ContractTriangulo
import com.example.trianagulo4b.Presenter.PresenterRectangulo
import com.example.trianagulo4b.Presenter.PresenterTriangulo
import kotlin.math.sqrt

class RectanguloActivity : AppCompatActivity(), ContractRectangulo.ViewRectangulo {

    private lateinit var txvRes: TextView
    private lateinit var presentador2:ContractRectangulo.PresenterRectangulo

    fun setPresenter(presenter: ContractRectangulo.PresenterRectangulo) {
        this.presentador2 = presenter
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_rectangle)

        val txtB = findViewById<EditText>(R.id.edtB)
        val txtA = findViewById<EditText>(R.id.edtA)
        val btnArea = findViewById<Button>(R.id.btnArea)
        val btnPerimetro = findViewById<Button>(R.id.btnPerimetro)
        val btnTipo = findViewById<Button>(R.id.btnTipo)
        txvRes = findViewById(R.id.txvRes)

        presentador2 = PresenterRectangulo(this)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        btnPerimetro.setOnClickListener {
            val B = txtB.text.toString().toFloatOrNull()
            val A = txtA.text.toString().toFloatOrNull()

            if (B != null && A != null) {
                presentador2.perimetro(B, A)
            } else {
                ShowError("Ingresa valores válidos")
            }
        }

        btnArea.setOnClickListener {
            val B = txtB.text.toString().toFloatOrNull()
            val A = txtA.text.toString().toFloatOrNull()

            if (B != null && A != null) {
                presentador2.area(B, A)
            } else {
                ShowError("Ingresa valores válidos")
            }
        }

        btnTipo.setOnClickListener {
            val B = txtB.text.toString().toFloatOrNull()
            val A = txtA.text.toString().toFloatOrNull()

            if (B != null && A != null) {
                presentador2.tipo(B, A)
            } else {
                ShowError("Ingresa valores válidos")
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