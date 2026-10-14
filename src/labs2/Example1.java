package labs2;

import util.Logger;

public class Example1 {
    public static void main(String[] args){
        Logger.info("Example 1");

        Thread t = new Worker();
        t.start();

        try {
            t.join();
        } catch (InterruptedException e) {
            Logger.error(e.getMessage());
        }

        Logger.info("Done");
    }
}
