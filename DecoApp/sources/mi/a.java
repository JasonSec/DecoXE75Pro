package mi;

import b7.b;
import java.sql.Timestamp;
import java.util.Calendar;
import java.util.Date;

public class a {
    public static Long a() {
        Calendar L = b.L();
        L.setTimeInMillis(System.currentTimeMillis());
        L.set(11, 12);
        return Long.valueOf(L.getTimeInMillis());
    }

    public static Long b() {
        Calendar L = b.L();
        L.setTimeInMillis(System.currentTimeMillis());
        L.set(11, 12);
        return Long.valueOf(b.I(L, 7 - b.T(new Date(L.getTimeInMillis()))).getTimeInMillis());
    }

    public static int c() {
        Calendar L = b.L();
        L.setTimeInMillis(System.currentTimeMillis());
        L.set(11, 12);
        return b.T(new Date(L.getTimeInMillis()));
    }

    public static Long d() {
        Calendar L = b.L();
        L.setTimeInMillis(System.currentTimeMillis());
        L.set(11, 12);
        return Long.valueOf(b.I(L, (-b.T(new Date(L.getTimeInMillis()))) + 1).getTimeInMillis());
    }

    public static Long e() {
        Calendar L = b.L();
        L.setTimeInMillis(System.currentTimeMillis());
        L.set(11, 12);
        return Long.valueOf(b.I(L, -1).getTimeInMillis());
    }

    private static Long f() {
        Calendar L = b.L();
        L.setTimeInMillis(System.currentTimeMillis());
        L.set(11, 12);
        return Long.valueOf(b.I(L, -b.T(new Date(L.getTimeInMillis()))).getTimeInMillis());
    }

    private static Long g() {
        Calendar L = b.L();
        L.setTimeInMillis(System.currentTimeMillis());
        L.set(11, 12);
        return Long.valueOf(b.I(L, (-b.T(new Date(L.getTimeInMillis()))) - 6).getTimeInMillis());
    }

    public static boolean h(String str, Long l10) {
        return "day".equals(str) && b.k0(new Timestamp(l10.longValue()), new Timestamp(a().longValue()));
    }

    public static boolean i(String str, Long l10, Long l11) {
        return "week".equals(str) && b.k0(new Timestamp(l10.longValue()), new Timestamp(d().longValue())) && b.k0(new Timestamp(l11.longValue()), new Timestamp(b().longValue()));
    }

    public static boolean j(String str, Long l10) {
        return "day".equals(str) && b.k0(new Timestamp(l10.longValue()), new Timestamp(e().longValue()));
    }

    public static boolean k(String str, Long l10, Long l11) {
        return "week".equals(str) && b.k0(new Timestamp(l10.longValue()), new Timestamp(g().longValue())) && b.k0(new Timestamp(l11.longValue()), new Timestamp(f().longValue()));
    }
}
