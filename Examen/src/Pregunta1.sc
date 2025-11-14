/* Pregunta 1
Transforme el siguiente método Java desarrollado de forma imperativa a una versión funcional utilizando Scala.

double myMethod(List<Double> datos) {

    double suma = 0.0;
    for (int i = 0; i < datos.size(); i++) {
        suma += datos.get(i);
    }
    double promedio = suma / datos.size();

    double sumaCuadrados = 0.0;
    for (int i = 0; i < datos.size(); i++) {
        double diferencia = datos.get(i) - promedio;
        sumaCuadrados += diferencia * diferencia;
    }

    return Math.sqrt(sumaCuadrados / datos.size());
} */

def myMethod(datos: List[Double]): Double = {
  val promedio: Double = datos.sum / datos.size
  val sumaCuadrados: Double = datos.map { x =>
    val d = x - promedio
    d * d
  }.sum
  
  return math.sqrt(sumaCuadrados / datos.size)
}
