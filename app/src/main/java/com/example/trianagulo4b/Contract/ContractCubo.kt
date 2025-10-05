package com.example.trianagulo4b.Contract

interface ContractCubo {

    interface CuboView {
        fun ShowVolumen(volumen: Float)
        fun ShowAreaSuperficial(area: Float)
        fun ShowTipo(tipo: String)
        fun ShowError(msg: String)
    }

    interface ModelCubo {
        fun CalcularVolumen(lado: Float): Float
        fun CalcularAreaSuperficial(lado: Float): Float
        fun CalcularTipo(lado: Float): String
        fun ValidarLado(lado: Float): Boolean
    }

    interface PresenterCubo {
        fun CalcularVolumen(lado: Float)
        fun CalcularAreaSuperficial(lado: Float)
        fun CalcularTipo(lado: Float)
    }
}