/* Pregunta 1
Transforme el siguiente metodo Java desarrollado de forma imperativa a una versión funcional utilizando Scala.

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
  val sumaCuadrados: Double = datos.map { x =>
    val d = x - (datos.sum / datos.size)
    d * d
  }.sum
  return math.sqrt(sumaCuadrados / datos.size)
}

myMethod(List(1.0, 2.0, 3.0))