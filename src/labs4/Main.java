package labs4;

import util.Logger;

import java.util.concurrent.atomic.AtomicLong;

public class Main {

    public static final int TIME_TO_COMPUTE = 10000;
    public static final int THREADS = Runtime.getRuntime().availableProcessors() - 1;

    public static void main(String[] args) throws InterruptedException {
        Logger.info("Calculating PI");

        Gui gui = new Gui();

        long startTime = System.currentTimeMillis();

        AtomicLong hits = new AtomicLong();
        AtomicLong total = new AtomicLong();


        Thread[] threads = new Thread[THREADS];
        for (int i = 0; i < THREADS; i++) {
            threads[i] = new Thread(new DartThrowTask(gui, startTime, hits, total));
        }

        for (int i = 0; i < THREADS; i++) {
            threads[i].start();
        }

        for (int i = 0; i < THREADS; i++) {
            threads[i].join();
        }


        double pi = (hits.get() * 4.) / total.get();

        Logger.info("Darts thrown: " + String.format("%,d", total.get()));
        Logger.info("Done. PI: " + pi);
    }

}
