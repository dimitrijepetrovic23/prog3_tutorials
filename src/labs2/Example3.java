package labs2;

import util.Logger;

import java.util.Scanner;

public class Example3 {
    public static void main(String[] args) {
        Logger.info("Example 3");

        BusyWorker worker = new BusyWorker();
        worker.start();

        Logger.warn("Press [enter] to stop worker");
        new Scanner(System.in).nextLine();
        worker.shouldWork = false;
        Logger.debug("Should work: " + worker.shouldWork);


        try {
            worker.join(); // Without this the main finishes and the worker is alive forever
        } catch (InterruptedException e) {
            Logger.error(e.getMessage());
        }


        Logger.info("Done");
    }
}
