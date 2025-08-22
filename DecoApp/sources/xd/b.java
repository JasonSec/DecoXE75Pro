package xd;

import java.io.UnsupportedEncodingException;
import java.util.regex.Pattern;

public class b {
    private b() {
    }

    public static boolean a(CharSequence charSequence, CharSequence charSequence2) {
        int length;
        if (charSequence == charSequence2) {
            return true;
        }
        if (charSequence == null || charSequence2 == null || (length = charSequence.length()) != charSequence2.length()) {
            return false;
        }
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            return charSequence.equals(charSequence2);
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (charSequence.charAt(i10) != charSequence2.charAt(i10)) {
                return false;
            }
        }
        return true;
    }

    public static boolean b(String str) {
        for (int i10 = 1; i10 <= str.length() - 1; i10++) {
            if (str.charAt(i10 - 1) == str.charAt(i10)) {
                return true;
            }
        }
        return false;
    }

    public static String c(String str) {
        return (str == null || str.length() <= 0) ? "" : str.replaceAll(":", "-").toUpperCase();
    }

    public static long d(String str) {
        return e(str, "UTF-8");
    }

    public static long e(String str, String str2) {
        int i10;
        if (str == null || str.isEmpty()) {
            return 0;
        }
        try {
            i10 = str.getBytes(str2).length;
        } catch (UnsupportedEncodingException unused) {
            i10 = str.length();
        }
        return (long) i10;
    }

    public static String f(String str) {
        return str != null ? str.contains("@") ? str.split("@")[0] : str : "";
    }

    public static boolean g(String str) {
        if (!i(str) && Pattern.compile("^[\\x21-\\x7e]{8,32}$").matcher(str).matches()) {
            return Pattern.compile("(?!^[0-9]+$)(?!^[A-Z]+$)(?!^[a-z]+$)(?!^[^A-Za-z0-9]+$)^.{8,32}$").matcher(str).matches();
        }
        return false;
    }

    public static boolean h(String str) {
        return str != null && str.matches("^[a-zA-Z0-9.!#$%&'*+/=?^_`{|}~\\-]+@[a-zA-Z0-9\\-]+(\\.[a-zA-Z0-9\\-]+)+$") && str.length() <= 64;
    }

    public static boolean i(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }

    public static boolean j(String str) {
        return str != null && str.matches("^[0-9a-fA-F]+$");
    }

    public static boolean k(String str) {
        if (i(str)) {
            return true;
        }
        return Pattern.compile("^[\\x21-\\x7e]+$").matcher(str).matches();
    }

    public static boolean l(String str) {
        return str != null && str.matches("[\\x21-\\x7E]{6,32}");
    }

    public static boolean m(String str) {
        return str != null && str.matches("^[a-zA-Z\\d]\\S*$");
    }

    public static boolean n(String str) {
        if (!i(str) && Pattern.compile("^[\\x21-\\x7e]{10,32}$").matcher(str).matches()) {
            return Pattern.compile("(?!^[0-9]+$)(?!^[A-Z]+$)(?!^[a-z]+$)(?!^[^A-Za-z0-9]+$)^.{10,32}$").matcher(str).matches();
        }
        return false;
    }

    public static boolean o(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return Pattern.compile("^[\\x21-\\x7e]+$").matcher(str).matches();
    }
}
