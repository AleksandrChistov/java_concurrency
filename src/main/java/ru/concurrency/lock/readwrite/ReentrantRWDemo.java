package ru.concurrency.lock.readwrite;

import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

// Осторожно! Поток писателя может попасть в голодание при большом количестве потоков читателей,
// а применение для него опции справедливости значительно уменьшит пропускную способность.
public class ReentrantRWDemo {
    private final Map<String, String> m = new TreeMap<>();
    private final ReadWriteLock rwl = new ReentrantReadWriteLock();

    // может работать в нескольких читающих потоков одновременно
    public String get(String key) {
        System.out.println("Get waiting to acquire lock");
        rwl.readLock().lock();
        System.out.println("Get acquired lock");
        try {
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return m.get(key);
        }
        finally {
            rwl.readLock().unlock();
            System.out.println("Get released lock");
        }
    }

    // может писать только один поток в одно время
    public String put(String key, String value) {
        System.out.println("Put waiting to acquire lock");
        rwl.writeLock().lock();
        System.out.println("Put acquired lock");
        try {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return m.put(key, value);
        }
        finally {
            rwl.writeLock().unlock();
            System.out.println("Put released lock");
        }
    }

    public void display(){
        m.entrySet().forEach(System.out::println);
    }

    public static void main(String... args) {
        ReentrantRWDemo rwDemo = new ReentrantRWDemo();
        rwDemo.put("1", "One");
        rwDemo.put("2", "Two");
        rwDemo.put("3", "Three");

        Thread rThread1 = new Thread(() -> System.out.println("Value - " + rwDemo.get("1")));
        Thread rThread2 = new Thread(() -> System.out.println("Value - " + rwDemo.get("1")));
        Thread wThread = new Thread(() -> rwDemo.put("4", "Four"));
        rThread1.start();
        wThread.start();
        rThread2.start();

        try {
            rThread1.join();
            rThread2.join();
            wThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        rwDemo.display();
    }
}
