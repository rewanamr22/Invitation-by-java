import javax.swing.*;import java.awt.*;
public class OrganizerPanel extends JPanel{
 public OrganizerPanel(){setLayout(new BorderLayout());setBackground(Style.BG);
  JPanel side=new JPanel();side.setLayout(new BoxLayout(side,BoxLayout.Y_AXIS));side.setBackground(Style.NAVY);side.setPreferredSize(new Dimension(170,0));
  JButton manage=new JButton("Manage Events"),create=new JButton("Create Event");
  manage.setBackground(Style.NAVY);manage.setForeground(Color.WHITE);create.setBackground(Style.NAVY);create.setForeground(Color.WHITE);
  manage.addActionListener(e->Main.go("manage"));create.addActionListener(e->Main.go("create"));side.add(manage);side.add(create);
  JPanel p=new JPanel();p.setLayout(new BoxLayout(p,BoxLayout.Y_AXIS));p.setBackground(Style.BG);p.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
  p.add(Style.title("Organizer Dashboard"));p.add(new JLabel("Events: "+Data.events.size()+" | Bookings: "+Data.tickets.size()));
  if(!Data.events.isEmpty())p.add(Style.eventCard(Data.events.get(0)));
  add(side,BorderLayout.WEST);add(p,BorderLayout.CENTER);
 }
}
