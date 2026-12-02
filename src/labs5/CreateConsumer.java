package labs5;

import util.Logger;

public class CreateConsumer extends Thread {
    private EventQueue queue;
    private Storage storage;

    public CreateConsumer(EventQueue queue, Storage storage){
        this.queue = queue;
        this.storage = storage;
    }
    @Override
    public void run(){
        while(true){
            Event event = queue.getIfType(EventType.Create);
            if (event == null) continue;
            if(storage.exists(event.ticketId)){
                Logger.warn("Ticket already exists");
            }
            storage.insert(event.ticketId);
            Logger.debug("Ticket created");
        }
    }
}
