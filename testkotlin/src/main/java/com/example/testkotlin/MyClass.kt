package com.example.testkotlin


import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

fun main() = runBlocking {
    println(Screen.Home.route)
    println(Screen.Detail.createId(2))
}
