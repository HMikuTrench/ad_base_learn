package com.moe.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

class MainActivity : ComponentActivity() { //MainActivity 类继承自 ComponentActivity 类
    //重写并调用父类的onCreate方法
    override fun onCreate(savedInstanceState: Bundle?) { //onCreate钩子函数
        super.onCreate(savedInstanceState)
        // 安全间距
        enableEdgeToEdge()
        // 设置页面的内容
        setContent {

        }
    }
}

