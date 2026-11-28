package com.moe.myapplication.kotlin_base

fun main() {
    val p1 = Person()
    p1.name = "miku"
    p1.age = 16
    p1.Intro()
    val p2 = Person()
    p2.name = "teto"
    p2.age = 33
    p2.Intro()
    println(p1) //输出的值为地址,toString也是
    println(p2)
}

class Person {
    var name: String = ""
    var age: Int = 1

    fun Intro() {
        println("姓名：$name, 年龄：$age")
    }
}