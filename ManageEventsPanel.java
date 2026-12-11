import javax.swing.*;import java.awt.*;
public class ManageEventsPanel extends JPanel {
 public ManageEventsPanel(){
  setLayout(new BorderLayout());setBackground(Style.BG);setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
  Object[][] r=new Object[Data.events.size()][2];for(int i=0;i<r.length;i++)r[i]=new Object[]{Data.events.get(i).name,Data.events.get(i).date};
  JTable t=new JTable(r,new String[]{"Event","Date"});add(Style.title("Manage Events"),BorderLayout.NORTH);add(new JScrollPane(t),BorderLayout.CENTER);
  if("admin".equals(Data.userType)){JButton add=Style.pinkBtn("Add"),del=Style.pinkBtn("Delete");JPanel actions=new JPanel();
   add.addActionListener(e->Main.go("create"));del.addActionListener(e->{int i=t.getSelectedRow();if(i>=0){Data.events.remove(i);Main.rebuild();}});
   actions.add(add);actions.add(del);add(actions,BorderLayout.SOUTH);}
 }
}
