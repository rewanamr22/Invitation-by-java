import javax.swing.SwingUtilities;

public class Main {
    public static String bookingEventName = "Tech Summit 2026";

    public static void main(String[] args) {
        SwingUtilities.invokeLater(App::start);
    }

    public static void go(String page) { App.go(page); }
    public static void rebuild() { App.rebuild(); }
    public static void goBack() { App.back(); }
    public static void goForward() { App.forward(); }
}
