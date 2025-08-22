package org.jsoup.internal;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.tpm5.component.more.wan.b;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Stack;

public final class c {

    /* renamed from: a  reason: collision with root package name */
    static final String[] f102967a = {"", MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, "  ", "   ", "    ", "     ", "      ", "       ", "        ", "         ", "          ", "           ", "            ", "             ", "              ", "               ", "                ", "                 ", "                  ", "                   ", "                    "};

    /* renamed from: b  reason: collision with root package name */
    private static final Stack<StringBuilder> f102968b = new Stack<>();

    /* renamed from: c  reason: collision with root package name */
    private static final int f102969c = 8192;

    /* renamed from: d  reason: collision with root package name */
    private static final int f102970d = 8;

    public static void a(StringBuilder sb2, String str, boolean z10) {
        int length = str.length();
        int i10 = 0;
        boolean z11 = false;
        boolean z12 = false;
        while (i10 < length) {
            int codePointAt = str.codePointAt(i10);
            if (e(codePointAt)) {
                if ((!z10 || z11) && !z12) {
                    sb2.append(' ');
                    z12 = true;
                }
            } else if (!g(codePointAt)) {
                sb2.appendCodePoint(codePointAt);
                z12 = false;
                z11 = true;
            }
            i10 += Character.charCount(codePointAt);
        }
    }

    public static StringBuilder b() {
        StringBuilder sb2;
        Stack<StringBuilder> stack = f102968b;
        synchronized (stack) {
            sb2 = stack.empty() ? new StringBuilder(8192) : stack.pop();
        }
        return sb2;
    }

    public static boolean c(String str, String... strArr) {
        for (String equals : strArr) {
            if (equals.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean d(String str, String[] strArr) {
        return Arrays.binarySearch(strArr, str) >= 0;
    }

    public static boolean e(int i10) {
        return i10 == 32 || i10 == 9 || i10 == 10 || i10 == 12 || i10 == 13 || i10 == 160;
    }

    public static boolean f(String str) {
        if (!(str == null || str.length() == 0)) {
            int length = str.length();
            for (int i10 = 0; i10 < length; i10++) {
                if (!i(str.codePointAt(i10))) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean g(int i10) {
        return Character.getType(i10) == 16 && (i10 == 8203 || i10 == 8204 || i10 == 8205 || i10 == 173);
    }

    public static boolean h(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (!Character.isDigit(str.codePointAt(i10))) {
                return false;
            }
        }
        return true;
    }

    public static boolean i(int i10) {
        return i10 == 32 || i10 == 9 || i10 == 10 || i10 == 12 || i10 == 13;
    }

    public static String j(Collection collection, String str) {
        return k(collection.iterator(), str);
    }

    public static String k(Iterator it2, String str) {
        if (!it2.hasNext()) {
            return "";
        }
        String obj = it2.next().toString();
        if (!it2.hasNext()) {
            return obj;
        }
        StringBuilder b10 = b();
        b10.append(obj);
        while (it2.hasNext()) {
            b10.append(str);
            b10.append(it2.next());
        }
        return o(b10);
    }

    public static String l(String[] strArr, String str) {
        return j(Arrays.asList(strArr), str);
    }

    public static String m(String str) {
        StringBuilder b10 = b();
        a(b10, str, false);
        return o(b10);
    }

    public static String n(int i10) {
        if (i10 >= 0) {
            String[] strArr = f102967a;
            if (i10 < strArr.length) {
                return strArr[i10];
            }
            char[] cArr = new char[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                cArr[i11] = ' ';
            }
            return String.valueOf(cArr);
        }
        throw new IllegalArgumentException("width must be > 0");
    }

    public static String o(StringBuilder sb2) {
        org.jsoup.helper.c.j(sb2);
        String sb3 = sb2.toString();
        if (sb2.length() > 8192) {
            sb2 = new StringBuilder(8192);
        } else {
            sb2.delete(0, sb2.length());
        }
        Stack<StringBuilder> stack = f102968b;
        synchronized (stack) {
            stack.push(sb2);
            while (true) {
                Stack<StringBuilder> stack2 = f102968b;
                if (stack2.size() > 8) {
                    stack2.pop();
                }
            }
        }
        return sb3;
    }

    public static String p(String str, String str2) {
        try {
            try {
                return q(new URL(str), str2).toExternalForm();
            } catch (MalformedURLException unused) {
                return "";
            }
        } catch (MalformedURLException unused2) {
            return new URL(str2).toExternalForm();
        }
    }

    public static URL q(URL url, String str) throws MalformedURLException {
        if (str.startsWith("?")) {
            str = url.getPath() + str;
        }
        if (str.indexOf(46) == 0 && url.getFile().indexOf(47) != 0) {
            url = new URL(url.getProtocol(), url.getHost(), url.getPort(), b.K + url.getFile());
        }
        return new URL(url, str);
    }
}
