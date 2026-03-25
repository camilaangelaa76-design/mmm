package acuario

fun ejemploPropioLaboratorio() {
    println("- EJEMPLO PROPIO -")

    val miLaptop = Laptop("Dell XPS")
    val miServidor = Servidor("HP ProLiant")

    miLaptop.mostrarInfo()
    miLaptop.encender()

    println("--------------------------------")

    miServidor.mostrarInfo()
    miServidor.encender()

    println("-fin de ejemplo-")
}

fun main() {
    ejemploPropioLaboratorio()
}
