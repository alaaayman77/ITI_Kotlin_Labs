package org.example

import kotlinx.coroutines.*

fun main() {

    runBlocking {
        val job = launch {

            val deferredResult = async {
                var last = 0
                for (i in 1..10) {
                    delay(300)
                    last = i
                    println("number from async: $last")
                }
                last
            }

            for (i in 1..10) {
                delay(300)
                println("number from launch: $i")
            }

            println("last value from a sync coroutine: ${deferredResult.await()}")
        }

        job.join()
    }
}
