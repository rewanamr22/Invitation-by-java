import javax.swing.*; import java.awt.*;
public class EventsPanel extends JPanel {
    public EventsPanel() {
        setLayout(new BorderLayout()); setBackground(Style.BG);
        JPanel box=new JPanel(new BorderLayout(0,18)); box.setBackground(Style.SURFACE);
        box.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Style.BORDER),BorderFactory.createEmptyBorder(24,28,28,28)));
        JLabel title=Style.title(Language.t("Explore Events","استكشف الإيفنتات")); title.setFont(new Font("Segoe UI",Font.BOLD,28)); title.setForeground(Style.NAVY); box.add(title,BorderLayout.NORTH);
        JPanel grid=new JPanel(new GridLayout(0,3,14,14)); grid.setBackground(Style.SURFACE);
        for(Event event:Data.events) grid.add(Style.eventCard(event));
        box.add(grid,BorderLayout.CENTER); JPanel page=new JPanel(new BorderLayout()); page.setBackground(Style.BG);
        page.setBorder(BorderFactory.createEmptyBorder(30,36,30,36)); page.add(box,BorderLayout.NORTH);
        JScrollPane scroll=new JScrollPane(page); scroll.setBorder(null); scroll.getViewport().setBackground(Style.BG); add(scroll,BorderLayout.CENTER);
    }
}
