package org.apache.commons.net.imap;

import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.commons.net.MalformedServerReplyException;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final int f95019a = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final int f95020b = 1;

    /* renamed from: c  reason: collision with root package name */
    public static final int f95021c = 2;

    /* renamed from: d  reason: collision with root package name */
    public static final int f95022d = 3;

    /* renamed from: e  reason: collision with root package name */
    public static final int f95023e = 3;

    /* renamed from: f  reason: collision with root package name */
    private static final String f95024f = "OK";

    /* renamed from: g  reason: collision with root package name */
    private static final String f95025g = "NO";

    /* renamed from: h  reason: collision with root package name */
    private static final String f95026h = "BAD";

    /* renamed from: i  reason: collision with root package name */
    private static final String f95027i = "* ";

    /* renamed from: j  reason: collision with root package name */
    private static final String f95028j = "+";

    /* renamed from: k  reason: collision with root package name */
    private static final String f95029k = "^\\w+ (\\S+).*";

    /* renamed from: l  reason: collision with root package name */
    private static final Pattern f95030l = Pattern.compile(f95029k);

    /* renamed from: m  reason: collision with root package name */
    private static final String f95031m = "^\\* (\\S+).*";

    /* renamed from: n  reason: collision with root package name */
    private static final Pattern f95032n = Pattern.compile(f95031m);

    /* renamed from: o  reason: collision with root package name */
    private static final Pattern f95033o = Pattern.compile("\\{(\\d+)\\}$");

    private a() {
    }

    public static int a(String str) throws IOException {
        return b(str, f95030l);
    }

    private static int b(String str, Pattern pattern) throws IOException {
        if (e(str)) {
            return 3;
        }
        Matcher matcher = pattern.matcher(str);
        if (matcher.matches()) {
            String group = matcher.group(1);
            if (group.equals(f95024f)) {
                return 0;
            }
            if (group.equals(f95026h)) {
                return 2;
            }
            if (group.equals(f95025g)) {
                return 1;
            }
        }
        throw new MalformedServerReplyException("Received unexpected IMAP protocol response from server: '" + str + "'.");
    }

    public static int c(String str) throws IOException {
        return b(str, f95032n);
    }

    public static boolean d(int i10) {
        return i10 == 3;
    }

    public static boolean e(String str) {
        return str.startsWith("+");
    }

    public static boolean f(int i10) {
        return i10 == 0;
    }

    public static boolean g(String str) {
        return str.startsWith(f95027i);
    }

    public static int h(String str) {
        Matcher matcher = f95033o.matcher(str);
        if (matcher.find()) {
            return Integer.parseInt(matcher.group(1));
        }
        return -1;
    }
}
