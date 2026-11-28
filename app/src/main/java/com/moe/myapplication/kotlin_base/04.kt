package com.moe.myapplication.kotlin_base

fun main() {
//    listDemo()
    mapDemo()
}

fun listDemo() {
    val subject = listOf("ArkTS", "ArkUI", "Android")
    println(subject[0])
    println(subject.size)
    println(subject.last())

    val cartList = mutableListOf("shoes", "clothes", "apples")
    cartList.add("kotlin")
    cartList.remove("apples")
    cartList[2] = "666"
    println(cartList)
}

fun mapDemo() {
//    val scores = mapOf("Jack" to 90, "Tom" to 100, true to 80)
//    println(scores.keys)
//    println(scores.values)
//    println(scores["Tom"])

    val mutableScores = mutableMapOf("James" to 5)
    mutableScores["zhangsan"] = 100
    println(mutableScores)


}