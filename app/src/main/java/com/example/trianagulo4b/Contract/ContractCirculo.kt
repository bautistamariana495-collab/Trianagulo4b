package com.example.trianagulo4b.Contract

interface ContractCirculo {
    interface CirculoView {
        fun ShowArea(area: Float)
        fun ShowPerimetro(perimetro: Float)
        fun ShowTipo(tipo: String)
        fun ShowError(msg: String)
    }

    interface ModelCirculo {
        fun CalcularArea(radio: Float): Float
        fun CalcularPerimetro(radio: Float): Float
        fun CalcularTipo(radio: Float): String
        fun ValidarRadio(radio: Float): Boolean
    }

    interface PresenterCirculo {
        fun CalcularArea(radio: Float)
        fun CalcularPerimetro(radio: Float)
        fun CalcularTipo(radio: Float)
    }
}