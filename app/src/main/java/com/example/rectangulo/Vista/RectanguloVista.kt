package com.example.rectangulo.Vista

import com.example.rectangulo.Contract.RectanguloContract

class RectanguloVista: RectanguloContract.RectanguloVista {
        private lateinit var presenter: RectanguloContract.RectanguloPresenter

        fun setPresenter(presentador: RectanguloContract.RectanguloPresenter)
        {
            presenter=presentador
        }
        fun inicio(){
            println("...Calculadora de rectangulo...")
            println("ingresa la altura: ")
            val largo=readln().toFloat()
            println("ingresa el ancho")
            val ancho=readln().toFloat()

            println("...Menu de opciones...")
            println("[1]Calcular Area")
            println("[2]Calcular perimetro")
            println("[3]Salir")

            val op:String=readln()

            when(op){
                "1"->presenter.CalcularArea(largo=largo,ancho=ancho)
                "2"->presenter.CalcularPerimetro(largo=largo,ancho=ancho)
                "3"-> return
            }
        }

        override fun showArea(area: Float) {
            println("El area del rectangulo es: ${area}m2 ")
        }

        override fun showPerimetro(perimetro: Float) {
            println("El perimetro del rectangulo es: ${perimetro}m ")
        }

        override fun showError() {
            println("Los lados ingresados no forman un rectangulo")
        }
    }

