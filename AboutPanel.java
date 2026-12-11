import javax.swing.*;
import java.awt.*;
public class AboutPanel extends JPanel {
    public AboutPanel() {
        setLayout(new BorderLayout()); setBackground(Style.BG);
        JPanel page=new JPanel();
        page.setLayout(new BoxLayout(page,BoxLayout.Y_AXIS));page.setBorder(BorderFactory.createEmptyBorder(30,45,30,45));page.setBackground(Style.BG);
        page.add(Style.title("About Tickore"));page.add(new JLabel("Discover • Book • Enjoy"));
        JPanel cards=new JPanel(new GridLayout(1,3,15,15));cards.setOpaque(false);
        String[][] values={{"Mission","Simple booking"},{"Vision","Trusted platform"},{"Values","Trust and community"}};
        for(String[] v:values){JPanel c=new JPanel();c.setLayout(new BoxLayout(c,BoxLayout.Y_AXIS));c.setBackground(Style.SURFACE);c.setBorder(BorderFactory.createEmptyBorder(18,18,18,18));c.add(new JLabel(v[0]));c.add(new JLabel(v[1]));cards.add(c);}
        page.add(cards);
        JButton explore=Style.pinkBtn("Explore Events");explore.addActionListener(e->Main.go("events"));page.add(explore);add(page,BorderLayout.CENTER);
    }
}
