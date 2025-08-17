package org.example;

public class Deadlock {
    public static void main(String[] args) {
        final Object lock1 = new Object();
        final Object lock2 = new Object();


        Thread thread1 = new Thread(() -> {
            synchronized(lock1) {
                System.out.println("Thread 1 has captured lock1");
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {}
                synchronized(lock2) {
                    System.out.println("Thread 1 has captured lock2");
                }
            }
        });


        Thread thread2 = new Thread(() -> {
            synchronized(lock2) {
                System.out.println("Thread 2 has captured lock2");
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {}
                synchronized(lock1) {
                    System.out.println("Thread 2 has captured lock1");
                }
            }
        });

        thread1.start();
        thread2.start();
    }
}



