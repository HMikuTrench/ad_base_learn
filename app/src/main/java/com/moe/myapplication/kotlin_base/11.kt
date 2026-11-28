package com.moe.myapplication.kotlin_base


data class Student(
    val id: Int,
    var name: String,
    val className: String,
    var score: Int = 60
)

fun main() {
    val stu1 = Student(1, "张三", "一年级二班", 88)
    val stu2 = Student(2, "李四", "一年级三班", 70)
    val stu3 = Student(2, "李四", "一年级三班", 70)
    println(stu1)
    println(stu2)
    println(stu1 == stu2)
    println(stu2 == stu3)
    val stu4 = stu1.copy(id = 4, name = "王语嫣")
    println(stu4)

    val (id, name, className) = stu2
    println("学号：$id , 姓名：$name, 班级：$className")

    println(stu1.hashCode())
    println(stu1.hashCode())
    println(stu2.hashCode())
    println(stu3.hashCode())

}
