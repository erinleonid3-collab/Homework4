package lock;

public class DeadLock {
    public static void demonstrateDeadlock() {
        final Object lockA = new Object();
        final Object lockB = new Object();

        Thread thread1 = new Thread(() -> {
            synchronized (lockA) {
                System.out.println("Thread1 захватил lockA");

                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                }

                System.out.println("Thread1 ожидает lockB");
                synchronized (lockB) {
                    System.out.println("Thread-1 захватил lockB");
                }
            }
        }, "Thread1");

        Thread thread2 = new Thread(() -> {
            synchronized (lockB) {
                System.out.println("Thread22 захватил lockB");

                try {
                    Thread.sleep(100);
                } catch (InterruptedException ignored) {
                }

                System.out.println("[Thread2 ожидает lockA");
                synchronized (lockA) {
                    System.out.println("Thread2 Захватил lockA");
                }
            }
        }, "Thread2");

        thread1.start();
        thread2.start();

        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
        }

        System.out.println("Deadlock возник, программа не может завершиться");
    }
}
