package acuario

// INTERFACES
interface AccionPez {
    fun comer()
    fun nadar() {
        println("🔄 Nadando elegantemente...")
    }
}

interface Reproduccion {
    fun reproducirse()
}

// CLASE ABSTRACTA
abstract class Pez {
    abstract val nombre: String
    abstract val color: String
    abstract val tamaño: Int // en cm
    abstract val temperaturaIdeal: IntRange

    open fun mostrarInfo() {
        println("$nombre - Color: $color, Tamaño: ${tamaño}cm")
    }
}

// CLASES CONCRETAS
class Tiburon : Pez(), AccionPez, Reproduccion {
    override val nombre = "Tiburón Blanco"
    override val color = "gris"
    override val tamaño = 300
    override val temperaturaIdeal = 18..24

    override fun comer() {
        println("🦈 ¡Cazando y comiendo peces pequeños!")
    }

    override fun reproducirse() {
        println("🐣 Nacimiento de crías vivas (ovovivíparo)")
    }

    override fun mostrarInfo() {
        super.mostrarInfo()
        println("   Temperatura ideal: ${temperaturaIdeal.first}-${temperaturaIdeal.last}°C")
    }
}

class PezPayaso : Pez(), AccionPez, Reproduccion {
    override val nombre = "Pez Payaso"
    override val color = "naranja con blanco"
    override val tamaño = 10
    override val temperaturaIdeal = 24..28

    override fun comer() {
        println("🐠 Comiendo algas y pequeños crustáceos")
    }

    override fun reproducirse() {
        println("🥚 Desove de huevos en anémonas")
    }

    fun interactuarConAnemona() {
        println("🌊 Nadando entre los tentáculos de la anémona")
    }
}

class Goldfish : Pez(), AccionPez {
    override val nombre = "Goldfish"
    override val color = "dorado"
    override val tamaño = 15
    override val temperaturaIdeal = 20..24

    override fun comer() {
        println("🐟 Comiendo escamas y vegetales")
    }

    override fun nadar() {
        println("💫 Nadando en círculos graciosos")
    }
}