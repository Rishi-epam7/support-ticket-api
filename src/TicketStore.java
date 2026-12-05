import java.util.ArrayList;

public class TicketStore {
    private long nextId = 1;
    private final ArrayList<Ticket> tickets = new ArrayList<>();

    public synchronized Ticket create(String title) {
        Ticket ticket = new Ticket(nextId, title, "OPEN");
        tickets.add(ticket);
        nextId = nextId + 1;
        return ticket;
    }
}