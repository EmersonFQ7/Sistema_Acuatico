package acuario

fun main() {
    println("🌊 BIENVENIDO AL SISTEMA ACUÁTICO VIRTUAL 🌊")
    println("=============================================")

    // DEMOSTRACIÓN DE HERENCIA Y POLIMORFISMO
    demostrarAcuarios()
    println()

    // DEMOSTRACIÓN DE CLASES ABSTRACTAS E INTERFACES
    demostrarPeces()
    println()

    // INTERACCIÓN DEL USUARIO
    interactuarConSistema()
}

fun demostrarAcuarios() {
    println("🧪 DEMOSTRACIÓN DE ACUARIOS")
    println("==========================")

    val acuarioStandard = Acuario(largo = 120, ancho = 40, alto = 50)
    acuarioStandard.imprimirDetalles()

    val acuarioPeces = Acuario(numeroDePeces = 15)
    println("Acuario para 15 peces:")
    acuarioPeces.imprimirDetalles()

    val torreLujosa = TanqueTorre(alto = 60, diametro = 30)
    torreLujosa.imprimirDetalles()
    torreLujosa.rotar()
}

fun demostrarPeces() {
    println("🐠 DEMOSTRACIÓN DE PECES")
    println("========================")

    val peces = listOf(
        Tiburon(),
        PezPayaso(),
        Goldfish()
    )

    peces.forEach { pez ->
        println("\n--- ${pez.nombre} ---")
        pez.mostrarInfo()
        pez.comer()
        pez.nadar()

        if (pez is Reproduccion) {
            pez.reproducirse()
        }

        if (pez is PezPayaso) {
            pez.interactuarConAnemona()
        }
    }
}

fun interactuarConSistema() {
    println("🎮 INTERACCIÓN")
    println("==============")

    // Simulación de alimentación
    println("⏰ Hora de alimentar a los peces:")
    val pezPayaso = PezPayaso()
    val goldfish = Goldfish()

    pezPayaso.comer()
    goldfish.comer()

    // Creación de acuario personalizado
    println("\n🏗️ Creando acuario personalizado...")
    val miAcuario = Acuario(largo = 150, ancho = 45, alto = 55)
    miAcuario.imprimirDetalles()

    println("💡 El sistema mantiene ${miAcuario.agua.toInt()} litros de agua")
    println("💰 Costo total: $${"%.2f".format(miAcuario.calcularCosto())}")

    println("\n🎉 ¡Sistema acuático configurado exitosamente!")
    println("=============================================")
}