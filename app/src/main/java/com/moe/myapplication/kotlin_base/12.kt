package com.moe.myapplication.kotlin_base

object httpClient {
    var token: String = ""

    fun isLoggedIn(): Boolean = token.isNotEmpty()
}

fun main() {
    val res = httpClient.isLoggedIn()
    println(if (res) "已登录" else "未登录")

    httpClient.token = "223124213"

    val res1 = httpClient.isLoggedIn()
    println(if (res1) "已登录" else "未登录")
}