package acuario
import kotlin.math.PI

open class Acuario(open var largo: Int = 100, open var ancho: Int = 20, open var alto: Int = 40) {

    constructor(numeroDePeces: Int) : this() {
        val volumenNecesario = numeroDePeces * 2000 * 1.1
        alto = (volumenNecesario / (largo * ancho)).toInt()
    }

    open val forma = "rectángulo"
    open val material = "vidrio"

    open var volumen: Int
        get() = ancho * alto * largo / 1000
        set(valor) {
            alto = (valor * 1000) / (ancho * largo)
        }

    open var agua: Double = 0.0
        get() = volumen * 0.9

    open fun calcularCosto(): Double {
        return volumen * 2.5  // $2.5 por litro
    }

    fun imprimirDetalles() {
        println("=== DETALLES DEL ACUARIO ===")
        println("Forma: $forma")
        println("Material: $material")
        println("Dimensiones: ${ancho}x${largo}x${alto} cm")
        println("Volumen: $volumen litros")
        println("Agua: ${"%.2f".format(agua)} litros (${"%.1f".format(agua/volumen*100.0)}% lleno)")
        println("Costo estimado: $${"%.2f".format(calcularCosto())}")
        println("---------------------------")
    }

    init {
        println("¡Acuario inicializado! ($forma)")
    }
}