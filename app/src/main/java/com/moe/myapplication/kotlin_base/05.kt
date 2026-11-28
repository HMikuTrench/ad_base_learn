package com.moe.myapplication.kotlin_base

data class QuestionItem(
    val id: String,
    val stem: String,
    val difficulty: Int,
    val views: Int,
    val likeCount: Int
)

fun main() {
    val questions = listOf(
        QuestionItem("1", "Activity生命周期", 1, 100, 20),
        QuestionItem("2", "Handler原理", 3, 500, 80),
        QuestionItem("3", "Compose状态管理", 2, 300, 50),
        QuestionItem("4", "Binder机制", 5, 800, 150)
    )

//    val easy = questions.filter({ item -> item.difficulty <= 2 } )
//    val easy = questions.filter { it.difficulty <= 2 }
//    println(easy)

//    val titles = questions.map { it.stem }
//    println(titles)
//
//    val byViews = questions.sortedBy { it.views } //升序排列
//    println(byViews)
//    val byViewsDesc = questions.sortedByDescending { it.views }
//    println(byViewsDesc)

//    questions.forEach { q ->
//        println("${q.stem} -- ${q.views}次浏览")
//    }
//    questions.forEach {
//        println("${it.stem} -- ${it.views}次浏览") //与上面相同
//    }

//    val res = questions.find { it.id == "3" }
//    println(res)


//    val res = questions.findLast{ it.views > 300 }
//    println(res)
//    val hardest = questions.maxByOrNull { it.difficulty }
//    println(hardest)
    val hasHard = questions.any { it.difficulty >= 5 } //有难度大于等于5的
    println(hasHard) //true
    val allEasy = questions.all { it.difficulty <= 2 } // 是否所有难度超过2的
    println(allEasy) //false
    val noneImpossible = questions.none { it.difficulty > 5 } //没有难度超过5的
    println(noneImpossible) //true

    val hardCount = questions.count { it.difficulty > 2 } //难度超过2的
    println(hardCount)
    val groupBy = questions.sortedBy { it.difficulty }.groupBy { it.difficulty }
    println(groupBy)

    val res = questions
        .filter { it.difficulty >= 3 }
        .sortedByDescending { it.views }
        .firstOrNull()
        ?.stem //?为空安全
    println(res)
}

