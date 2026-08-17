package com.example.restaurantapp.model

class Pedido {

    private val pastel = Plato("Pastel de Choclo",12000)

    private val cazuela = Plato("Cazuela",10000)

    fun subtotalPastel(cantidad:Int):Int{
        return cantidad * pastel.precio
    }

    fun subtotalCazuela(cantidad:Int):Int{
        return cantidad * cazuela.precio
    }
    fun totalSinPropina(cPastel:Int,cCazuela:Int):Int{
        return subtotalPastel(cPastel)+subtotalCazuela(cCazuela)
    }

    fun propina(total:Int):Int{
        return (total*0.10).toInt()
    }
    fun totalConPropina(total:Int):Int{
        return total+propina(total)
    }
}