package com.moe.myapplication.kotlin_base

fun main() {
    val car = Vehicle("自行车")
    car.intro()
    val car2 = Vehicle("自行车", 10)
    car2.intro()
}

class Vehicle(var type: String) {

    var wheels: Int = 0

    init {
        wheels = when (type) {
            "小轿车" -> 4
            "大货车" -> 8
            "自行车" -> 2
            else -> 0
        }
    }

    constructor(type: String, wheels: Int) : this(type) {
        this.wheels = wheels
    }

    fun intro() {
        println("车辆类型：$type, 轮胎数量：$wheels 个")
    }
}