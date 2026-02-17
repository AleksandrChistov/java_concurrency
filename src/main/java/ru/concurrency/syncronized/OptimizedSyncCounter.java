package ru.concurrency.syncronized;

import java.util.concurrent.atomic.AtomicInteger;

public class OptimizedSyncCounter {
    private final AtomicInteger count = new AtomicInteger(0);

    public void increment() {
        count.incrementAndGet();
    }

    public void decrement() {
        count.decrementAndGet();
    }

    public int value() {
        return count.get();
    }
}
