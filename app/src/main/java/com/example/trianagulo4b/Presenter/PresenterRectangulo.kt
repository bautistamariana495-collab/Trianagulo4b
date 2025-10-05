package com.example.trianagulo4b.Presenter

import com.example.trianagulo4b.Contract.ContractRectangulo
import com.example.trianagulo4b.Model.ModelRectangulo

class PresenterRectangulo(private val vista: ContractRectangulo.ViewRectangulo) :
    ContractRectangulo.PresenterRectangulo {

    private val model: ContractRectangulo.ModelRectangulo = ModelRectangulo()

    override fun area(A: Float, B: Float) {
        if (model.valida(A, B)) {
            val resultado = model.area(A, B)
            vista.ShowArea(resultado)
        } else {
            vista.ShowError("Datos no válidos")
        }
    }

    override fun perimetro(A: Float, B: Float) {
        if (model.valida(A, B)) {
            val resultado = model.perimetro(A, B)
            vista.ShowPerimetro(resultado)
        } else {
            vista.ShowError("Datos no válidos")
        }
    }

    override fun tipo(A: Float, B: Float) {
        if (model.valida(A, B)) {
            val resultado = model.tipo(A, B)
            vista.ShowTipo(resultado)
        } else {
            vista.ShowError("Datos no válidos")
        }
    }
}