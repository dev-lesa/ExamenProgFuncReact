def transformar(
                 calificaciones: List[Double],
                 politica: Double => Double
               ): List[Double] =
  calificaciones.map(politica)

val redondear: Double => Double = _.round.toDouble

def bonificar(puntos: Double): Double => Double =
  nota => (nota + puntos).min(10.0)

def disminuirAltas(limite: Double, reduccion: Double): Double => Double =
  nota => if nota > limite then (nota - reduccion).max(0.0) else nota

val notas = List(5.94, 6.05, 9.22, 9.78, 10.0)

val notasRedondeadas   = transformar(notas, redondear)
val notasBonificadas   = transformar(notas, bonificar(2.0))
val notasDisminuidas   = transformar(notas, disminuirAltas(9.50, 0.5))
