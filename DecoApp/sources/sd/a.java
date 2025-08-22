package sd;

import java.util.Locale;

public class a {
    private a() {
    }

    public static String a() {
        return d().getCountry();
    }

    public static String b() {
        return d().getLanguage();
    }

    public static String c() {
        return e(d());
    }

    public static Locale d() {
        return Locale.getDefault();
    }

    public static String e(Locale locale) {
        String language = locale.getLanguage();
        String country = locale.getCountry();
        return language + "-r" + country;
    }

    public static boolean f(Locale locale, Locale locale2) {
        return (locale.getCountry().length() == 0 || locale2.getCountry().length() == 0) ? locale.getLanguage().equals(locale2.getLanguage()) : locale.equals(locale2);
    }
}
