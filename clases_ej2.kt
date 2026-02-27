class Descuento {
    var monto : Double = 0.0

    fun calcularDescuento() : Double {
        var porcentaje : Double = 0.0
        if(monto >= 3000.00){
            porcentaje = 0.20
        } else if (monto >= 1000.0 && monto <= 2999.0) {
            porcentaje = 0.10
        } else {
            porcentaje = 0.0
        }

        return monto * porcentaje
    }

    fun totalAPagar() : Double {
        return monto - calcularDescuento()
    }
}

class Evaluador {
    var calificacion : Int = 0

    fun resultado() : String {

        if (calificacion == 10){
            return "Excelente"
        } else if (calificacion == 9 || calificacion == 8){
            return "Bueno"
        } else if (calificacion == 7 || calificacion == 6){
            return "Suficiente"
        } else {
            return "Reprobado"
        }
    }
}

class Propina {
    var consumo : Double = 0.0

    fun calcularPropina() : Double{
        var propina : Double = 0.0
        if(consumo >= 1000.0){
            propina = 0.15
        } else if (consumo >= 500.0) {
            propina = 0.10
        } else {
            propina = 0.05
        }

        return consumo * propina
    }

    fun totalConPropina() : Double {
        return consumo + calcularPropina()
    }
}

class ValidadorEdad {
    var edad : Int = 0

    fun categoria() : String {

        if(edad >= 65) {
            return "Adulto mayor"
        } else if (edad >= 18) {
            return "Adulto"
        } else {
            return "Menor de edad"
        }
    }
}

class Comparador {
    var numero1 : Int = 0
    var numero2 : Int = 0

    fun comparar() : String {
        if (numero1 == numero2){
            return "Son iguales"
        } else if (numero1 > numero2){
            return "Numero 1 es mayor"
        } else {
            return "Numero 2 es mayor"
        }
    }
}

fun main() {
    val compra = Descuento()
    compra.monto = 3200.0
    println(compra.calcularDescuento())
    println(compra.totalAPagar())

    val eval = Evaluador()
    eval.calificacion = 11
    println(eval.resultado())

    val cuenta = Propina()
    cuenta.consumo = 800.0
    println(cuenta.calcularPropina())
    println(cuenta.totalConPropina())

    val persona = ValidadorEdad()
    persona.edad = 70
    println(persona.categoria())

    val comp = Comparador()
    comp.numero1 = 10
    comp.numero2 = 10
    println(comp.comparar())

}