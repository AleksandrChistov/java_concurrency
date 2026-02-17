package ru.concurrency.syncronized;

public class IndependentCounters {
    private long count1 = 0;
    private long count2 = 0;

    private final Object lock1 = new Object();
    private final Object lock2 = new Object();

    public void inc1() {
        synchronized (lock1) {
            count1++;
        }
    }

    public void inc2() {
        synchronized (lock2) {
            count2++;
        }
    }

    public long getCount1() {
        return count1;
    }

    public long getCount2() {
        return count2;
    }
}
