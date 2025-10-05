package com.example.trianagulo4b.Presenter

import com.example.trianagulo4b.Contract.ContractCirculo
import com.example.trianagulo4b.Model.ModelCirculo

class PresenterCirculo(private  val  vista: ContractCirculo.CirculoView): ContractCirculo.PresenterCirculo{

    private val model: ContractCirculo.ModelCirculo= ModelCirculo()

    override fun CalcularArea(radio: Float) {
        if (model.ValidarRadio(radio)) {
            val area = model.CalcularArea(radio)
            vista.ShowArea(area)
        } else {
            vista.ShowError("Radio inválido")
        }

    }

    override fun CalcularPerimetro(radio: Float) {
        if (model.ValidarRadio(radio)) {
            val perimetro = model.CalcularPerimetro(radio)
            vista.ShowPerimetro(perimetro)
        } else {
            vista.ShowError("Radio inválido")
        }

    }

    override fun CalcularTipo(radio: Float) {
        if (model.ValidarRadio(radio)) {
            val tipo = model.CalcularTipo(radio)
            vista.ShowTipo(tipo)
        } else {
            vista.ShowError("Radio inválido")
        }

    }


}