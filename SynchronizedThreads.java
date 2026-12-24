public class SynchronizedThreads {

    private static final Object monitor = new Object();

    // true — for Thread 1 turn
    // false — for Thread 2 turn
    private static boolean firstTurn = true;

    public static void run() {

        Thread thread1 = new Thread(() -> {
            while (true) {
                synchronized (monitor) {
                    while (!firstTurn) {
                        try {
                            monitor.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                            return;
                        }
                    }

                    System.out.print("1");

                    firstTurn = false;
                    monitor.notifyAll();
                }
            }
        });

        Thread thread2 = new Thread(() -> {
            while (true) {
                synchronized (monitor) {
                    while (firstTurn) {
                        try {
                            monitor.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                            return;
                        }
                    }

                    System.out.print("2");

                    firstTurn = true;
                    monitor.notifyAll();
                }
            }
        });

        thread1.start();
        thread2.start();

        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Synchronized Thread Demonstration: program completed");
    }
}