package org.example

import kotlinx.coroutines.*

fun main() {

    runBlocking {
        val job1 = launch {
            try {
                while (true) {
                    println("Coroutine 1 running...")
                    delay(1000)
                }
            } catch (e: CancellationException) {
                println("Coroutine 1 cancelled")
            }

        }

        val job2 = launch {
            try {
                while (true) {
                    println("Coroutine 2 running...")
                    delay(1000)
                }
            } catch (e: CancellationException) {
                println("Coroutine 2 cancelled")
            }

        }

        delay(10000)

        job1.cancel()
        job2.cancel()
        job1.join()
        job2.join()
        println("Both coroutines stopped")
    }
}
