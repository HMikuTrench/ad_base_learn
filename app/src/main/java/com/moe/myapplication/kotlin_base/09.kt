package com.moe.myapplication.kotlin_base

fun main() {
    val animal = Animal("雪豹")
    animal.makeSound();
}

open class Animal(var name: String) {
    open fun makeSound() {
        println("$name 正在发出声音")
    }
}

class Dog(name: String) : Animal(name) {
    override fun makeSound() {
        println("$name 正在发出狗叫")
    }
}

class cat(name: String) : Animal(name) {
    override fun makeSound() {
        println("$name 正在猫叫")
    }
}