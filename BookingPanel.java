import javax.swing.*;import java.awt.*;
public class BookingPanel extends JPanel {
 public BookingPanel(){
  setLayout(new GridBagLayout());setBackground(Style.BG);
  JTextField name=Style.field(Data.username),email=Style.field(Data.email);JSpinner quantity=new JSpinner(new SpinnerNumberModel(1,1,10,1));
  JPanel form=Style.form("Booking");Style.fields(form,new JComponent[]{name,email,quantity},new String[]{"Name","Email","Quantity"});
  JButton confirm=Style.pinkBtn("Confirm");confirm.addActionListener(e->confirm(name,email,quantity));form.add(confirm);add(form);
 }
 private void confirm(JTextField name,JTextField email,JSpinner quantity){
  if(email.getText().isBlank())return;Event event=Data.selected;
  for(int i=0;i<(Integer)quantity.getValue();i++)Data.tickets.add(new Ticket(event==null?"Ticket":event.name,event==null?"":event.date,"TK"+(int)(10000+Math.random()*90000),name.getText()));
  Main.go("mytickets");
 }
}
