package labs5;

public class Event {

    public final int ticketId;
    public final EventType type;

    public Event(int ticketId, EventType type){
        this.ticketId = ticketId;
        this.type = type;
    }

}
