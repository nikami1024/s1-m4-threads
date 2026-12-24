import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println();
            System.out.println("Choose your destiny:");
            System.out.println("-- 1 — DeadLock");
            System.out.println("-- 2 — LiveLock");
            System.out.println("-- 3 — Synchronized");
            System.out.println("-- 0 — Exit");
            System.out.print("Enter value: ");

            String input = scanner.nextLine().trim();

            switch (input) {
                case "1":
                    System.out.println("===== DeadLock Threads Demonstration =====");
                    DeadLockThreads.run();
                    break;
                case "2":
                    System.out.println("===== LiveLock Threads Demonstration =====");
                    LiveLockThreads.run();
                    break;
                case "3":
                    System.out.println("===== Synchronized Threads Demonstration =====");
                    SynchronizedThreads.run();
                    break;
                case "0":
                    System.out.println("===== Exit =====");
                    scanner.close();
                    return;
                default:
                    System.out.println("Incorrect value. Please try again.");
            }
        }
    }
}