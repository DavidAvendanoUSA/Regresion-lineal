import com.opencsv.CSVReader
import java.io.FileReader
import kotlin.math.pow

fun main() {
    println("Ingrese la ruta del archivo CSV (con columnas x,y):")
    val path = readLine() ?: return

    try {
        val puntos = leerPuntosCSV(path)

        if (puntos.isEmpty()) {
            println("El archivo no contiene datos validos.")
            return
        }

        val (pendiente, intercepto) = calcularRegresionLineal(puntos)

        println("\n--- RESULTADOS ---")
        println("Pendiente (m): $pendiente")
        println("Interseccion (b): $intercepto")
        println("Ecuacion de la recta: y = %.4f x + %.4f".format(pendiente, intercepto))
    } catch (e: Exception) {
        println("Error al leer el archivo: ${e.message}")
    }
}

fun leerPuntosCSV(ruta: String): List<Pair<Double, Double>> {
    val reader = CSVReader(FileReader(ruta))
    val puntos = mutableListOf<Pair<Double, Double>>()

    reader.use { r ->
        r.readAll().forEach { fila ->
            if (fila.size >= 2) {
                val x = fila[0].toDoubleOrNull()
                val y = fila[1].toDoubleOrNull()
                if (x != null && y != null) puntos.add(x to y)
            }
        }
    }
    return puntos
}

/**
 * Calcula la regresión lineal simple y devuelve Pair(m, b)
 */
fun calcularRegresionLineal(puntos: List<Pair<Double, Double>>): Pair<Double, Double> {
    val n = puntos.size
    val sumX = puntos.sumOf { it.first }
    val sumY = puntos.sumOf { it.second }
    val sumXY = puntos.sumOf { it.first * it.second }
    val sumX2 = puntos.sumOf { it.first.pow(2) }

    val m = (n * sumXY - sumX * sumY) / (n * sumX2 - sumX.pow(2))
    val b = (sumY - m * sumX) / n

    return m to b
}
