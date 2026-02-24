package org.example

import kotlinx.coroutines.*

suspend fun sumArray(arr: IntArray): Int {

    var sum = 0
    for (num in arr) {
        delay(1000)
        sum += num
    }

    return sum
}

fun main() {

    runBlocking {

        val arr = intArrayOf(1, 2, 3, 4, 5)
        val result = sumArray(arr)
        println("Sum = $result")
    }
}
