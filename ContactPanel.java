import javax.swing.*; import java.awt.*;
public class ContactPanel extends JPanel {
 public ContactPanel(){
  setLayout(new GridBagLayout());setBackground(Style.BG);
  JTextField n=Style.field(""),e=Style.field("");JTextArea m=new JTextArea(3,20);
  JButton s=Style.pinkBtn("Send");s.addActionListener(x->JOptionPane.showMessageDialog(this,n.getText().isBlank()||e.getText().isBlank()?"Enter name and email":"Message sent"));
  JPanel p=new JPanel();p.setLayout(new BoxLayout(p,BoxLayout.Y_AXIS));p.setBackground(Style.SURFACE);p.setBorder(BorderFactory.createEmptyBorder(15,25,15,25));
  p.add(Style.title("Contact"));p.add(new JLabel("Name"));p.add(n);p.add(new JLabel("Email"));p.add(e);p.add(new JLabel("Message"));p.add(m);p.add(s);add(p);
 }
}
