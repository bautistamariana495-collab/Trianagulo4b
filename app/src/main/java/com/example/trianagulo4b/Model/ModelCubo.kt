package com.example.trianagulo4b.Model

import com.example.trianagulo4b.Contract.ContractCubo

class ModelCubo: ContractCubo.ModelCubo {
    override fun CalcularVolumen(lado: Float): Float {
        return lado * 3
    }

    override fun CalcularAreaSuperficial(lado: Float): Float {
        return 6 * lado * lado
    }

    override fun CalcularTipo(lado: Float): String {
        return when {
            lado == 0f -> "No es un cubo"
            lado % 1 == 0f -> "Lado entero"
            else -> "Lado decimal"
        }
    }

    override fun ValidarLado(lado: Float): Boolean {
        return lado>0
    }
}