fun main() {
    //comentario de una linea
    /*
    comentario de varias lineas
     */
    //println("Hello World")
    //saludar()
    //interpolar()
    //condicionar()
    //val resultado = sumar(valor1 = 5.9, valor2 = 6.8)
    //println(resultado)
    /* val result = condiciones(color = "verde")
    println(result)
     */
    //println(saludarAlumnos
    /*val permiso = validarDatos(edad = 20, permiso = true)
    println(permiso)*/

    val mayor = ejercicio1(a=7, b=7, c=2)
    println(mayor)

    val compras = ejercicio2(monto_original = 300.0, cliente = false)
    println(compras)

    val notas = ejercicio3(materia= "Historia", nota= 65.3)
    println(notas)
}

fun ejercicio1(a : Int, b : Int, c : Int) : String {
    if (a == b && b == c) {
        return "Los tres numeros son iguales: $a"
    }else if(a == b && a > c) {
        return "Empate entre $a y $b"
    }else if(a == c && a > b) {
        return "Empate entre $a y $c"
    }else if(b == c && c > a){
        return "Empate entre $b y $c"
    }else if (a > b && a > c){
        return "El mayor es: $a"
    }else if( b > a && b > c ) {
        return "El mayor es: $b"
    }else {
        return "El mayor es: $c"
    }
}

fun ejercicio2(cliente : Boolean, monto_original: Double) : String {
    var porcentaje = 0
    if (cliente) {
        if(monto_original >= 500.0 ) {
            porcentaje = 25
        } else if (monto_original >= 200.0) {
            porcentaje = 15
        } else if (monto_original >= 50.0 ){
            porcentaje = 10
        } else {
            porcentaje = 5
        }
    } else {
        if (monto_original >= 500.0) {
            porcentaje = 15
        } else if (monto_original >= 200.0) {
            porcentaje = 10
        } else {
            porcentaje = 0
        }
    }

    val descuento = monto_original * porcentaje / 100
    var total = monto_original - descuento
    return "Monto original: $$monto_original | Descuento: $porcentaje% | Total a pagar: $$total"
}

fun ejercicio3(nota: Double, materia: String) : String {

    if (nota > 100.0) { // Nota invalida
        return "Error: nota invalida ($nota). Debe estar entre 0 y 100"
    } else if (nota == 100.0 || nota > 89.9) { // 100 - 90
        return "Curso: $materia | Nota: $nota --> A (Excelente)"
    } else if (nota == 89.9 || nota > 79.9) { // 89.9 - 80
        return "Curso: $materia | Nota: $nota --> B (Notable)"
    } else if (nota == 79.9 || nota > 69.9) { // 79.9 - 70
        return "Curso: $materia | Nota: $nota --> C (Aprobado)"

    } else if (nota == 69.9 || nota > 59.9) {
        return "Curso: $materia | Nota: $nota --> D (Aprobado minimo)"
    } else {
        return "Curso: $materia | Nota: $nota --> F (Reprobado)"
    }

}

fun condiciones(color : String) : Int {
    var numero = 0
    if (color == "black") {
        numero = 1
    }else if(color == "red") {
        numero = 2
    } else {
        numero = 3
    }
    return numero
}
fun validarDatos(edad: Int, permiso: Boolean): Boolean {
    if (edad >=18 && permiso) {
        return true
    }else {
        return false
    }
}

fun sumar(valor1 : Double, valor2 : Double) : Double {
    val suma = valor1 + valor2
    return suma
}
fun saludarAlumnos() : String {
    val saludo = "Hola a toos!!"
    return saludo
}
fun condicional(){
    val edad = 35
    if (edad >= 18){
        println("Eres mayor de edad $edad")
    }else {
        println("Eres menor de edad $edad")
    }
}
fun interpolar(){
    val nombre = "mich"
    println("El nombre: $nombre")
}

fun concatenacion() {
    val nombre = "mich"
    val edad = 23
    val datos = "El nombre es " + nombre + " la edad " + edad
    println(datos)
}
fun saludar() {
    print("Hola que tal")

}