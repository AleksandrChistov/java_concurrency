package ru.concurrency.syncronized;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        OptimizedSyncCounter sc = new OptimizedSyncCounter();

        Thread thread1 = new Thread(() -> {
            for (int i = 0; i < 1_000_000; i++) {
                sc.increment();
            }
        });

        Thread thread2 = new Thread(() -> {
            for (int i = 0; i < 1_000_000; i++) {
                sc.decrement();
            }
        });

        long startTime = System.nanoTime();

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();

        long endTime = System.nanoTime();

        System.out.println("Finished: " + sc.value());
        System.out.println("Time: " + (endTime - startTime) / 1_000_000 + " ms");
    }
}
