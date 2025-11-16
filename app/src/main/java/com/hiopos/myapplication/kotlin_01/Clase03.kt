package com.hiopos.myapplication.kotlin_01


/*class Contact(val id: Int, var email: String, val name: String = "DESCONOCIDO") {
    val type = "personal"

    fun printInfo() {
        println("ID: $id, Email: $email, Name: $name, Type: $type")
    }
}

val contacto = Contact(1, "contacto@gmail.com")*/

class UserClass(val id: Int, var username: String, val age: Int) {
    override fun toString(): String {
        return "UserClass(id=$id, username='$username', age=$age)"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is UserClass) return false

        if (id != other.id) return false
        if (username != other.username) return false
        if (age != other.age) return false

        return true
    }
}


data class UserDataClass(val id: Int, val username: String, val age: Int)

val userClass = UserClass(1, "Milton", 24)
val anotherUserClass = UserClass(1, "Milton", 24)

val userDataClass = UserDataClass(2, "Abraham", 25)
val anotherUserDataClass = UserDataClass(2, "Abraham", 25)

fun main() {
    println(userClass.toString())
    println(anotherUserClass.toString())
    println(userDataClass.toString())

    val abrahamUser = userDataClass.copy(username = "Abraham2")
    println(abrahamUser.toString())

    println("userDataClass == anotherUserDataClass: ${userDataClass == anotherUserDataClass}")
    println("userClass == anotherUserClass: ${userClass == anotherUserClass}")
}