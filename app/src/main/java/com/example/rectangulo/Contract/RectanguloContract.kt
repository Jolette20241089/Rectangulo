package com.example.rectangulo.Contract

interface RectanguloContract {

    interface RectanguloVista {
        fun showArea(area: Float)
        fun showPerimetro(perimetro: Float)
        fun showError()
    }

    interface RectanguloModel {
        fun CalcularArea(largo: Float, ancho: Float): Float
        fun CalcularPerimetro(largo: Float, ancho: Float): Float
        fun ValidarRectangulo(largo: Float, ancho: Float): Boolean
    }

    interface RectanguloPresenter {
        fun CalcularArea(largo: Float, ancho: Float)
        fun CalcularPerimetro(largo: Float, ancho: Float)
        fun ValidarRectangulo(largo: Float, ancho: Float)
    }
}

