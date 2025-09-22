package ru.otus

import static groovyx.gpars.GParsPool.*

withPool(4) {
    def task1 = { sleep(1000); "Результат 1" }.callAsync()
    def task2 = { sleep(1500); "Результат 2" }.callAsync()
    def task3 = { sleep(800);  "Результат 3" }.callAsync()

    println "Ждем результаты..."
    println task1.get() // Блокирует до готовности
    println task2.get()
    println task3.get()
}
// Вывод: "Результат 3", "Результат 1", "Результат 2" — в порядке завершения!