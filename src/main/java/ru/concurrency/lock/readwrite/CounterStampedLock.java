package ru.concurrency.lock.readwrite;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.StampedLock;

public class CounterStampedLock {
    int count = 0;

    public static void main(String[] args) {
        CounterStampedLock counter = new CounterStampedLock();
        StampedLock sl = new StampedLock();

        try(ExecutorService executor = Executors.newFixedThreadPool(2)) {
            Runnable readTask = () -> {
                long stamp = sl.readLock();
                try {
                    System.out.println("Read task: " + counter.getValue());
                } finally {
                    sl.unlockRead(stamp);
                }
            };

            Runnable writeTask = () -> {
                long stamp = sl.writeLock();
                try {
                    counter.increment();
                } finally {
                    sl.unlockWrite(stamp);
                }
            };

            executor.submit(writeTask); // inc 1
            executor.submit(writeTask); // inc 2
            executor.submit(readTask);  // read 2
            executor.submit(writeTask); // inc 3

            executor.shutdown();
        }
    }

    public void increment() {
        count++;
        System.out.println("In increment " + count);
    }

    public int getValue() {
        return count;
    }
}
