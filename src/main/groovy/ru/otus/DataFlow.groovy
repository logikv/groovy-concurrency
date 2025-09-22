package ru.otus

import groovyx.gpars.dataflow.*

def x = new DataflowVariable()
def y = new DataflowVariable()
def sum = x + y

x << 10
y << 20

println "Результат: ${sum.val}"