package com.example.triangulo4amvp.Model

import com.example.triangulo4amvp.Contract.Rectangulocontract

class Cls_RectanguloModel: Rectangulocontract.RectanguloModel {
    override fun calcularArea(base: Float, altura: Float): Float {
        return base * altura
    }

    override fun calcularPerimetro(base: Float, altura: Float): Float {
        return 2 * (base + altura)
    }

    override fun validarRectangulo(base: Float, altura: Float): Boolean {
        return base > 0 && altura > 0
    }

}