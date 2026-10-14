package labs2;

import util.Logger;

public class Task implements Runnable{
    @Override
    public void run() {
        Thread.currentThread().setName("Worker");
        Logger.debug("Hello");
    }
}
