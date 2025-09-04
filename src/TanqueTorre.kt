package acuario
import kotlin.math.PI

class TanqueTorre(override var alto: Int, var diametro: Int) :
    Acuario(alto = alto, ancho = diametro, largo = diametro) {

    override val forma = "cilindro"
    override val material = "acrílico premium"

    override var volumen: Int
        get() = (PI * (diametro/2) * (diametro/2) * alto / 1000).toInt()
        set(valor) {
            alto = ((valor * 1000) / (PI * (diametro/2) * (diametro/2))).toInt()
        }

    override var agua: Double = 0.0
        get() = volumen * 0.85  // 85% de agua

    override fun calcularCosto(): Double {
        return volumen * 4.0  // $4.0 por litro (más caro)
    }

    fun rotar() {
        println("¡El tanque torre está rotando para limpieza!")
    }
}