import javax.swing.*;
import java.awt.*;
public class MyTicketsPanel extends JPanel {
    public MyTicketsPanel() {
        setLayout(new BorderLayout()); setBackground(Style.BG);
        JPanel p = new JPanel(); p.setLayout(new BoxLayout(p,BoxLayout.Y_AXIS)); p.setBackground(Style.BG);
        p.setBorder(BorderFactory.createEmptyBorder(20,20,20,20)); p.add(Style.title("My Tickets"));
        if(Data.tickets.isEmpty()) p.add(new JLabel("No tickets yet."));
        for(Ticket t:Data.tickets) { JPanel c=Style.card(); c.setLayout(new BorderLayout());
            c.add(new JLabel("<html><b>"+t.eventName+"</b><br>"+t.date+"<br>Ticket ID: "+t.id+"</html>"),BorderLayout.CENTER);
            JLabel status=new JLabel("Valid");status.setForeground(new Color(6,95,70));c.add(status,BorderLayout.EAST);
            p.add(c); p.add(Box.createVerticalStrut(8)); }
        add(new JScrollPane(p));
    }
}
