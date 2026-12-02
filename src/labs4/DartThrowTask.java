package labs4;

import util.Logger;

import java.awt.*;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

public class DartThrowTask implements Runnable {

    private long startTime;
    private Gui gui;
    private AtomicLong hits;
    private AtomicLong total;

    public DartThrowTask(Gui gui, long startTime, AtomicLong hits, AtomicLong total) {
        this.gui = gui;
        this.startTime = startTime;
        this.hits = hits;
        this.total = total;
    }

    @Override
    public void run() {
        Logger.debug("Throwing darts...");
        long localHits = 0;
        long localTotal = 0;

        Random r = new Random();
        while (System.currentTimeMillis() < startTime + Main.TIME_TO_COMPUTE) {

            //System.out.print(".");

            float randomX = r.nextFloat() * 2 - 1;
            float randomY = r.nextFloat() * 2 - 1;

            //Color color = Color.BLACK;

            double xs = Math.pow(randomX, 2);
            double ys = Math.pow(randomY, 2);

            double distance = xs + ys;

            if (distance <= 1) {
                //color = Color.CYAN;
                localHits++;
            }

            //gui.drawPoint(randomX, randomY, color);
            localTotal++;
        }

        hits.addAndGet(localHits);
        total.addAndGet(localTotal);
        Logger.debug("Darts thrown: " + localTotal);
    }
}
