package ru.concurrency.lock.readwrite;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.StampedLock;

public class CounterOptimisticRead {

    public static void main(String[] args) {
        StampedLock sl = new StampedLock();

        try(ExecutorService executor = Executors.newFixedThreadPool(2)) {
            Runnable readOptimisticTask = () -> {
                long stamp = sl.tryOptimisticRead();
                try {
                    System.out.println("In optimistic lock " + sl.validate(stamp));
                    try {
                        TimeUnit.SECONDS.sleep(1);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    System.out.println("In optimistic lock after sleep " + sl.validate(stamp));
                } finally {
                    sl.unlock(stamp);
                }
            };

            Runnable writeTask = () -> {
                System.out.println("about to get write lock");
                try {
                    TimeUnit.SECONDS.sleep(1);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                long stamp = sl.writeLock();
                try {
                    System.out.println("Get write lock");
                } finally {
                    sl.unlock(stamp);
                    System.out.println("Relinquished write lock");
                }
            };

            executor.submit(writeTask);
            executor.submit(readOptimisticTask); // read optimistic lock
            executor.submit(writeTask);

            executor.shutdown();
        }
    }
}
