package ru.concurrency.syncronized;

public class SynchronizedBlockCounter {
    private int count = 0;

    public void increment() {
        // do something
        synchronized (this) { // this can be any object
            count++;
        }
    }

    public void decrement() {
        // do something
        synchronized (this) {
            count--;
        }
    }

    public int value() {
        synchronized (this) { // this can be any object
            return count;
        }
    }
}
