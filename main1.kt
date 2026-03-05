
 // DATA CLASS Huesped

data class Huesped(
    val documento: String,
    val nombre: String,
    val telefono: String,
    val correo: String
)

fun main() {
    println("REGISTRO DE HUÉSPEDES")

    //  DECLARACIÓN DE VARIABLES PARA ALMACENAMIENTO TEMPORAL
    var documento: String
    var nombre: String
    var telefono: String
    var correo: String

    // Validación: El documento no debe estar vacío
    do {
        print("Ingrese número de documento: ")
        documento = readln().trim()
        if (documento.isEmpty()) println("Error: El documento es obligatorio.")
    } while (documento.isEmpty())

    // Validación: El nombre no debe estar vacío
    do {
        print("Ingrese nombres completos: ")
        nombre = readln().trim()
        if (nombre.isEmpty()) println("Error: El nombre es obligatorio.")
    } while (nombre.isEmpty())

    // Validación: Teléfono solo dígitos
    
    do {
        print("Ingrese número de teléfono: ")
        telefono = readln().trim()
        val soloDigitos = telefono.all { it.isDigit() } && telefono.isNotEmpty()
        if (!soloDigitos) println("Error: El teléfono debe contener solo números.")
    } while (!(telefono.all { it.isDigit() } && telefono.isNotEmpty()))

    // Validación: Correo electrónico con formato válido
    do {
        print("Ingrese correo electrónico: ")
        correo = readln().trim()
        val formatoValido = correo.contains("@") && correo.contains(".")
        if (!formatoValido) println("Error: Formato de correo inválido (ejemplo@dominio.com).")
    } while (!(correo.contains("@") && correo.contains(".")))

    // objeto creado a partir de la data class Huesped
    val nuevoHuesped = Huesped(documento, nombre, telefono, correo)

    // resultado de datos registrados
    println("REGISTRO EXITOSO")
    println("Número de Documento: ${nuevoHuesped.documento}")
    println("Nombres Completos:   ${nuevoHuesped.nombre}")
    println("Número de Teléfono:  ${nuevoHuesped.telefono}")
    println("Correo Electrónico:  ${nuevoHuesped.correo}")
   
}