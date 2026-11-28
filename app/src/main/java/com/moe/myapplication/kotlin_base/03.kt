package com.moe.myapplication.kotlin_base

fun main() {
//    println(ifDemo(80))
//    whenDemo(2)
//    whenDemo2(91)
//    forDemo()

}

//fun ifDemo(score: Int): String {
////    if(score >= 70){
////        println("Good")
////    }else if (score >= 60){
////        println("Not Bad!")
////    }else {
////        println("Bad")
////    }
//    val res = if (score >= 60) "及格" else "不及格"
//    return res
//}

fun whenDemo(difficulty: Int) {
    val level = when (difficulty) {
        1, 2 -> "easy"
        3, 4 -> "normal"
        else -> "difficult"
    }
    println(level)
}

fun whenDemo2(score: Int) {
    val level = when {
        score >= 90 -> "very good"
        else -> "unknown"
    }
    println(level)
}

fun forDemo() {
//    for (i in 1..5) {
//        println(i)
//    } //输出 1 2 3 4 5

//    for (i in 1..20 step 2) {
//        println(i)
//    } // 输出 1 3 5 .。。

//    for (i in 20 downTo 1 step 2) {
//        println(i)
//    } // 输出 20 18 16 ...
    val question = listOf("Activity", "Class", "Function")
//    for (q in question){
//        println(q)
//    }

    for ((index, q) in question.withIndex()) {
        println("$index --- $q")
    }
}

fun whileDemo(){

}