package labs6;

import util.Logger;

import java.util.ArrayList;
import java.util.Random;

public class GameRoom implements Runnable {

    private final Random r = new Random();
    private final String name = "GameRoom" + r.nextInt(100_000);
    private final ArrayList<Player> players = new ArrayList<Player>();

    public synchronized void join(Player player) {
        players.add(player);
    }

    public synchronized void leave(Player player) {
        players.remove(player);
    }

    public synchronized int getPlayerCount() {
        return players.size();
    }


    @Override
    public void run() {
        Thread.currentThread().setName(name);
        Logger.info("Starting...");


        while (getPlayerCount() > 0) {
            Logger.debug(getPlayerCount() + " players playing...");

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        Logger.warn("All players left. Server stopped.");
    }
}
