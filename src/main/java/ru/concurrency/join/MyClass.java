package ru.concurrency.join;

public class MyClass implements Runnable {

    Thread mainThread;

    public MyClass(Thread mainThread) {
        this.mainThread = mainThread;
    }

    @Override
    public void run() {
        Thread t = Thread.currentThread();
        System.out.println("Thread started: " + t.getName());

        try {
            mainThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Thread finished: " + t.getName());
    }
}
