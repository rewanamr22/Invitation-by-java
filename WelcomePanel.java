import javax.swing.*; import java.awt.*;
public class WelcomePanel extends JPanel {
 public WelcomePanel(){setLayout(new GridBagLayout());setBackground(Style.BG);
  JPanel p=new JPanel();p.setLayout(new BoxLayout(p,BoxLayout.Y_AXIS));p.setBackground(Style.SURFACE);p.setBorder(BorderFactory.createEmptyBorder(15,25,15,25));
  p.add(Style.title("Welcome, "+Data.username));JButton b=Style.pinkBtn("Dashboard");b.addActionListener(e->Main.go("dashboard"));p.add(b);add(p);
 }
}
