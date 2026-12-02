package labs3;

import util.Logger;

public class Example2 {
    public static void main(String[] args) throws InterruptedException {
        Logger.info("Example 2");

        incrementOne();
        incrementBoth();
        incrementSingle();

        Logger.info("Done");
    }
    public static void incrementOne() throws InterruptedException{
        Logger.info("Incrementing one resource... ");
        long start = System.currentTimeMillis();
        Statistics stats = new Statistics();

        Thread t1 = new Thread(new StatsIncrementTask(stats, StatsIncrementTask.StatSelector.Damage));
        Thread t2 = new Thread(new StatsIncrementTask(stats, StatsIncrementTask.StatSelector.Damage));
        Thread t3 = new Thread(new StatsIncrementTask(stats, StatsIncrementTask.StatSelector.Damage));
        Thread t4 = new Thread(new StatsIncrementTask(stats, StatsIncrementTask.StatSelector.Damage));
        Thread t5 = new Thread(new StatsIncrementTask(stats, StatsIncrementTask.StatSelector.Damage));
        Thread t6 = new Thread(new StatsIncrementTask(stats, StatsIncrementTask.StatSelector.Damage));

        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();
        t6.start();

        t1.join();
        t2.join();
        t3.join();
        t4.join();
        t5.join();
        t6.join();

        stats.printStats();

        long end = System.currentTimeMillis();

        Logger.warn("Done in :" + (end - start) + "ms");
    }
    public static void incrementBoth() throws InterruptedException{
        Logger.info("Incrementing both resources... ");
        long start = System.currentTimeMillis();
        Statistics stats = new Statistics();

        Thread t1 = new Thread(new StatsIncrementTask(stats, StatsIncrementTask.StatSelector.Damage));
        Thread t2 = new Thread(new StatsIncrementTask(stats, StatsIncrementTask.StatSelector.Damage));
        Thread t3 = new Thread(new StatsIncrementTask(stats, StatsIncrementTask.StatSelector.Damage));
        Thread t4 = new Thread(new StatsIncrementTask(stats, StatsIncrementTask.StatSelector.Gold));
        Thread t5 = new Thread(new StatsIncrementTask(stats, StatsIncrementTask.StatSelector.Gold));
        Thread t6 = new Thread(new StatsIncrementTask(stats, StatsIncrementTask.StatSelector.Gold));

        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();
        t6.start();

        t1.join();
        t2.join();
        t3.join();
        t4.join();
        t5.join();
        t6.join();

        stats.printStats();

        long end = System.currentTimeMillis();

        Logger.warn("Done in :" + (end - start) + "ms");
    }
    public static void incrementSingle(){
        long start = System.currentTimeMillis();
        int damage = 0;
        for (int i = 0; i < 6_000_000; i++) {
            damage++;
        }
        Logger.warn("Done in " + (System.currentTimeMillis() - start) + "ms");
    }
}
