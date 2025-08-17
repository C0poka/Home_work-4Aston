package org.example;

public class AlternatingThreads {
    private volatile int turn = 1;

    public static void main(String[] args) {
        AlternatingThreads instance = new AlternatingThreads();

        Thread t1 = new Thread(() -> {
            while (true) {
                synchronized(instance) {
                    while (instance.turn != 1) {
                        try {
                            instance.wait();
                        } catch (InterruptedException ignored) {}
                    }
                    System.out.print("1 ");
                    instance.turn = 2;
                    instance.notifyAll();
                }
            }
        });


        Thread t2 = new Thread(() -> {
            while (true) {
                synchronized(instance) {
                    while (instance.turn != 2) {
                        try {
                            instance.wait();
                        } catch (InterruptedException ignored) {}
                    }
                    System.out.print("2 ");
                    instance.turn = 1;
                    instance.notifyAll();
                }
            }
        });

        t1.start();
        t2.start();
    }
}

