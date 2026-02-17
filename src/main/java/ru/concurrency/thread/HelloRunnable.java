package ru.concurrency.thread;

public class HelloRunnable implements Runnable {
    @Override
    public void run() {
        System.out.println("Hello from Runnable " + Thread.currentThread().getName());
    }

    public static void main(String[] args) {
        new Thread(new HelloRunnable()).start();
    }
}
