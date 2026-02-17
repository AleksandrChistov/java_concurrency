package ru.concurrency.join;

public class JoinExample {
    public static void main(String[] args) {
        Thread t1 = new Thread(new MyClass(Thread.currentThread()), "t1");
        Thread t2 = new Thread(new MyClass(Thread.currentThread()), "t2");

        t1.start();

        try {
            t1.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        t2.start();
    }
}
