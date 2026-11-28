package com.moe.myapplication.kotlin_base

fun main() {
    val man = Man("张三", 18, "骑车")
    man.intro()
    man.work("学生")
    man.eat()
}

interface IPerson {
    val name: String
    val age: Int

    fun intro()
    fun work(job: String)

    fun eat() { //非正常情况
        println("Eating")
    }
}

interface IOther {
    val hobby: String

    fun test()
}

class Man(override val name: String, override val age: Int, override val hobby: String) : IPerson , IOther{
    override fun intro() {
        println("我叫：$name,今年：${age}岁")
    }

    override fun work(job: String) {
        println("我的工作是：$job")
    }

    override fun test() {
        println("我的爱好是：$hobby")
    }
}