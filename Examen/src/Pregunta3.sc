/*
Pregunta 3
Transforme la función anónima a una función con nombre

val generadorSaludoAnonimo: String => (String => String) =
  (fraseBase: String) =>
    (nombre: String) =>
      s"$fraseBase, $nombre!”
*/


def generadorSaludo(fraseBase: String): String => String =
  (nombre: String) => s"$fraseBase, $nombre!"

val saludoHola = generadorSaludo("Hola")
val saludoFormal = generadorSaludo("Buenos dias")

val ejemplo1 = saludoHola("Luis")
val ejemplo2 = saludoFormal("Ingeniero Luis")