package acuario

interface Encendible {
    fun encender()
}

abstract class Dispositivo(val marca: String) {
    abstract val consumoEnergia: String

    fun mostrarInfo() {
        println("Dispositivo: $marca, Consumo: $consumoEnergia")
    }
}

class Laptop(marca: String) : Dispositivo(marca), Encendible {
    override val consumoEnergia = "Bajo (Batería)"

    override fun encender() {
        println("La laptop $marca está iniciando sesión...")
    }
}

class Servidor(marca: String) : Dispositivo(marca), Encendible {
    override val consumoEnergia = "Alto (Conectado 24/7)"

    override fun encender() {
        println("El servidor $marca está arrancando servicios de red...")
    }
}
