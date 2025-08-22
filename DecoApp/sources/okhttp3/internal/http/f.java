package okhttp3.internal.http;

import kl.c;

public final class f {
    private f() {
    }

    public static boolean a(String str) {
        return str.equals("POST") || str.equals("PATCH") || str.equals("PUT") || str.equals(c.f87122e) || str.equals("MOVE");
    }

    public static boolean b(String str) {
        return !str.equals("GET") && !str.equals(c.f87119b);
    }

    public static boolean c(String str) {
        return !str.equals("PROPFIND");
    }

    public static boolean d(String str) {
        return str.equals("PROPFIND");
    }

    public static boolean e(String str) {
        return str.equals("POST") || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("REPORT");
    }
}
