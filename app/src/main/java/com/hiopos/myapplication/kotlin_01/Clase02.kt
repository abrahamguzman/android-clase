package com.hiopos.myapplication.kotlin_01


fun main() {
    val numbers = listOf(1, -2, 3, -4, 5, -6)

    val positives1 = numbers.filter { isPositive(it) }
    val positives2 = numbers.filter { it > 0 }
    val positives3 = numbers.filter { x -> x > 0 }

    val isNegative = { x: Int -> x < 0 }
    val negatives = numbers.filter(isNegative)

    val doubleNumbers = numbers.map { it * 2 }
    val squareNumbers = numbers.map { it * it }

    println(doubleNumbers)
    println(squareNumbers)


    println(positives1)
    println(positives2)
    println(positives3)

}

fun isPositive(number: Int): Boolean {
    return number > 0
}

val registeredUsernames = mutableListOf("john_doe", "jane_smith")
val registeredEmails = mutableListOf("john@example.com", "jane@example.com")

fun uppercaseString(text: String): String {
    return text.uppercase()
}

fun uppercaseStringSingleExpresion(text: String) = text.uppercase()

fun functionsTypes() {
    val uppercaseStringLambda = { text: String -> text.uppercase() }

    println(uppercaseString("hello"))
    println(uppercaseStringLambda("hello from lambda"))
    println(uppercaseStringSingleExpresion("hello from single expression"))
    println("hello".uppercase())
}

fun sum(a: Int, b: Int) = a + b

fun printMessageWithPrefix(message: String = "CHAU", prefix: String): Unit {
    println("[$prefix] $message")
}

fun excersise01() {
    val greenNumbers = listOf(1, 4, 23)
    val redNumbers = listOf(17, 2)

    val quantityNumbres = greenNumbers.size + redNumbers.size
    val quantityNumbres2 = (greenNumbers + redNumbers).size
    val quantityNumbres3 = greenNumbers.count() + redNumbers.count()

    val allNumbers = greenNumbers + redNumbers
    val pairQuantityNumbers = allNumbers.count { it % 2 == 0 }

    println(allNumbers)
    println(pairQuantityNumbers)
}

fun isPair(number: Int): Boolean {
    return number % 2 == 0
}

fun isComplexNumber(number: Int): Boolean {
    return number % 2 + 10 / 100 == 0
}

fun lists() {
    // Listas Mutables
    val numerosMutables = mutableListOf(1, 2, 3, 4, 5)
    numerosMutables.add(6)
    numerosMutables.remove(2)
    numerosMutables.add(index = 0, element = 6)
    println("Lista Mutable: $numerosMutables")

    // Listas Inmutables
    val numeros = listOf(1, 2, 3, 4, 5)
    println(numeros)
    println(numeros.reversed())
    println("Lista Inmutable: $numeros")
}

fun sets() {
    // Sets Mutables
    val frutasMutables = mutableSetOf("Manzana", "Banana", "Naranja", "Manzana")
    frutasMutables.add("Pera")
    println("Set Mutable: $frutasMutables")

    // Sets Inmutables
    val frutasInmutables = setOf("Manzana", "Banana", "Naranja", "Manzana")
    println("Set Mutable: $frutasInmutables")
}

fun maps() {
    // Maps Mutables
    val persona = mutableMapOf(
        "nombre" to "Juan",
        "edad" to 30,
        "sueldo" to 1000.50,
        "casado" to false
    )
    persona["nombre"] = "Carlos"
    persona["apellido"] = "Perez"
    persona.remove("casado")
    val nombre = persona["nombre"]
    println("Map Mutable: $persona")

    // Maps Inmutables
    val personaInmutable = mapOf(
        "nombre" to "Juan",
        "edad" to 30,
        "sueldo" to 1000.50,
        "casado" to false
    )
    val nombreInmutable = personaInmutable["nombre"]
    println("Map Inmutable: $personaInmutable")
}