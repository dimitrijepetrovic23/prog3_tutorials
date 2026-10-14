package labs2;


import util.Logger;

public class Example2 {
    public static void main(String[] args) {
        Logger.info("Example 2");
        Thread t = new Thread(new Task());
        t.start();

        try {
            t.join();
        } catch (InterruptedException e) {
            Logger.error(e.getMessage());
        }

        Logger.info("Done");
    }
}
