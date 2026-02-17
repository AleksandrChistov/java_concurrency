package ru.concurrency.interrupt;

public class InterruptedClass {
    public static void main(String[] args) throws InterruptedException {
        Thread taskThread = new Thread(taskThatFinishesEarlyOnInterruption());
        taskThread.start();

        Thread.sleep(1000);

        taskThread.interrupt();
        taskThread.join();
    }

    private static Runnable taskThatFinishesEarlyOnInterruption() {
        return () -> {
            for (int i = 0; i < 10; i++) {
                System.out.println(i);

                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    System.out.println("Interrupted");
                    Thread.currentThread().interrupt(); // Сохраняем статус прерывания
                }

                if (Thread.currentThread().isInterrupted()) {
                    System.out.println("Thread is exiting.");
                    break;
                }
            }
        };
    }
}
