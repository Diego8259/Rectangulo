package com.example.triangulo4amvp.Presenter

import com.example.triangulo4amvp.Contract.Rectangulocontract
import com.example.triangulo4amvp.Model.Cls_RectanguloModel

class cls_RectanguloPresenter(private  val vista: Rectangulocontract.RectanguloVista): Rectangulocontract.RectanguloPresenter {

    private val modelo: Rectangulocontract.RectanguloModel= Cls_RectanguloModel()

    override fun calcularArea(base: Float, altura: Float) {
        if (modelo.validarRectangulo(base, altura)) {
            val area = modelo.calcularArea(base, altura)
            vista.mostrarArea(area)
        } else {
            vista.mostrarError()
        }
    }

    override fun calcularPerimetro(base: Float, altura: Float) {
        if (modelo.validarRectangulo(base, altura)) {
            val perimetro = modelo.calcularPerimetro(base, altura)
            vista.mostrarPerimetro(perimetro)
        } else {
            vista.mostrarError()
        }
    }
}