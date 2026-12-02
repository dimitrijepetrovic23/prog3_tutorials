package labs5;

import util.Logger;

public class ValidateConsumer extends Thread {
    private EventQueue queue;
    private Storage storage;

    public ValidateConsumer(EventQueue queue, Storage storage){
        this.queue = queue;
        this.storage = storage;
    }
    @Override
    public void run(){
        while(true){
            Event event = queue.getIfType(EventType.Validate);
            if (event == null) continue;
            if(!storage.exists(event.ticketId)){
                Logger.warn("Ticket not valid");
                continue;
            }
            Logger.warn("Ticket valid");
        }
    }
}
