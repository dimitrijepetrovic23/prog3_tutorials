package labs6;

import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {

    public static ExecutorService playerThreadPool = Executors.newCachedThreadPool();

    public static void main(String[] args) throws InterruptedException {

        Scanner scanner = new Scanner(System.in);
        while (true) {
            scanner.nextLine();
            playerThreadPool.execute(new Player());
        }

    }
}
