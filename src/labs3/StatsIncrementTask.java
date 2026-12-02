package labs3;

import util.Logger;

public class StatsIncrementTask implements Runnable{

    private Statistics stats;
    private StatSelector selector;

    public StatsIncrementTask(Statistics stats, StatSelector selector){
        this.stats = stats;
        this.selector = selector;
    }
    public enum StatSelector{
        Damage,
        Gold
    }
    @Override
    public void run() {
        Logger.debug("Incrementing " + selector + "...");
        if(selector == StatSelector.Damage){
            for (int i = 0; i < 1_000_000; i++) {
                stats.incrementDamage();
            }
        }
        if(selector == StatSelector.Gold){
            for (int i = 0; i < 1_000_000; i++) {
                stats.incrementGold();
            }
        }
        Logger.debug("Done");
    }
}
