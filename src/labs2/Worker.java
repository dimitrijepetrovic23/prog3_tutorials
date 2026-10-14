package labs2;

import util.Logger;

public class Worker extends Thread{

    @Override
    public void run(){
        Thread.currentThread().setName("Worker");
        Logger.debug("Hello");
    }
}
