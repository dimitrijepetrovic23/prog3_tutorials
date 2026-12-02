package labs5;

import util.Logger;

public class Main {
    public static void main(String[] args) throws InterruptedException{
        Logger.info("Producer consumer architecture");
        long start = System.currentTimeMillis();
        EventQueue queue = new EventQueue();
        Storage storage = new Storage();

        Producer producer = new Producer(queue, 1000);
        producer.start();

        CreateConsumer cc = new CreateConsumer(queue,storage);
        ValidateConsumer vc = new ValidateConsumer(queue,storage);
        UseConsumer uc = new UseConsumer(queue,storage);

        cc.start();
        vc.start();
        uc.start();

        producer.join();

        while(queue.size() > 0){}

        long end = System.currentTimeMillis();
        Logger.info("time: " + (end - start) + "ms");

        cc.join();
        vc.join();
        uc.join();

        Logger.debug("Queue size: " + queue.size());
    }
}
