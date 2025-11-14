
def myMethod(datos: List[Double]): Double = {
  val promedio = datos.sum / datos.size

  val sumaCuadrados = datos
    .map(x => {
      val d = x - promedio
      d * d
    })
    .sum

  math.sqrt(sumaCuadrados / datos.size)
}
