package com.example.trianagulo4b.Contract

interface ContractRectangulo {

    interface ModelRectangulo{
        fun area(A:Float, B: Float): Float
        fun perimetro(A:Float, B: Float): Float
        fun tipo (A:Float, B: Float): String
        fun valida(A:Float, B: Float): Boolean
    }

    interface ViewRectangulo{
        fun ShowArea(area: Float)
        fun  ShowPerimetro(perimetro:Float)
        fun ShowTipo(tipo:String)
        fun ShowError(msg:String)
    }

    interface PresenterRectangulo{
        fun area(A:Float, B: Float)
        fun perimetro(A:Float, B: Float)
        fun tipo (A:Float, B: Float)
    }
}