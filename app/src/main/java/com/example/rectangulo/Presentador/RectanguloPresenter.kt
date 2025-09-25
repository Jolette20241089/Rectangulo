package com.example.rectangulo.Presentador

import com.example.rectangulo.Contract.RectanguloContract
import com.example.rectangulo.Model.RectanguloModel

class RectanguloPresenter(private val vista: RectanguloContract.RectanguloVista) :
    RectanguloContract.RectanguloPresenter {

    private val modelo: RectanguloContract.RectanguloModel = RectanguloModel()

    override fun CalcularArea(largo: Float, ancho: Float) {
        if (modelo.ValidarRectangulo(largo, ancho)) {
            val area = modelo.CalcularArea(largo, ancho)
            vista.showArea(area)
        } else {
            vista.showError()
        }
    }

    override fun CalcularPerimetro(largo: Float, ancho: Float) {
        if (modelo.ValidarRectangulo(largo, ancho)) {
            val perimetro = modelo.CalcularPerimetro(largo, ancho)
            vista.showPerimetro(perimetro)
        } else {
            vista.showError()
        }
    }

    override fun ValidarRectangulo(largo: Float, ancho: Float) {
        if (modelo.ValidarRectangulo(largo, ancho)) {

        } else {
            vista.showError()
        }
    }
}

