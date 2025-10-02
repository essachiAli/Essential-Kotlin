package com.solicode.essentialkotlin

fun LevelLabel(level: Int):String{
    return when (level){
        1 -> "Beginner"
        2 -> "Intermediate"
        3 -> "Advanced"
        else -> "Unknown level"
    }
}