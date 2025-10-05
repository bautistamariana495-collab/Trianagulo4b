package com.example.trianagulo4b.Model

import com.example.trianagulo4b.Contract.ContractTriangulo
import kotlin.math.sqrt

class ModelTriangulo: ContractTriangulo.Model {
    override fun area(l1: Float, l2: Float, l3: Float): Float {
        val s=l1+l2+l3
        return sqrt(s*(s-l1)*(s-l2)*(s-l3))
    }

    override fun perimetro(l1: Float, l2: Float, l3: Float): Float {
        return l1+l2+l3
    }

    override fun tipo(l1: Float, l2: Float, l3: Float): String {
        if (l1==l2 && l2==l3)
            return "Equilatero"
        else if (l1!=l2 && l2!=l3 && l3!=l1)
            return "Escaleno"
        else
            return "Isoceles"
    }

    override fun valida(l1: Float, l2: Float, l3: Float): Boolean {
        if (l1+l2>l3 && l1+l3>l2 && l2+l3>l1)
            return true
        else
            return false
    }
}