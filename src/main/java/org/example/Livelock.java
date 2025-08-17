package org.example;

public class Livelock {
    private static final Object lockA = new Object();
    private static final Object lockB = new Object();
    public static void main(String[] args) throws InterruptedException {

        Thread threadA = new Thread(() -> {
            synchronized (lockA) {
                System.out.println("Thread A acquired lockA");
                try {
                    while (tryAcquireLock(lockB)) {
                        System.out.println("Thread A trying to acquire lockB");
                    }
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        Thread threadB = new Thread(() -> {
            synchronized (lockB) {
                System.out.println("Thread B acquired lockB");
                try {
                    while (tryAcquireLock(lockA)) {
                        System.out.println("Thread B trying to acquire lockA");
                    }
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        threadA.start();
        threadB.start();
    }

    private static boolean tryAcquireLock(Object lock) throws InterruptedException {
        if (lock.equals(lockA)) {
            synchronized (lockB) {
                return true;
            }
        } else {
            synchronized (lockA) {
                return true;
            }
        }
    }
}