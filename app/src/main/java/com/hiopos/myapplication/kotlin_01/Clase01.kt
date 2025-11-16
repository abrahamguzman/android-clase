package com.hiopos.myapplication.kotlin_01

/*
    void printHelloJava() {
        System.out.println("Hello, World!");
    }

    Int sum(Int a, Int b) {
        return a + b;
    }

    class Main {
        public static void main(String[] args) {

        }
    }

    for (int i = 0; i < 10; i++) {
        System.out.println(i);
    }

*/


/*
SHORTCUTS:
    Formatear: Ctrl + Alt + L
    Cambiar nombre variable: Shift + F6
 */

fun main() {

}

fun variables() {
    val edad: Int = 30
    var nombre: String = "Juan"
    val sueldo: Double = 1000.50
    val casado: Boolean = false

    var apellido: String = "Perez"
    apellido = "Gomez"

    nombre = "Carlos"
    println("Hola $nombre $apellido, tienes $edad años y tu sueldo es $sueldo")
}

fun forExample() {
    val animales = listOf("Perro", "Gato", "Pajaro", "Tortuga")

    for (animal in animales) {
        println(animal)
    }

    for (i in 1..10) {
        println(i)
    }
}

fun whenExample() {
    val userRole = "asdfasdfafd"

    when (userRole) {
        "ADMIN" -> println("ES ADMIN")
        "USER" -> println("ES USER")
        "GUEST" -> println("ES GUEST")
        else -> println("NO ES NINGUNO")
    }
}

fun ifExample() {
    val edad: Int = 17

    if (edad >= 18) {
        println("ES MAYOR")
    } else {
        println("ES MENOR")
    }

    //val message: String = if (edad >= 18) "ES MAYOR" else "ES MENOR"
}

fun printHelloKotlin() {
    println("Hello, Kotlin!")
}

fun sumKotlin(a: Int, b: Int): Int {
    return a + b
}