import javax.swing.*;import java.awt.*;
public class CreatePanel extends JPanel {
 public CreatePanel(){
  setLayout(new GridBagLayout());setBackground(Style.BG);if(!"admin".equals(Data.userType)){add(new JLabel("Admin only"));return;}
  JTextField[] f={Style.field(""),Style.field("Dec 20"),Style.field("10:00"),Style.field("Cairo"),Style.field(Data.username),Style.field("0")};String[] labels={"Name","Date","Time","Location","Organizer","Price"};
  JPanel form=Style.form("Create Event"),grid=new JPanel(new GridLayout(0,2,12,8));grid.setOpaque(false);
  for(int i=0;i<f.length;i++)grid.add(fieldBlock(labels[i],f[i]));
  form.add(grid);JButton create=Style.pinkBtn("Create");create.setAlignmentX(Component.CENTER_ALIGNMENT);create.addActionListener(e->create(f));
  form.add(Box.createVerticalStrut(12));form.add(create);form.setPreferredSize(new Dimension(560,360));add(form);
 }
 private JPanel fieldBlock(String text,JTextField field){JPanel p=new JPanel(new BorderLayout(0,3));p.setOpaque(false);p.add(new JLabel(text,SwingConstants.CENTER),BorderLayout.NORTH);p.add(field,BorderLayout.CENTER);return p;}
 private void create(JTextField[] f){
  if(f[0].getText().isBlank()){JOptionPane.showMessageDialog(this,"Enter event name.");return;}
  try{int p=Integer.parseInt(f[5].getText());if(p<0){JOptionPane.showMessageDialog(this,"Price cannot be negative.");return;}
   Data.events.add(new Event(f[0].getText(),f[1].getText(),f[2].getText(),f[3].getText(),"Event",p==0?"Free":"Paid",p,"techne.jpg.png",f[4].getText()));Main.rebuild();Main.go("manage");
  }catch(NumberFormatException e){JOptionPane.showMessageDialog(this,"Price must be a number.");}
 }
}
