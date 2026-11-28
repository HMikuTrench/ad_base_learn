package com.moe.myapplication.kotlin_base

fun main() {
//    var name: String = "张三"
////    name = null 这里写null会报错
//    var nickName: String? = "小三"
//    nickName = null
//    println(nickName)
////    println(nickName.toInt())
//    test01()
//    test01("张三丰")

}

fun test01(name: String? = null) {

// 1. ?. 安全调用 - 为 null 时不执行，返回 null
    val length = name?.length    // null（不会崩溃）
// 对比 Java: name.length → NullPointerException 💥

// 2. ?: Elvis 操作符 - 为 null 时返回默认值
    val len = name?.length ?: 0  // 0
    val displayName = name ?: "匿名"  // "匿名"

// 3. !! 非空断言 - 确定不为 null 时用，为 null 会崩溃
// val forced = name!!  // 💥 NullPointerException（不推荐使用）

// 4. ?.let { } 安全处理非空值
    name?.let {
        // 这里的 it 是非空的 String
        println("名字长度: ${it.length}")
    }
// 如果 name 为 null，let 块不执行
}

fun test02() {

}