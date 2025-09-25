package com.example.triangulo4amvp

import com.example.triangulo4amvp.Presenter.cls_RectanguloPresenter
import com.example.triangulo4amvp.View.cls_RectanguloView


fun main(){
    println("--- Calculadora Rectangulos ---")
    val vista = cls_RectanguloView()
    val presenter = cls_RectanguloPresenter(vista)
    vista.setPresenter(presenter)
    vista.inicio()

}