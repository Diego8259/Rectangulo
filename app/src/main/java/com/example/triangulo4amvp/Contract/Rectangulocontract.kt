package com.example.triangulo4amvp.Contract

interface Rectangulocontract {
    interface RectanguloModel {
        fun calcularArea(base: Float, altura: Float): Float
        fun calcularPerimetro(base: Float, altura: Float): Float
        fun validarRectangulo(base: Float, altura: Float): Boolean
    }

    interface RectanguloPresenter {
        fun calcularArea(base: Float, altura: Float)
        fun calcularPerimetro(base: Float, altura: Float)
    }

    interface RectanguloVista {
        fun mostrarArea(area: Float)
        fun mostrarPerimetro(perimetro: Float)
        fun mostrarError()
    }

}