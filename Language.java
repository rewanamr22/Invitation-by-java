public class Language {
    public static boolean arabic = false;

    public static String t(String en, String ar) {
        return arabic ? ar : en;
    }

    public static void toggle() {
        arabic = !arabic;
        Main.rebuild();
    }
}
