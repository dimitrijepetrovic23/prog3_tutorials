package labs5;

import util.Logger;

import java.util.LinkedList;

public class EventQueue {
    private final LinkedList<Event> queue = new LinkedList<>();

    public synchronized void add(Event event){
        queue.addLast(event);
    }

    public synchronized Event getIfType(EventType type){
        if(queue.isEmpty()) return null;

        if (queue.getFirst().type != type) return null;

        Event event = queue.removeFirst();
        Logger.debug("Popped " + event.type + " from the queue. Size: " + queue.size());
        return event;
    }
    public synchronized int size(){
        return queue.size();
    }
}
