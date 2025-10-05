package com.example.trianagulo4b.Presenter

import com.example.trianagulo4b.Contract.ContractTriangulo
import com.example.trianagulo4b.Model.ModelTriangulo

class PresenterTriangulo(private val vista: ContractTriangulo.View): ContractTriangulo.Presenter {

    private val model: ContractTriangulo.Model= ModelTriangulo()

    override fun area(l1: Float, l2: Float, l3: Float) {
        if(model.valida(l1,l2,l3)==true){
            val a=model.area(l1,l2,l3)
            }
        else
            vista.ShowError(msg = "Datos no validos")
    }

    override fun perimetro(l1: Float, l2: Float, l3: Float) {
        if(model.valida(l1,l2,l3)==true){
            val p=model.perimetro(l1,l2,l3)
        }
        else
            vista.ShowError(msg = "Datos no validos")
    }

    override fun tipo(l1: Float, l2: Float, l3: Float) {
        if(model.valida(l1,l2,l3)==true){
            val t=model.tipo(l1,l2,l3)
        }
        else
            vista.ShowError(msg = "Datos no validos")
    }
}