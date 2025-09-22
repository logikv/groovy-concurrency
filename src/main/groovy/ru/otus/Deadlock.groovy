package ru.otus

// Deadlock (Взаимная блокировка)

def lockA = new Object()
def lockB = new Object()

Thread.start {
    synchronized(lockA) {
        println "Thread 1: Захватил lockA, жду lockB..."
        sleep(1000)
        synchronized(lockB) {
            println "Thread 1: Захватил lockB"
        }
    }
}

Thread.start {
    synchronized(lockB) { // Меняем порядок!
        println "Thread 2: Захватил lockB, жду lockA..."
        sleep(1000)
        synchronized(lockA) {
            println "Thread 2: Захватил lockA"
        }
    }
}

// Программа зависнет! Оба потока ждут друг друга.