package org.example;


import AlteratingOutput.AlteratingOutput;
import lock.DeadLock;
import lock.LiveLock;

public class Main {
    public static void main(String[] args) {
        AlteratingOutput.startAlternatingPrint(); //Последовательный вывод 1 и 2
        LiveLock.demonstrateLivelock(); //Программа уходит в LiveLock
        DeadLock.demonstrateDeadlock(); //Программа уходит в DeadLock

    }
}