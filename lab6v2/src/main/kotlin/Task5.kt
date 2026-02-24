package org.example

import kotlinx.coroutines.*

fun main() {

    runBlocking {
        val job = launch {
            repeat(5) { i ->
                println("Job working $i")
                delay(1000)
            }

        }
        println("Waiting using join...")
        job.join()
        val job2 = launch {
            repeat(10) { i ->
                println("Job2 working $i")
                delay(1000)
            }

        }

        delay(3000)
        println("Cancelling job2...")
        job2.cancelAndJoin()
        println("Done")
    }
}
