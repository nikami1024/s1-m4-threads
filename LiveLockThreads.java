import java.util.concurrent.atomic.AtomicBoolean;

public class LiveLockThreads {

    private static final AtomicBoolean flag = new AtomicBoolean(false);

    public static void run() {

        Thread thread1 = new Thread(() -> {
            while (true) {
                flag.set(true);

                if (flag.get()) {
                    flag.set(false);
                    System.out.println("Thread 1 gives way");
                    sleep();
                    Thread.yield();
                    continue;
                }

                System.out.print("1");
                return;
            }
        });

        Thread thread2 = new Thread(() -> {
            while (true) {
                flag.set(true);

                if (flag.get()) {
                    flag.set(false);
                    System.out.println("Thread 2 gives way");
                    sleep();
                    Thread.yield();
                    continue;
                }

                System.out.print("2");
                return;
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

        System.out.println("LiveLock Thread Demonstration: program completed");
    }

    private static void sleep() {
        try {
            Thread.sleep((long) 100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}