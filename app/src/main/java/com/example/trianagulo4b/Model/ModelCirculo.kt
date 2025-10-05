package com.example.trianagulo4b.Model

import com.example.trianagulo4b.Contract.ContractCirculo

class ModelCirculo: ContractCirculo.ModelCirculo {

    override fun CalcularArea(radio: Float): Float {
        return Math.PI.toFloat() * radio * radio
    }

    override fun CalcularPerimetro(radio: Float): Float {
        return 2 * Math.PI.toFloat() * radio
    }

    override fun CalcularTipo(radio: Float): String {
        return when {
            radio == 0f -> "No es un círculo"
            radio % 1 == 0f -> "Radio entero"
            else -> "Radio decimal"
        }

    }

    override fun ValidarRadio(radio: Float): Boolean {
        return radio > 0

    }
}