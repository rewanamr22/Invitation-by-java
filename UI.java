import javax.swing.*; import java.awt.*;
public class UI {
    public static JPanel header() { JPanel header=new JPanel(new BorderLayout()); header.setBackground(Style.SURFACE); ImageIcon icon=new ImageIcon("logo.png.png");
        if(icon.getIconWidth()>0)header.add(new JLabel(new ImageIcon(icon.getImage().getScaledInstance(140,90,Image.SCALE_SMOOTH))),BorderLayout.WEST);
        JPanel links=new JPanel(new FlowLayout(FlowLayout.RIGHT)); links.setOpaque(false);
        link(links,Language.t("Home","الرئيسية"),"home",false); link(links,Language.t("Events","الإيفنتات"),"events",false); link(links,Language.t("About","عنّا"),"about",false); link(links,Language.t("Contact","تواصل"),"contact",false);
        link(links,Language.t("Login","دخول"),"login",false); link(links,Language.t("Sign Up","تسجيل"),"register",true); link(links,Language.t("Dashboard","لوحة التحكم"),"dashboard",false); link(links,Language.t("Organizer","المنظم"),"organizer",false); if("admin".equals(Data.userType))link(links,"Admin","admin",false);
        JButton language=new JButton(Language.arabic?"EN":"عربي"); language.setBackground(Style.NAVY); language.setForeground(Color.WHITE); language.setFocusPainted(false); language.addActionListener(e->Language.toggle()); links.add(language); header.add(links,BorderLayout.CENTER); return header;
    }
    private static void link(JPanel p,String text,String page,boolean primary) { JButton b=new JButton(text); b.setBackground(primary?Style.PINK:Style.SURFACE); b.setForeground(primary?Color.WHITE:Style.NAVY); b.setFocusPainted(false); b.setBorder(BorderFactory.createEmptyBorder(8,12,8,12)); b.addActionListener(e->Main.go(page)); p.add(b); }
    public static JPanel browser() {
        JPanel bar=new JPanel(new FlowLayout(FlowLayout.LEFT)); bar.setBackground(Style.BG); JButton back=new JButton("\u2190"),forward=new JButton("\u2192"),reload=new JButton("\u21bb");
        for(JButton b:new JButton[]{back,forward,reload}){b.setBackground(Style.SURFACE);b.setForeground(Style.NAVY);b.setFocusPainted(false);}
        back.addActionListener(e->Main.goBack()); forward.addActionListener(e->Main.goForward()); reload.addActionListener(e->Main.rebuild()); bar.add(back); bar.add(forward); bar.add(reload); return bar;
    }
    public static JLabel footer() { JLabel footer=new JLabel("Tickore | Book • Manage • Enjoy",SwingConstants.CENTER); footer.setOpaque(true); footer.setBackground(Style.NAVY); footer.setForeground(Color.WHITE); return footer; }
}
