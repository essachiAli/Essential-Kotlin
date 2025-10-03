package com.solicode.essentialkotlin


fun main(){

    val arr = intArrayOf(7, 4, 8, 9)
    println(clsiusToF(13.4))
    println(greet("Ali"))

    //When calling a function, you can explicitly name parameters .
    println(greet(name = "Zakaria"))

    println(avg(1,4,9,9))
    println(avg(*arr))

    // Lambda function
    println(squere(4))
    println(shout("ali"))
    repeat(5){println("push")}

    //  Extension Function
    println("Ali".lastChar())
    // Extension Properties
    println("Ali".firstChar)

}
fun isGreetEnabled(name: String) = name.isNotBlank()
// Step 1 — Simple function (expression body)
fun clsiusToF(c: Double) = c * 9 / 5 + 32


// Step 2 — Named Settings & Defaults
fun greet(name: String, punctuation: String = "!")=
    "Bonjour, ${name.trim()}$punctuation"


// Step 3 — Variable number of arguments (vararg)
fun avg(vararg numbers: Int)= numbers.average()


// Step 4 — Simple Lambdas
val squere = {x: Int -> x * x}

val shout: (String) -> String = { it.uppercase()}

// Step 6 — Extension (code readability)
// An extension function in Kotlin allows for the addition of new
// functions to an existing class without modifying its source code or
// resorting to inheritance. This feature provides a way to extend the
// functionality of a class, even if it's a third-party library class or a
// class you cannot directly modify.

fun String.lastChar():Char {
    return this[this.length - 1]
}

val String.firstChar: Char
    get() = this[0]

