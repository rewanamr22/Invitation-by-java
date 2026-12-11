import javax.swing.*;
import java.awt.*;
public class MyBookingsPanel extends JPanel {
    public MyBookingsPanel() {
        setLayout(new BorderLayout()); setBorder(BorderFactory.createEmptyBorder(20,20,20,20)); setBackground(Style.BG);
        Object[][] r = new Object[Data.tickets.size()][3];
        for(int i=0;i<r.length;i++) r[i]=new Object[]{Data.tickets.get(i).eventName,Data.tickets.get(i).date,"Confirmed"};
        add(Style.title("My Bookings"),BorderLayout.NORTH); add(new JScrollPane(new JTable(r,new String[]{"Event","Date","Status"})));
    }
}
