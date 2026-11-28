package com.moe.myapplication.kotlin_base

enum class SortType(val value: Int) {
    Default(0),
    DifficultyLow(10),
    DifficultyHigh(11),
    ViewLow(20),
    ViewHigh(21),
    Commend(30)
}

fun main() {
    val sort = SortType.DifficultyHigh
    println(sort.name)
    println(sort.value)
    sortFun(sort)
}

fun sortFun(sort: SortType) {
    when (sort) {
        SortType.Default -> println("默认排序")
        SortType.ViewLow, SortType.ViewHigh -> println("按浏览量排序")
        SortType.DifficultyLow, SortType.DifficultyHigh -> println("按难度排序")
        SortType.Commend -> println("推荐排序")
    }
}