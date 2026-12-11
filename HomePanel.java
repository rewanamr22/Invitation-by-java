import javax.swing.*;import java.awt.*;
public class HomePanel extends JPanel{
public HomePanel(){setLayout(new BorderLayout());setBackground(Style.BG);
  JPanel p=new JPanel();p.setLayout(new BoxLayout(p,BoxLayout.Y_AXIS));p.setBorder(BorderFactory.createEmptyBorder(30,40,30,40));p.setBackground(Style.BG);
  JLabel title=Style.title("Discover Amazing Events");title.setAlignmentX(Component.CENTER_ALIGNMENT);title.setFont(new Font("Segoe UI",Font.BOLD,34));title.setForeground(Style.NAVY);p.add(title);
  p.add(Box.createVerticalStrut(18));
  JButton b=Style.pinkBtn("Explore");b.setAlignmentX(Component.CENTER_ALIGNMENT);b.setMaximumSize(new Dimension(220,44));b.addActionListener(e->Main.go("events"));p.add(b);
  p.add(Box.createVerticalStrut(22));
  JPanel g=new JPanel(new GridLayout(1,3,10,10));g.setOpaque(false);for(int i=0;i<Math.min(3,Data.events.size());i++)g.add(Style.eventCard(Data.events.get(i)));p.add(g);add(new JScrollPane(p),BorderLayout.CENTER);
 }
}
