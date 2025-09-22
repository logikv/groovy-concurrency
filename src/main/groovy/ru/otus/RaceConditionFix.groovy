// Синхронизация через synchronized

class SafeCounter {
    int count = 0
    synchronized void increment() { // Ключевое слово!
        count++
    }
}

def counter = new SafeCounter()
def threads = []
def start = System.currentTimeMillis()

20.times {
    threads << Thread.start {
        100000.times { counter.increment() }
    }
}

threads*.join()

def end = System.currentTimeMillis()

println "С синхронизацией: ${counter.count}" // Всегда 10000
println "Время выполнения: ${end-start}"


/*

* // Можно синхронизировать не метод, а блок

void increment() {
    synchronized(this) {
        count++
    }
}*/