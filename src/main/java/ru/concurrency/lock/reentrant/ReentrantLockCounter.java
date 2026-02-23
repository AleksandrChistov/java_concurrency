package ru.concurrency.lock.reentrant;

import java.util.concurrent.locks.ReentrantLock;

public class ReentrantLockCounter {
    private int count;
    private ReentrantLock lock = new ReentrantLock();

    public ReentrantLockCounter(int count) {
        this.count = count;
    }

    public boolean dec() {
        // same as synchronized(object)
        lock.lock();
        try {
            if (count > 0) {
                count--;
                return true;
            }
            return false;
        } finally {
            // have to unlock explicitly
            lock.unlock();
        }
    }
}
