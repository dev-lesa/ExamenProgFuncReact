/*
Pregunta 2
Transformación de calificaciones

En una asignatura universitaria se manejan listas de calificaciones numéricas que, 
antes de ser registradas oficialmente, deben pasar por un proceso de transformación 
que puede variar según la política del docente. Algunas veces se requiere redondear 
cada calificación, otras veces aplicar una bonificación, y en ocasiones disminuir 
ligeramente aquellas calificadas demasiado altas. Se desea crear una solución en la 
que exista una función capaz de recibir tanto la lista de calificaciones como la lógica 
específica de transformación que se quiera aplicar, de manera que dicha función pueda 
reutilizarse con diferentes políticas. La función deberá producir una nueva lista con las 
calificaciones ya transformadas según la política que se envíe al momento de usarla.
*/

def transformar(calificaciones: List[Double])(politica: Double => Double): List[Double] =
  calificaciones.map(politica)

val redondear: Double => Double = _.round.toDouble

def bonificar(puntos: Double): Double => Double = nota => (nota + puntos).min(10.0)

def disminuirAltas(limite: Double, reduccion: Double): Double => Double = nota =>
  if nota > limite then (nota - reduccion).max(0.0) else nota

val notas = List(5.94, 6.05, 9.22, 9.78, 10.0)

val notasRedondeadas   = transformar(notas)(redondear)
val notasBonificadas   = transformar(notas)(bonificar(2.0))
val notasDisminuidas   = transformar(notas)(disminuirAltas(9.50, 0.5))
//le pido a la ia que me genere sin currying