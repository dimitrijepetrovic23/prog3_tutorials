package labs5;

import util.Logger;

public class UseConsumer extends Thread{
    private EventQueue queue;
    private Storage storage;

    public UseConsumer(EventQueue queue, Storage storage){
        this.queue = queue;
        this.storage = storage;
    }
    @Override
    public void run(){
        while(true){
            Event event = queue.getIfType(EventType.Use);
            if (event == null) continue;
            if(!storage.exists(event.ticketId)){
                Logger.warn("Ticket does not exist");
                continue;
            }

            storage.remove(event.ticketId);
            Logger.debug("Ticket used");
        }
    }
}
