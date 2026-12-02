package labs5;

import java.util.Random;

public class Producer extends Thread{

    private EventQueue queue;
    private int eventsToProduce;
    public Producer(EventQueue queue, int eventsToProduce){
        this.queue = queue;
        this.eventsToProduce = eventsToProduce;
    }

    @Override
    public void run(){
        Random r = new Random();
        for (int i = 0; i < eventsToProduce; i++) {
            int randomId = r.nextInt(100);

            EventType[] possibleEventTypes = EventType.values();
            int randomIndex = r.nextInt(possibleEventTypes.length);
            EventType randomType = possibleEventTypes[randomIndex];

            queue.add(new Event(randomId, randomType));;
        }

    }
}
