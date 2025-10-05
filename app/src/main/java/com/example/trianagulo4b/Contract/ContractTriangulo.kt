package com.example.trianagulo4b.Contract

interface ContractTriangulo {

    interface Model{
        fun area(l1:Float, l2: Float, l3:Float): Float
        fun perimetro(l1:Float, l2: Float, l3:Float): Float
        fun tipo (l1:Float, l2: Float, l3:Float): String
        fun valida(l1:Float, l2: Float, l3:Float): Boolean
    }

    interface View{
        fun ShowArea(area: Float)
        fun  ShowPerimetro(perimetro:Float)
        fun ShowTipo(tipo:String)
        fun ShowError(msg:String)
    }

    interface Presenter{
        fun area(l1:Float, l2: Float, l3:Float)
        fun perimetro(l1:Float, l2: Float, l3:Float)
        fun tipo (l1:Float, l2: Float, l3:Float)
    }
}