package com.moe.myapplication.kotlin_base

class AppConfig {
    companion object {
        const val BASE_URL = "" //const 必须是固定的值，不能是表达式
        const val PAGE_SIZE = 10 // val 可以是表达式，求出值后就无法改变
    }
}

fun main() {
    println(AppConfig.PAGE_SIZE)
}