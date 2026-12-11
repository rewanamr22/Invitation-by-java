import javax.swing.*;
import java.awt.*;
public class BookingsManagementPanel extends JPanel {
    public BookingsManagementPanel(){
        setLayout(new BorderLayout());setBorder(BorderFactory.createEmptyBorder(20,20,20,20));setBackground(Style.BG);
        Object[][] r=new Object[Data.tickets.size()][3];
        for(int i=0;i<r.length;i++){
            Ticket t=Data.tickets.get(i);
            r[i]=new Object[]{t.eventName,t.attendeeName,t.id};
        }
        add(Style.title("Bookings"),BorderLayout.NORTH);add(new JScrollPane(new JTable(r,new String[]{"Event","Attendee","Ticket"})));
    }
}
