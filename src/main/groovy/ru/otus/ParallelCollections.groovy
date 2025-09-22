package ru.otus

import static groovyx.gpars.GParsPool.*

def start = System.currentTimeMillis()

def numbers1 = (1..100000000).toList()

// Последовательно
def seqResult = numbers1
        .findAll { it % 2 == 0 }
        .collect { it * it }
        .sum()

def mid = System.currentTimeMillis()


withPool(4) {
    def numbers2 = (1..100000000).toList()

    // Параллельно
    def parResult = numbers2
            .findAllParallel { it % 2 == 0 }
            .collectParallel { it * it }
            .sumParallel()

    def end = System.currentTimeMillis()

    println "Последовательно: ${mid - start} мс, Результат: $seqResult"
    println "Параллельно:   ${end - mid} мс, Результат: $parResult"
}
// На больших коллекциях параллельно будет быстрее!
