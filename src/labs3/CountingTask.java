package labs3;

import util.Logger;

import java.util.concurrent.atomic.AtomicInteger;


public class CountingTask implements Runnable{
    private AtomicInteger counter;

    public CountingTask(AtomicInteger count){
        this.counter = count;
    }

    @Override
    public void run() {
        Logger.debug("Incrementing...");

        for (int i = 0; i < 1_000_000; i++) {
            counter.getAndIncrement();
        }
        Logger.debug("Done");
    }
}
