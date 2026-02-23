package ru.concurrency.lock.reentrant;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class PubSubWithConditions<T> {
    private T data;
    private ReentrantLock lock = new ReentrantLock();
    private Condition dataCondition = lock.newCondition();
    private Condition noDataCondition = lock.newCondition();

    public void put(T dataParam) {
        if (dataParam == null) {
            throw new IllegalArgumentException("data must not be null");
        }
        lock.lock();
        try {
            while (data != null) {
                System.out.println("await put");
                noDataCondition.await();
            }
            data = dataParam;
            System.out.println("signal put");
            dataCondition.signal();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            System.out.println("unlock put ");
            lock.unlock();
        }
    }

    public T get() {
        lock.lock();
        try {
            while (data == null) {
                System.out.println("await get");
                dataCondition.await();
            }
            T returnData = data;
            data = null;
            System.out.println("signal get");
            noDataCondition.signal();
            return returnData;
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            System.out.println("unlock get ");
            lock.unlock();
        }
    }

    public static void main(String[] args) {
        PubSubWithConditions<String> pubSub = new PubSubWithConditions<>();

        new Thread(()-> {
            for (int i = 1; i <= 500; i++) {
                pubSub.put("String " + i);
            }
        }).start();

        new Thread(() -> {
            for (int i = 1; i <= 500; i++) {
                System.out.println("Get: " + pubSub.get());
            }
        }).start();
    }
}
