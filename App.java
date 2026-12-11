import javax.swing.*; import java.awt.*; import java.util.*; import java.util.function.Supplier;
public class App {
    public static JFrame frame; public static JPanel container,content; public static CardLayout cards; private static final Map<String,Supplier<JPanel>> pages=new LinkedHashMap<>();
    private static final java.util.List<String> history=new ArrayList<>(); private static int historyIndex=-1;
    public static void start() { Style.applyTheme();
        pages.put("home",HomePanel::new); pages.put("events",EventsPanel::new); pages.put("details",EventDetailsPanel::new); pages.put("about",AboutPanel::new); pages.put("contact",ContactPanel::new); pages.put("login",LoginPanel::new); pages.put("register",RegisterPanel::new); pages.put("welcome",WelcomePanel::new);
        pages.put("dashboard",AttendeeDashboard::new); pages.put("mybookings",MyBookingsPanel::new); pages.put("mytickets",MyTicketsPanel::new); pages.put("profile",MyProfilePanel::new); pages.put("organizer",OrganizerPanel::new); pages.put("create",CreatePanel::new); pages.put("manage",ManageEventsPanel::new); pages.put("bookingsmanage",BookingsManagementPanel::new); pages.put("admin",AdminDashboard::new); pages.put("booking",BookingPanel::new);
        frame=new JFrame("Tickore"); frame.setSize(1000,650); frame.setLocationRelativeTo(null); frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); refresh(); frame.setContentPane(container); frame.setVisible(true); go("home");
    }
    public static void refresh() { container=new JPanel(new BorderLayout()); container.setBackground(Style.BG); content=new JPanel(cards=new CardLayout()); pages.forEach((name,page)->content.add(page.get(),name)); JPanel top=new JPanel(new BorderLayout());
        top.add(UI.browser(),BorderLayout.NORTH); top.add(UI.header(),BorderLayout.CENTER); container.add(top,BorderLayout.NORTH); container.add(content,BorderLayout.CENTER); container.add(UI.footer(),BorderLayout.SOUTH); cards.show(content,Data.currentPage);
    }
    public static void rebuild() { refresh(); frame.setContentPane(container); frame.revalidate(); frame.repaint(); }
    public static void go(String page) { if(page.equals("createevent"))page="create"; if(!pages.containsKey(page))return; while(history.size()>historyIndex+1)history.remove(history.size()-1); if(historyIndex<0||!history.get(historyIndex).equals(page)){history.add(page);historyIndex=history.size()-1;} if(page.equals("details")||page.equals("booking"))rebuild(); Data.currentPage=page; cards.show(content,page); }
    public static void back() { if(historyIndex>0)go(history.get(--historyIndex)); } public static void forward() { if(historyIndex+1<history.size())go(history.get(++historyIndex)); }
}
