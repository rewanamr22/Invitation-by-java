public class Ticket {
    public final String eventName;
    public final String date;
    public final String id;
    public final String attendeeName;

    public Ticket(String eventName, String date, String id, String attendeeName) {
        this.eventName = eventName;
        this.date = date;
        this.id = id;
        this.attendeeName = attendeeName;
    }
}
