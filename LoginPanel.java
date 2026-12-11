import javax.swing.*;import java.awt.*; public class LoginPanel extends JPanel{
 public LoginPanel(){
  setLayout(new GridBagLayout());setBackground(Style.BG);
  JTextField email=Style.field("");JPasswordField pass=new JPasswordField();
  pass.setMaximumSize(new Dimension(Integer.MAX_VALUE,40));
  JComboBox<String> role=new JComboBox<>(new String[]{"Attendee","Organizer"});
  JPanel form=Style.form("Welcome Back");Style.fields(form,new JComponent[]{email,pass,role},new String[]{"Email","Password","Role"});
  JButton login=Style.pinkBtn("Login");login.setAlignmentX(Component.CENTER_ALIGNMENT);
  login.setMaximumSize(new Dimension(220,40));
  login.addActionListener(e->login(email,pass,role));form.add(login);add(form);
 }
 private void login(JTextField email,JPasswordField pass,JComboBox<String> role){
  String p=new String(pass.getPassword());if(email.getText().isBlank()||p.isBlank())return;Data.email=email.getText().trim();
  if(Data.email.equalsIgnoreCase("Tikore55@gmail.com")&&p.equals("1234")){Data.userType="admin";Data.username="Admin";}
  else{Data.userType=role.getSelectedItem().toString().toLowerCase();if(Data.username.equals("Guest"))Data.username=Data.email.split("@")[0];}
  Main.rebuild();Main.go(Data.userType.equals("admin")?"admin":Data.userType.equals("organizer")?"organizer":"dashboard");
 }
}
