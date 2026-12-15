
/*
Topic: Threads, Callable, Future and CompletableFuture

Scenario:
A food-court billing system has to do several jobs at the
same time: print tokens, calculate bills and send SMS.

Requirements:
1. Create a thread by extending Thread.
2. Create a thread using Runnable (lambda).
3. Use join() to wait for threads to finish.
4. Use ExecutorService with Callable to return a bill amount.
5. Read the result using Future.get().
6. Use CompletableFuture:
      supplyAsync -> thenApply -> thenAccept
7. Combine two CompletableFutures (thenCombine).
8. Handle an error with exceptionally().
9. Run many tasks and wait for all (allOf).

Concepts:
Thread, Runnable, Callable, ExecutorService, Future,
CompletableFuture.
*/

import java.util.*;
import java.util.concurrent.*;

class Threads_And_Future {

    // 1. Extending Thread
    static class TokenPrinter extends Thread {
        private int counter;

        TokenPrinter(int counter) {
            this.counter = counter;
        }

        @Override
        public void run() {
            for (int i = 1; i <= 3; i++) {
                System.out.println("   Counter " + counter + " -> Token " + i
                        + " [" + Thread.currentThread().getName() + "]");
            }
        }
    }

    static void sleep(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void main(String[] args) throws Exception {

        // 1, 2, 3
        System.out.println("1-3. Threads with join()");
        Thread t1 = new TokenPrinter(1);
        Thread t2 = new Thread(() -> System.out.println("   SMS sent [" + Thread.currentThread().getName() + "]"));
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("   Both threads finished");

        // 4, 5. ExecutorService + Callable + Future
        System.out.println("\n4-5. Callable and Future");
        ExecutorService pool = Executors.newFixedThreadPool(3);

        Callable<Double> billTask = () -> {
            sleep(300);
            double items = 2 * 120 + 1 * 80;
            return items + items * 0.05;       // 5% GST
        };

        Future<Double> future = pool.submit(billTask);
        System.out.println("   Bill is being calculated... done? " + future.isDone());
        System.out.println("   Bill amount: Rs." + future.get());
        System.out.println("   Done now? " + future.isDone());

        // 6. CompletableFuture chain
        System.out.println("\n6. CompletableFuture chain");
        CompletableFuture
            .supplyAsync(() -> 450.0, pool)
            .thenApply(amount -> amount - 50)          // coupon
            .thenAccept(finalAmt -> System.out.println("   Payable after coupon: Rs." + finalAmt))
            .join();

        // 7. thenCombine
        CompletableFuture<Double> foodBill = CompletableFuture.supplyAsync(() -> { sleep(200); return 320.0; }, pool);
        CompletableFuture<Double> drinksBill = CompletableFuture.supplyAsync(() -> { sleep(100); return 90.0; }, pool);
        double combined = foodBill.thenCombine(drinksBill, Double::sum).get();
        System.out.println("\n7. Food + Drinks = Rs." + combined);

        // 8. exceptionally
        CompletableFuture<String> payment = CompletableFuture
            .supplyAsync(() -> {
                if (true) {
                    throw new RuntimeException("UPI server down");
                }
                return "Paid";
            }, pool)
            .exceptionally(ex -> "Payment failed: " + ex.getCause().getMessage() + " -> use cash");
        System.out.println("\n8. " + payment.get());

        // 9. allOf
        List<CompletableFuture<String>> orders = new ArrayList<>();
        for (int i = 1; i <= 4; i++) {
            int orderNo = i;
            orders.add(CompletableFuture.supplyAsync(() -> {
                sleep(50 * orderNo);
                return "Order-" + orderNo + " ready";
            }, pool));
        }
        CompletableFuture.allOf(orders.toArray(new CompletableFuture[0])).join();
        System.out.println("\n9. All orders:");
        for (CompletableFuture<String> f : orders) {
            System.out.println("   " + f.get());
        }

        pool.shutdown();
        pool.awaitTermination(5, TimeUnit.SECONDS);
        System.out.println("\nPool shut down: " + pool.isShutdown());
    }
}
