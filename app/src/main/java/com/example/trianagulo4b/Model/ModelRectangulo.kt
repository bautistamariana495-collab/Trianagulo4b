package com.example.trianagulo4b.Model

import com.example.trianagulo4b.Contract.ContractRectangulo

class ModelRectangulo: ContractRectangulo.ModelRectangulo {
    override fun area(A: Float, B: Float): Float {
        return B*A
    }

    override fun perimetro(A: Float, B: Float): Float {
        return 2*(B+A)
    }

    override fun tipo(A: Float, B: Float): String {
        return if (B==A){
            "Cuadrado"
        }else{
            "Rectangulo"
        }
    }

    override fun valida(A: Float, B: Float): Boolean {
        return A > 0 && B > 0 && A != B
    }


}