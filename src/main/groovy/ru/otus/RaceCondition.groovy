package ru.otus

// Пример Race Condition
class Counter {
    int count = 0
    void increment() { count++ } // НЕ атомарно!
}

def counter = new Counter()
def threads = []


def start = System.currentTimeMillis()

// Запускаем 10 потоков, каждый инкрементит 1000 раз
20.times {
    threads << Thread.start {
        100000.times { counter.increment() }
    }
}

threads*.join() // Ждем все потоки
def end = System.currentTimeMillis()

println "Ожидаем: 10000, Получили: ${counter.count}" // Часто < 10000!
println "Время выполнения: ${end-start}"
