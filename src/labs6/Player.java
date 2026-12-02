package labs6;

import util.Logger;

import java.util.Random;

public class Player implements Runnable {

    private final Random r =  new Random();
    private final String name = "Player" + r.nextInt(100_000);

    private GameRoom game = null;
    private boolean connected = true;

    @Override
    public void run() {
        Thread.currentThread().setName(name);
        Logger.info("Connected...");

        while (connected) {

            if (shouldJoinGame()) {
                Logger.info("Joining game...");
                game = Lobby.join(this);
            }


            if (shouldDisconnect()) {
                if (game != null) {
                    game.leave(this);
                    game = null;
                }

                connected = false;
            }

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        Logger.warn("Disconnected...");
    }

    private boolean shouldJoinGame() {
        return game == null && r.nextFloat() < 0.5;
    }

    private boolean shouldDisconnect() {
        return r.nextFloat() < 0.1;
    }

}
