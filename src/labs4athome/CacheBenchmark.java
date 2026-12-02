package labs4athome;

import util.Logger;

import java.util.concurrent.atomic.AtomicLong;

public class CacheBenchmark {
    private static final long ITERATIONS = 100_000_000L;
    private static final int THREADS = Runtime.getRuntime().availableProcessors() - 1;

    public static void main(String[] args) throws InterruptedException {
        Logger.info("Starting benchmark with " + THREADS + " worker threads...");

        runTest("Test 1: Shared Atomic Inside Loop (Cache Bouncing)", false);

        runTest("Test 2: Thread-Local accumulation (No Contetion)", true);
    }

    private static void runTest(String name, boolean useLocal) throws InterruptedException {
        AtomicLong sharedTotal = new AtomicLong(0);
        long startTime = System.currentTimeMillis();

        Thread[] threads = new Thread[THREADS];

        for (int i = 0; i < THREADS; i++) {
            threads[i] = new Thread(() -> {
               long localTotal = 0;

                for (long j = 0; j < ITERATIONS; j++) {
                    if(j % 2 == 0){
                        if (useLocal){
                            localTotal++;
                        } else {
                            sharedTotal.incrementAndGet();
                        }
                    }
                }
                if(useLocal) {
                    sharedTotal.addAndGet(localTotal);
                }
            });
            }
        for (Thread t : threads) {
            t.start();
        }
        for (Thread t : threads){
            t.join();
        }
        long duration = System.currentTimeMillis() - startTime;
        Logger.info(name);
        Logger.info("Final Count: " + String.format("%,d", sharedTotal.get()));
        Logger.info("Time Taken:  " + duration + " ms\n");
    }
}
