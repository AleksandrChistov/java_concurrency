package ru.concurrency.priority;


/**
 * Установка приоритета потоков <b>не гарантирует</b>, </br>
 * что поток фактически получит больше процессорного времени
 */
public class ThreadPriority extends Thread {
    @Override
    public void run() {
        System.out.println("running thread name is " + Thread.currentThread().getName());
        System.out.println("running thread priority is " + Thread.currentThread().getPriority());
    }

    public static void main(String[] args) {
        Thread t1 = new ThreadPriority();
        Thread t2 = new ThreadPriority();

        t1.setPriority(Thread.MIN_PRIORITY);
        t2.setPriority(Thread.MAX_PRIORITY);

        t1.start();
        t2.start();
    }
}
