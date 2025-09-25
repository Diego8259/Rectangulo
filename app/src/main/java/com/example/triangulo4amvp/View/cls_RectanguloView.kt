package com.example.triangulo4amvp.View
import com.example.triangulo4amvp.Contract.Rectangulocontract

class cls_RectanguloView: Rectangulocontract.RectanguloVista {
//cambio de prueba para el commit
    private lateinit var presenter : Rectangulocontract.RectanguloPresenter

    fun setPresenter(presentador: Rectangulocontract.RectanguloPresenter){
        presenter=presentador
    }

    fun inicio(){
        println("--- Calculadora de Rectángulos ---")
        println("Captura la base del rectángulo:")
        val base = readln().toFloat()
        println("Captura la altura del rectángulo:")
        val altura = readln().toFloat()

        println("--- Menú de opciones ---")
        println("[1] Calcular el Área")
        println("[2] Calcular el Perímetro")
        println("Elige una opción:")
        val op = readln()


        when(op){
            "1"->presenter.calcularArea(base, altura)
            "2"->presenter.calcularPerimetro(base, altura)
            else -> println("Opción inválida")
        }
    }

    override fun mostrarArea(area: Float) {
        println("El área del rectángulo es: $area m²")
    }
    override fun mostrarPerimetro(perimetro: Float) {
        println("El perímetro del rectángulo es: $perimetro m")
    }

    override fun mostrarError() {
        println("Los datos ingresados no son validos para el rectangulo")
    }
}