class Lampara {
    var encendida: Boolean = false // inicia en false porque esta apagada

    fun encender() {
        encendida = true
    }
    fun apagar() {
        encendida = false
    }
    fun estado(): String {
        if (encendida == true) {
            return "Encendida"
        } else {
            return "Apagada"
        }
    }
}

class Semaforo {
    var color : String = "Color"

    fun cambiarRojo() {
        color = "rojo"
    }

    fun cambiarAmarillo(){
        color = "amarillo"
    }

    fun cambiarVerde() {
        color = "verde"
    }

    fun mostrarColor() : String {
        return color
    }
}

class Reproductor {
    var cancion : String = "Cancion"
    var reproduciendo : Boolean = false

    fun reproducir(cancion : String) {
        reproduciendo = true
        this.cancion = cancion
    }

    fun pausar() {
        reproduciendo = false
    }

    fun estado(): String {
        if (reproduciendo == true) {
            return "Reproduciendo $cancion"
        } else {
            return "Pausado"
        }
    }

}

class Termometro {
    var temperatura : Double = 0.0

    fun subir(grados : Double) {
        this.temperatura = temperatura + grados
    }

    fun bajar(grados : Double) {
        this.temperatura = temperatura - grados
    }

    fun mostrarTemperatura() : String {
        return temperatura.toString()
    }
}

class Puerta {
    var abierta : Boolean = false

    fun abrir() {
        abierta = true
    }

    fun cerrar() {
        abierta = false
    }

    fun estado(): String {
        if (abierta == true) {
            return "Abierta"
        } else {
            return "Cerrada"
        }
    }
}

fun main() {
    // Lampara
    val lampara = Lampara()
    println(lampara.estado())  // Apagada
    lampara.encender()
    println(lampara.estado())  // Encendida

    // Semaforo
    val semaforo = Semaforo()
    semaforo.cambiarRojo()
    println(semaforo.mostrarColor())
    semaforo.cambiarAmarillo()
    println(semaforo.mostrarColor())

    // Reproductor
    val rep = Reproductor()
    rep.reproducir("Imagine")
    println(rep.estado())
    rep.pausar()
    println(rep.estado())

    // Termometro
    val t = Termometro()
    t.subir(5.0)
    t.bajar(2.0)
    println(t.mostrarTemperatura())

    //Puerta 
    val puerta = Puerta()
    puerta.abrir()
    println(puerta.estado())

}