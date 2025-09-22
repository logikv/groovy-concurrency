package ru.otus

import static groovyx.gpars.GParsPool.*

withPool(4) {
    def tasks = []
    tasks << { println "start 1" ; sleep(3000); println "Результат 1" }.callAsync()
    tasks << { println "start 2" ; sleep(6500); println "Результат 2" }.callAsync()
    tasks << { println "start 3" ; sleep(800); println "Результат 3" }.callAsync()

    println "Ждем результаты..."

    tasks*.get()
}
// Вывод: "Результат 3", "Результат 1", "Результат 2" — в порядке завершения!
