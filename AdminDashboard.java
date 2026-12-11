import javax.swing.*;import java.awt.*;
public class AdminDashboard extends JPanel{
 public AdminDashboard(){setLayout(new BorderLayout());setBackground(Style.BG);
  JPanel p=new JPanel();p.setLayout(new BoxLayout(p,BoxLayout.Y_AXIS));p.setBackground(Style.BG);p.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
  p.add(Style.title("Tickore - Admin Panel"));p.add(new JLabel("Logged in: "+Data.username));p.add(new JLabel("Events: "+Data.events.size()+" | Tickets: "+Data.tickets.size()));
  JButton manage=Style.pinkBtn("Manage Events");manage.addActionListener(e->Main.go("manage"));
  JButton add=Style.pinkBtn("Add Event");add.addActionListener(e->Main.go("create"));
  p.add(Box.createVerticalStrut(12));p.add(manage);p.add(Box.createVerticalStrut(8));p.add(add);add(p);
 }
}
