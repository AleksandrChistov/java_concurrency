package ru.concurrency.deadlock;

public class DeadLockClass {
    public static final Object cacheLock = new Object();
    public static final Object tableLock = new Object();

    public void oneMethod() {
        synchronized (cacheLock) {
            synchronized (tableLock) {
                // doSomething
                System.out.println("oneMethod locked");
            }
        }
    }

    public void anotherMethod() {
        synchronized (tableLock) {
            synchronized (cacheLock) {
                // doSomething
                System.out.println("anotherMethod locked");
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        DeadLockClass dl = new DeadLockClass();

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                dl.oneMethod();
            }
        });
        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                dl.anotherMethod();
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();
    }
}
