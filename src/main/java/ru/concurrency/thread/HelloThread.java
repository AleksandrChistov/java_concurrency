package ru.concurrency.thread;

public class HelloThread extends Thread {
    @Override
    public void run() {
        System.out.println("Hello from Thread " + Thread.currentThread().getName());
    }

    public static void main(String[] args) {
        new HelloThread().start();
    }
}
