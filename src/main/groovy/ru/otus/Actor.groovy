package ru.otus

import groovyx.gpars.actor.DefaultActor

class WorkingEncryptorActor extends DefaultActor {
    private String encryptionKey

    void act() {
        // Бесконечный цикл для обработки сообщений
        loop {
            react { msg ->
                if (msg instanceof String) {
                    if (msg.startsWith("KEY:")) {
                        encryptionKey = msg.substring(4)
                        println "[${Thread.currentThread().name}] 🔑 Ключ установлен: $encryptionKey"
                    } else if (encryptionKey) {
                        // Простое "шифрование" — сдвиг символов
                        String encrypted = msg.chars()
                                .collect { (char)(it + encryptionKey.length()) }
                                .join()
                        reply "🔒 $encrypted"
                    } else {
                        reply " Ошибка: Ключ шифрования не установлен. Отправьте 'KEY:ваш_ключ'"
                    }
                } else {
                    reply "Ошибка: Поддерживаются только строковые сообщения."
                }
            }
        }
    }
}

// --- ЗАПУСК И ТЕСТИРОВАНИЕ ---

// Создаём и запускаем актора
def encryptor = new WorkingEncryptorActor().start()

println "🚀 Актор запущен. Тестируем..."

// 1. Пытаемся зашифровать без ключа
def response1 = encryptor.sendAndWait("Привет, Мир!")
println "➡️  Ответ 1: $response1"

// 2. Устанавливаем ключ
encryptor.sendAndWait("KEY:GROOVY")

// 3. Шифруем сообщение с установленным ключом
def response2 = encryptor.sendAndWait("Привет, Мир!")
println "➡️  Ответ 2: $response2"

println "✅ Тестирование завершено."
