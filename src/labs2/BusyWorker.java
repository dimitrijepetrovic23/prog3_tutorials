package labs2;

import util.Logger;

public class BusyWorker extends Thread{
    public volatile boolean shouldWork = true;
    @Override
    public void run(){
        Thread.currentThread().setName("Worker");
        Logger.info("Starting work");



        while(shouldWork){
            //do something
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            Logger.debug("Should work: " + shouldWork);
        }



        Logger.info("Done");
    }
}
