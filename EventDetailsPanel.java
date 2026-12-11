import javax.swing.*; import java.awt.*;
public class EventDetailsPanel extends JPanel {
    public EventDetailsPanel() {
        setLayout(new GridBagLayout()); setBackground(Style.BG); Event event=Data.selected;
        if(event==null){add(new JLabel("Choose an event"));return;}
        JPanel card=new JPanel(new BorderLayout()); card.setBackground(Style.SURFACE); card.setBorder(BorderFactory.createLineBorder(Style.BORDER)); card.add(Style.image(event.imageFile,800,195),BorderLayout.NORTH);
        JPanel body=new JPanel(); body.setLayout(new BoxLayout(body,BoxLayout.Y_AXIS)); body.setBackground(Style.SURFACE); body.setBorder(BorderFactory.createEmptyBorder(18,28,20,28));
        JLabel title=Style.title(event.name); title.setFont(new Font("Segoe UI",Font.BOLD,30)); title.setForeground(Style.NAVY); title.setAlignmentX(Component.CENTER_ALIGNMENT); body.add(title); body.add(Box.createVerticalStrut(14));
        JPanel details=new JPanel(new GridLayout(0,2,10,10)); details.setBackground(Style.SURFACE);
        details.add(detail("Date: "+event.date)); details.add(detail("Time: "+event.time)); details.add(detail("Place: "+event.location)); details.add(detail("Organizer: "+event.organizer)); details.add(detail("Category: "+event.category)); details.add(detail(event.price==0?"Ticket: Free":"Ticket: "+event.price+" EGP")); body.add(details); body.add(Box.createVerticalStrut(16));
        JButton book=Style.pinkBtn(Language.t("Book Ticket","احجز تذكرة")); book.setFont(new Font("Arial",Font.BOLD,16)); book.setAlignmentX(Component.CENTER_ALIGNMENT); book.setMaximumSize(new Dimension(240,46)); book.addActionListener(e->{Main.bookingEventName=event.name;Main.go("booking");}); body.add(book);
        card.add(body,BorderLayout.CENTER); add(card);
    }
    private static JLabel detail(String text) { JLabel l=new JLabel(text); l.setOpaque(true); l.setBackground(Style.TEAL); l.setForeground(Style.NAVY); l.setFont(new Font("Arial",Font.BOLD,15)); l.setBorder(BorderFactory.createEmptyBorder(10,12,10,12)); return l; }
}
