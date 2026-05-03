package lock;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;


public class LiveLock {
    public static void demonstrateLivelock() {
        final Resource resource1 = new Resource("Resource1");
        final Resource resource2 = new Resource("Resource2");

        Thread t1 = new Thread(() -> lockResources(resource1, resource2, "Thread1"), "Thread1");
        Thread t2 = new Thread(() -> lockResources(resource2, resource1, "Thread2"), "Thread2");

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
        }
    }

    private static void lockResources(Resource r1, Resource r2, String threadName) {
        int attempts = 0;
        final int MAX_ATTEMPTS = 10;

        while (attempts < MAX_ATTEMPTS) {
            r1.getLock().lock();
            System.out.println(threadName + "  Захватил " + r1.getName());
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                break;
            }

            if (r2.getLock().tryLock()) {
                System.out.println(threadName + " Захватил " + r2.getName());
                r2.getLock().unlock();
                r1.getLock().unlock();
                return;
            } else {

                System.out.println(threadName + "не смог взять " + r2.getName());
                System.out.println(r1.getName() + " освобождается.");
                r1.getLock().unlock();
                attempts++;
                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    break;
                }
            }
        }
        System.out.println(threadName + "Превышен лимит попыток: " + MAX_ATTEMPTS);
    }

    static class Resource {
        private final String name;
        private final Lock lock = new ReentrantLock();

        public Resource(String name) {
            this.name = name;
        }

        public Lock getLock() {
            return lock;
        }

        public String getName() {
            return name;
        }
    }
}
