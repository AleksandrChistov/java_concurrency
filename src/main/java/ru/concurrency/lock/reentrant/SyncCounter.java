package ru.concurrency.lock.reentrant;

public class SyncCounter {
    private int count;

    public SyncCounter(int count) {
        this.count = count;
    }

    public boolean dec() {
        synchronized (this) {
            if (count > 0) {
                count--;
                return true;
            }
        }
        return false;
    }
}
