import javax.swing.*;
import java.awt.*;
public class AttendeeDashboard extends JPanel {
    public AttendeeDashboard() {
        setLayout(new BorderLayout());setBackground(Style.BG);
        JPanel side=new JPanel();side.setLayout(new BoxLayout(side,BoxLayout.Y_AXIS));side.setBackground(Style.NAVY);
        String[] names={"Bookings","Tickets","Profile","Logout"};String[] pages={"mybookings","mytickets","profile","home"};
        for(int i=0;i<names.length;i++){JButton b=new JButton(names[i]);b.setForeground(Color.WHITE);b.setBackground(Style.NAVY);String p=pages[i];b.addActionListener(e->Main.go(p));side.add(b);}
        JPanel main=new JPanel();main.setLayout(new BoxLayout(main,BoxLayout.Y_AXIS));main.setBackground(Style.BG);
        main.add(Style.title("Welcome, "+Data.username));main.add(new JLabel("Bookings: "+Data.tickets.size()+" | Points: 5"));
        if(!Data.events.isEmpty())main.add(Style.eventCard(Data.events.get(0)));
        add(side,BorderLayout.WEST);add(main,BorderLayout.CENTER);
    }
}
