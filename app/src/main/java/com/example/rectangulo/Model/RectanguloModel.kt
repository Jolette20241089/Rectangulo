package com.example.rectangulo.Model

import com.example.rectangulo.Contract.RectanguloContract

class RectanguloModel : RectanguloContract.RectanguloModel {
    override fun CalcularArea(largo: Float, ancho: Float): Float {
        return largo * ancho
    }

    override fun CalcularPerimetro(largo: Float, ancho: Float): Float {
        return 2 * (largo + ancho)
    }

    override fun ValidarRectangulo(largo: Float, ancho: Float): Boolean {
        return (largo != ancho && largo > 0 && ancho > 0)
    }
}