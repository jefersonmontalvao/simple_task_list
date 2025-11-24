package com.example.testkotlin

sealed class Screen(val route: String) {
    object Home : Screen("home")

    object Detail : Screen("detail/{id}") {
        fun createId(id: Int): String = "detail/$id"
    }
}