package ru.otus

import static groovyx.gpars.GParsPool.*

withPool {
    def slowCalc = { n ->
        println "Вычисляю факториал для $n..."
        sleep(1000) // Эмулируем долгий расчет
        (1..n).inject(1) { acc, i -> acc * i }
    }.memoize() // Кэшируем!

    println slowCalc(6) // Вычисляет и кэширует
    println slowCalc(6) // Берет из кэша — мгновенно!
    println slowCalc(6) // Вычисляет заново
    println slowCalc(5) // Опять из кэша
}
