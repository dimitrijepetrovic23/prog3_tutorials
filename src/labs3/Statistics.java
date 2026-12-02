package labs3;

import util.Logger;

public class Statistics {

    private int gold = 0;
    private int damage = 0;
    private Object lock1 = new Object();
    private Object lock2 = new Object();

    public void incrementDamage(){
        synchronized (lock1) {
            damage++;
        }
    }
    public void incrementGold(){
        synchronized (lock2) {
            gold++;
        }
    }
    public void printStats(){
        Logger.info("Gold: " + gold + " | Damage: " + damage);
    }
}
