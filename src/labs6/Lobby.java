package labs6;

import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Lobby {

    private static GameRoom nextGame =  new GameRoom();

    private static ExecutorService gameThreadPool = Executors.newFixedThreadPool(30);

    private static CyclicBarrier barrier = new CyclicBarrier(4, () -> {
        gameThreadPool.submit(nextGame);
        nextGame = new GameRoom();
    });

    public static GameRoom join(Player player) {
        GameRoom roomToJoin = nextGame;
        roomToJoin.join(player);

        try {
            barrier.await();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return roomToJoin;
    }

}
