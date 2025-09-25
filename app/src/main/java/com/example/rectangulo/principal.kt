package com.example.rectangulo

import com.example.rectangulo.Presentador.RectanguloPresenter
import com.example.rectangulo.Vista.RectanguloVista

fun main()
{
    var objeto= RectanguloVista()
    var presentador=RectanguloPresenter(vista=objeto)

    objeto.setPresenter(presentador)
    objeto.inicio()
}
