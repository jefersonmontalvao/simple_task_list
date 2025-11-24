package com.example.simpletasklist.common

fun isStringList(list: Any): Boolean {
    if (list is List<*>) {
        return list.all { it is String }
    }
    return false
}