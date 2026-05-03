package AlteratingOutput;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class AlteratingOutput {

    private static final Lock lock = new ReentrantLock();
    private static final Condition condition = lock.newCondition();
    private static volatile boolean turnOne = true;

    public static void startAlternatingPrint() {
        Thread thread1 = new Thread(() -> {
            while (true) {
                lock.lock();
                try {
                    while (!turnOne) {
                        condition.await();
                    }
                    System.out.println("1");
                    Thread.sleep(500);
                    turnOne = false;
                    condition.signal(); //
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                } finally {
                    lock.unlock();
                }
            }
        }, "Thread1");

        Thread thread2 = new Thread(() -> {
            while (true) {
                lock.lock();
                try {
                    while (turnOne) {
                        condition.await();
                    }
                    System.out.println("2");
                    Thread.sleep(500);
                    turnOne = true;
                    condition.signal();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                } finally {
                    lock.unlock();
                }
            }
        }, "Thread2");

        thread1.start();
        thread2.start();

    }
}
