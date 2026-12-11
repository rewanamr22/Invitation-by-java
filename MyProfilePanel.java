import javax.swing.*; import java.awt.*;
public class MyProfilePanel extends JPanel {
    public MyProfilePanel() {
        setLayout(new GridBagLayout()); setBackground(Style.BG);
        JTextField name=Style.field(Data.username), email=Style.field(Data.email), phone=Style.field(Data.phone);
        JButton update=Style.pinkBtn("Update"); update.setFont(new Font("Arial",Font.BOLD,16)); update.setAlignmentX(Component.CENTER_ALIGNMENT); update.setMaximumSize(new Dimension(180,48));
        update.addActionListener(e->{Data.username=name.getText();Data.email=email.getText();Data.phone=phone.getText();Main.rebuild();});
        JPanel form=new JPanel(); form.setLayout(new BoxLayout(form,BoxLayout.Y_AXIS)); form.setBackground(Style.SURFACE); form.setPreferredSize(new Dimension(460,430));
        form.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Style.BORDER),BorderFactory.createEmptyBorder(28,35,28,35)));
        JLabel title=Style.title("My Profile"); title.setFont(new Font("Segoe UI",Font.BOLD,32)); title.setForeground(Style.NAVY); title.setAlignmentX(Component.CENTER_ALIGNMENT);
        form.add(title); form.add(Box.createVerticalStrut(16)); addField(form,"Name",name); addField(form,"Email",email); addField(form,"Phone",phone); form.add(update); add(form);
    }
    private static void addField(JPanel form,String text,JTextField field) { JLabel l=new JLabel(text); l.setFont(new Font("Arial",Font.BOLD,17)); l.setForeground(Style.NAVY); l.setAlignmentX(Component.CENTER_ALIGNMENT); l.setMaximumSize(new Dimension(350,26)); l.setHorizontalAlignment(SwingConstants.LEFT); field.setFont(new Font("Arial",Font.PLAIN,17)); field.setPreferredSize(new Dimension(350,48)); field.setMaximumSize(new Dimension(350,48)); field.setAlignmentX(Component.CENTER_ALIGNMENT); form.add(l); form.add(field); form.add(Box.createVerticalStrut(12)); }
}
