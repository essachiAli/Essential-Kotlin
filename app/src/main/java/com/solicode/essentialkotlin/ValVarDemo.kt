package com.solicode.essentialkotlin



fun main (){
    val appName = "HelloCounter" // inference
    val name: String = "Ali" //Explicit Types
    var count = 0

    println("Nom app: $appName, count = $count") //Template
}
//loop on range
fun sum0to(n: Int): Int {
    require(n >= 0)
    var s = 0
    for (i in 0..n) s += i
    return s
}
// version fonctionnelle: (0..n).sum()
