package com.solicode.essentialkotlin.demo

import kotlin.random.Random

fun main(){
    println("=== DEMO Null-safety ===")
    println(greet(null))        // ""
    println(greet("  "))        // ""
    println(greet("  Ada "))    // "Bonjour, Ada !"

    println("=== DEMO Null-safety ===")
    println(greet("  Ada "))    // "Bonjour, Ada !"
    println(parseCount(null))   // 0
    println(parseCount(" -5 ")) // 0
    println(parseCount(" 12 ")) // 12

    println("=== DEMO Null-safety ===")
    println(greet("  Ada "))
    println(parseCount(" 12 "))
    println(safeAt(listOf(10, 20), 1))  // 20
    println(safeAt(listOf(10, 20), 9))  // -1

    println("=== DEMO Null-safety ===")
    println(greet("  Ada "))
    println(parseCount(" 12 "))
    println(safeAt(listOf(10, 20), 1))
    println(parseAnyToNonNegativeInt("42"))   // 42
    println(parseAnyToNonNegativeInt("x"))    // 0
    println(parseAnyToNonNegativeInt(null))   // 0
    println(pipeline(" Ada ", " 12 "))        // "Bonjour, Ada !#12"

    println("=== DEMO Null-safety ===")
    println(lengthOrZero(null))     // 0
    println(lengthOrZero("Kotlin")) // 6

    // Exemple positif (évite un crash intentionnel) :
    println(nonNullOrFail("OK"))    // "OK"
}

fun greet(input: String?): String =
    input
        ?.trim()
        ?.takeIf { it.isNotEmpty() }
        ?.let { "Bonjour, $it !" }
        ?: ""
fun parseCount(input: String?): Int =
    input
        ?.trim()
        ?.toIntOrNull()
        ?.coerceAtLeast(0)
        ?: 0

fun safeAt(xs: List<Int>, index: Int): Int =
    xs.getOrNull(index) ?: -1

fun parseAnyToNonNegativeInt(x: Any?): Int =
    (x as? String)?.toIntOrNull()?.coerceAtLeast(0) ?: 0

fun pipeline(name: String?, countText: String?): String =
    "${greet(name)}#${parseCount(countText)}"

// ✅ Alternatives sûres :
fun lengthOrZero(s: String?): Int = s?.length ?: 0

fun nonNullOrFail(s: String?): String =
    requireNotNull(s) { "Valeur requise non fournie" }

// Non-nullable by default: In Kotlin, variables are non-nullable by default.
// This means a variable of a type like String cannot hold a null value.
// Attempting to assign null to a non-nullable variable will result in a
// compile-time error.

// Safe call operator (?.): When working with nullable types,
// the safe call operator allows you to call methods or access properties
// only if the object is not null. If the object is null,
// the expression evaluates to null instead of throwing an NPE.

    //val length: Int? = nullableName?.length

// Elvis operator (?:): The Elvis operator provides a
// default value when a nullable expression is null.

    //val nameLength: Int = nullableName?.length ?: 0

// Non-null assertion operator (!!): This operator converts any value
// to a non-nullable type and throws an NPE if the value is null.
// It should be used with caution, only when you are certain the
// value will not be null.

    //val sureName: String = nullableName!!

