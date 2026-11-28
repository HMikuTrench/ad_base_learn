package com.moe.myapplication.kotlin_base

fun main() {
    val man = Person2(name = "张三", age = 18)
    man.intro()
    val woman = Person3(name = "miku", age = 16)
    woman.intro()
//    val p5 = Person3("", 1);
}

// 显式主构造函数
class Person2 constructor(var name: String, var age: Int) {
    fun intro() {
        println("姓名：$name, 年龄：$age")
    }
}

// 隐式主构造函数
class Person3(var name: String, var age: Int) {

    constructor(name: String, age: Int, city: String) : this(name, age) {
        this.name = name
        this.age = age
    }

    init {
        println("init 代码块")
        require(name.isEmpty()) { "姓名不能为空" }
    }

    fun intro() {
        println("姓名：$name, 年龄：$age")
    }
}