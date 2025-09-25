package com.example.rectangulomvp4b

import com.example.rectangulomvp4b.Presenter.RectanguloPresenter
import com.example.rectangulomvp4b.View.RectanguloView


fun main() {
    val objeto = RectanguloView()
    val presentador = RectanguloPresenter(objeto)
    objeto.setPresenter(presentador)
    println("Punto de entrada...")
    objeto.inicio()
}