package ru.otus

// Пулы потоков (java.util.concurrent)

import java.util.concurrent.*

def executor = Executors.newFixedThreadPool(3)

(1..5).each { i ->
    executor.execute {
        println "Задача $i выполняется в потоке: ${Thread.currentThread().name}"
        sleep(1000)
    }
}

executor.shutdown()
executor.awaitTermination(10, TimeUnit.SECONDS) // Ждем завершения
println "Все задачи завершены."
