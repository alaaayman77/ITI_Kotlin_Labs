package org.example

import kotlinx.coroutines.*

suspend fun factorial(n: Int): Long {

    return coroutineScope {

        val deferredRes = async {
            var result = 1L
            for (i in 1..n) {
                result *= i
                delay(300)
            }
            result
        }

        deferredRes.await()
    }
}

fun main() {

    runBlocking {

        val value = factorial(5)
        println("factorial res = $value")
    }
}
