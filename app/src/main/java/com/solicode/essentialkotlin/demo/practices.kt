package com.solicode.essentialkotlin.demo



fun main() {
    val p = Person("Ali", 20)
    println("${p.name} est adulte ? ${p.isAdult()}")
    greet("Sara")
    println(checkAge(20))

    val c1 = Counter()
    val c2 = c1.increment()
    println(c1) // Counter(count=0)
    println(c2) // Counter(count=1)
}

data class Counter(val count: Int = 0) {
    fun increment() = copy(count = count + 1)
}
class Person(val name: String, val age: Int) {
    fun isAdult() = age >= 18
}

fun greet(name: String) = println("Bonjour, $name")

fun checkAge(age: Int) =
    if (age >= 18) "Majeur" else "Mineur"