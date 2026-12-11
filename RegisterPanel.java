import javax.swing.*;import java.awt.*;
public class RegisterPanel extends JPanel {
 public RegisterPanel(){
  setLayout(new GridBagLayout());setBackground(Style.BG);
  JTextField[] f={Style.field(""),Style.field(""),Style.field("")};JPasswordField pass=new JPasswordField();
  JComboBox<String> gender=new JComboBox<>(new String[]{"Female","Male"});
  JPanel form=Style.form("Create Account");Style.fields(form,new JComponent[]{f[0],f[1],f[2],pass,gender},new String[]{"Name","Email","Phone","Password","Gender"});
  JButton register=Style.pinkBtn("Sign Up");register.setAlignmentX(Component.CENTER_ALIGNMENT);
  register.setMaximumSize(new Dimension(300,42));register.addActionListener(e->register(f,pass,gender));form.add(register);add(form);
 }
 private void register(JTextField[] f,JPasswordField pass,JComboBox<String> gender){
  if(f[0].getText().isBlank()||f[1].getText().isBlank()||pass.getPassword().length==0)return;
  Data.username=f[0].getText().trim();Data.email=f[1].getText().trim();Data.phone=f[2].getText().isBlank()?"-":f[2].getText().trim();
  Data.gender=gender.getSelectedItem().toString();Data.userType="attendee";Main.rebuild();Main.go("welcome");
 }
}
