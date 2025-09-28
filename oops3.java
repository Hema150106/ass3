package ass3;

import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class TaskTracker {
    public static void main(String[] args) throws InterruptedException {
        AtomicInteger active = new AtomicInteger(), queued = new AtomicInteger(), done = new AtomicInteger();
        ExecutorService pool = Executors.newFixedThreadPool(3);

        for (int i = 1; i <= 10; i++) {
            queued.incrementAndGet();
            final int id = i;
            pool.submit(() -> {
                queued.decrementAndGet(); active.incrementAndGet();
                System.out.printf("Task %d started | A:%d Q:%d D:%d%n", id, active.get(), queued.get(), done.get());
                try { Thread.sleep(1000); } catch (InterruptedException e) {}
                active.decrementAndGet(); done.incrementAndGet();
                System.out.printf("Task %d done    | A:%d Q:%d D:%d%n", id, active.get(), queued.get(), done.get());
            });
        }

        pool.shutdown(); pool.awaitTermination(30, TimeUnit.SECONDS);
        System.out.printf("All done        | A:%d Q:%d D:%d%n", active.get(), queued.get(), done.get());
    }
}
