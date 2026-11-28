package com.moe.myapplication.kotlin_base

fun main() {
    fun01()
}

fun String.isEmail(): Boolean {
    return this.contains("@") && this.contains('.')
}

val String.isLong: Boolean
    get() = this.length > 10

fun fun01() {
    val str = "张三丰"
    val myEmail: String = "xiabeize@outlook.com"
    println(myEmail.isEmail())
    val height = 100.toPx()
    println(height)
    val str2 = "jack"
    println(str2.upperCaseFirst())
    println(str2.isLong)
}

fun Int.toPx(): Int = (this * 2.5).toInt()

fun String.upperCaseFirst(): String {
    if (isEmpty()) return this
    return this[0].uppercaseChar() + this.substring(1)
}

