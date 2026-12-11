import java.util.*;
public class Data {
    public static ArrayList<Event> events = new ArrayList<>();
    public static ArrayList<Ticket> tickets = new ArrayList<>();
    public static Event selected;
    public static String userType="visitor", username="Guest", email="guest@gmail.com", phone="-", gender="Female", currentPage="home";
    static {
        events.add(new Event("Tech Summit 2026","Dec 20, 2026","10:00 AM","Conference Hall","Tech","Free",0,"techne.jpg.png","Tech Egypt"));
        events.add(new Event("AI Workshop","Dec 20, 2026","12:00 PM","Cairo","Workshop","Paid",150,"elgouna.jpg.png","AI Academy"));
        events.add(new Event("Career Fair","Dec 15, 2026","9:00 AM","Cairo","Career","Free",0,"egyps.jpg.png","Career Egypt"));
        events.add(new Event("Cairo Music Festival","Dec 20, 2026","7:00 PM","Cairo","Concert","Paid",250,"jazz.jpg.png","Cairo Events"));
        events.add(new Event("Food Festival","Dec 20, 2026","4:00 PM","Cairo","Festival","Paid",100,"food-festival.jpg.png","Taste Egypt"));
        events.add(new Event("Football Match","Dec 20, 2026","6:00 PM","Cairo","Sports","Paid",300,"football-match.jpg.png","Egypt Sports"));
        tickets.add(new Ticket("Tech Summit 2026","Dec 20, 2026","TK12345","Rewan Amr"));
        tickets.add(new Ticket("Career Fair","Dec 15, 2026","TK12346","Rewan Amr"));
    }
}