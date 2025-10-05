package com.example.trianagulo4b.Presenter

import com.example.trianagulo4b.Contract.ContractCubo
import com.example.trianagulo4b.Model.ModelCubo

class PresenterCubo(private val vista: ContractCubo.CuboView): ContractCubo.PresenterCubo {

    private val model: ContractCubo.ModelCubo= ModelCubo()

    override fun CalcularVolumen(lado: Float) {
        if (model.ValidarLado(lado)) {
            vista.ShowVolumen(model.CalcularVolumen(lado))
        } else {
            vista.ShowError("Lado inválido")
        }

    }

    override fun CalcularAreaSuperficial(lado: Float) {
        if (model.ValidarLado(lado)) {
            vista.ShowAreaSuperficial(model.CalcularAreaSuperficial(lado))
        } else {
            vista.ShowError("Lado inválido")
        }

    }

    override fun CalcularTipo(lado: Float) {
        if (model.ValidarLado(lado)) {
            vista.ShowTipo(model.CalcularTipo(lado))
        } else {
            vista.ShowError("Lado inválido")
        }

    }
}