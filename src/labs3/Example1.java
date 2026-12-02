package labs3;

import util.Logger;

import java.util.concurrent.atomic.AtomicInteger;

public class Example1 {
    public static void main(String[] args) throws InterruptedException {
        Logger.info("Example 1");

        AtomicInteger counter = new AtomicInteger();

        Thread t1 = new Thread(new CountingTask(counter));
        Thread t2 = new Thread(new CountingTask(counter));
        Thread t3 = new Thread(new CountingTask(counter));

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();

        Logger.info("Count at the end: " + counter.get());


        Logger.info("Done");
    }
}
