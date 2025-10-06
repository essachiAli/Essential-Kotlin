package com.solicode.essentialkotlin.demo


fun main() {

    // Step 1 — Normal class: default behavior

    val p1 = PersonClassic("Ali", 25)
    val p2 = PersonClassic("Zakaria", 27)

    println("p1 == p2 ${p1 == p2}")
    println("toString(): $p1")
    println(p1.toString())

    println("============================================")
    // Step 2 — Data class: structural equality, readable toString
    val d1 = PersonData("Ada", 36)
    val d2 = PersonData("Solana", 54)

    println("p1 == p2 ? ${p1 == p2}")
    println("toString(): $p1")

    println("============================================")
    // Step 3— copy and destructuring (only with data class)

    val d3 = d1.copy(age = 54)
    println("d1: $d1")
    println("d3: $d3")

    // Destructuring Declaration
    // Kotlin automatically generates componentN() functions,
    // allowing you to unpack objects easily:
    val(name, age) = d3

    println("name= $name, age = $age")
    println(name)
    println(age)
}