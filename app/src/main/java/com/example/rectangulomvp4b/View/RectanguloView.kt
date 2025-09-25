package com.example.rectangulomvp4b.View

import com.example.rectangulomvp4b.Contract.RectanguloContract

class RectanguloView : RectanguloContract.RectanguloView {

    private lateinit var presenter: RectanguloContract.RectanguloPresenter

    fun setPresenter(presentador: RectanguloContract.RectanguloPresenter) {
        presenter = presentador
    }

    fun inicio() {
        println("--- Calculadora de Rectángulos ---")
        println("Captura la base...")
        val base = readln().toFloat()
        println("Captura la altura...")
        val altura = readln().toFloat()

        println("... Menu de opciones ...")
        println("[1] Calcular Area...")
        println("[2] Calcular PerImetro...")
        println("[3] Determinar si es Cuadrado o Rectangulo...")
        println("[4] Salir")
        val op: String = readln()

        when (op) {
            "1" -> presenter.CalcularArea(base, altura)
            "2" -> presenter.CalcularPerimetro(base, altura)
            "3" -> presenter.CalcularTipoRectangulo(base, altura)
            "4" -> return
        }
    }

    override fun ShowArea(area: Float) {
        println("El Área del Rectángulo es: ${area} m2")
    }

    override fun ShowPerimetro(perimetro: Float) {
        println("El Perímetro del Rectángulo es: ${perimetro}")
    }

    override fun ShowTipoRectangulo(tipo: String) {
        println("El tipo es: ${tipo}")
    }

    override fun ShowError() {
        println("Los valores capturados no son válidos para un rectángulo...")
    }
}