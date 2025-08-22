package vd;

import java.io.UnsupportedEncodingException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.regex.Pattern;

public class b {
    private b() {
    }

    public static int a(String str) {
        if (str == null || str.length() == 0) {
            return 0;
        }
        String[] split = str.split("\\.");
        int i10 = 0;
        int i11 = 0;
        while (i10 < split.length && i10 < 4) {
            int parseInt = Integer.parseInt(split[i10]);
            if (parseInt > 255) {
                return 0;
            }
            i11 |= (parseInt & 255) << (24 - (i10 * 8));
            i10++;
        }
        return i11;
    }

    public static String b(int i10) {
        return ((i10 >> 24) & 255) + com.alibaba.android.arouter.utils.b.f17338h + ((i10 >> 16) & 255) + com.alibaba.android.arouter.utils.b.f17338h + ((i10 >> 8) & 255) + com.alibaba.android.arouter.utils.b.f17338h + (i10 & 255);
    }

    public static boolean c(String str, String str2, String str3) {
        int a10 = a(str3);
        return (a(str) & a10) == (a(str2) & a10);
    }

    public static boolean d(String str, String str2) {
        try {
            if (j(str)) {
                if (str2.length() != 0) {
                    int a10 = a(str);
                    int i10 = ~a(str2);
                    int i11 = a10 & i10;
                    return (i11 == 0 || i11 == i10) ? false : true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static boolean e(String str) {
        if (!j(str) || r(str)) {
            return false;
        }
        try {
            byte b10 = InetAddress.getByName(str).getAddress()[0] & 255;
            return (b10 == Byte.MAX_VALUE || b10 == 224 || b10 == 255 || b10 == 0) ? false : true;
        } catch (UnknownHostException unused) {
            return false;
        }
    }

    public static boolean f(String str) {
        return str != null && str.matches("[a-zA-Z\\d\\-.]+");
    }

    public static boolean g(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return Pattern.compile("([a-zA-Z0-9]+[-a-zA-Z0-9]*\\.)+[a-zA-Z0-9]+").matcher(str).matches();
    }

    public static boolean h(String str) {
        return str != null && str.matches("[0-9.]+");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
        r2 = r2 & -16777216;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean i(java.lang.String r2) {
        /*
            int r2 = a(r2)
            r0 = -536870912(0xffffffffe0000000, float:-3.6893488E19)
            r1 = r2 & r0
            if (r1 == r0) goto L_0x0015
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r2 = r2 & r0
            r0 = 2130706432(0x7f000000, float:1.7014118E38)
            if (r2 == r0) goto L_0x0015
            if (r2 == 0) goto L_0x0015
            r2 = 1
            goto L_0x0016
        L_0x0015:
            r2 = 0
        L_0x0016:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vd.b.i(java.lang.String):boolean");
    }

    public static boolean j(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return Pattern.compile("(25[0-5]|2[0-4][0-9]|1[0-9][0-9]|[1-9]?[0-9])\\.(25[0-5]|2[0-4][0-9]|1[0-9][0-9]|[1-9]?[0-9])\\.(25[0-5]|2[0-4][0-9]|1[0-9][0-9]|[1-9]?[0-9])\\.(25[0-5]|2[0-4][0-9]|1[0-9][0-9]|[1-9]?[0-9])").matcher(str).matches();
    }

    public static boolean k(String str) {
        return l(str) && str.matches("[23]+.*") && !str.matches(".*::$") && !str.matches(".*/[0-9].*$");
    }

    public static boolean l(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return Pattern.compile("^((([0-9A-Fa-f]{1,4}:){7}[0-9A-Fa-f]{1,4})|(([0-9A-Fa-f]{1,4}:){1,7}:)|(([0-9A-Fa-f]{1,4}:){6}:[0-9A-Fa-f]{1,4})|(([0-9A-Fa-f]{1,4}:){5}(:[0-9A-Fa-f]{1,4}){1,2})|(([0-9A-Fa-f]{1,4}:){4}(:[0-9A-Fa-f]{1,4}){1,3})|(([0-9A-Fa-f]{1,4}:){3}(:[0-9A-Fa-f]{1,4}){1,4})|(([0-9A-Fa-f]{1,4}:){2}(:[0-9A-Fa-f]{1,4}){1,5})|([0-9A-Fa-f]{1,4}:(:[0-9A-Fa-f]{1,4}){1,6})|(:(:[0-9A-Fa-f]{1,4}){1,7})|(([0-9A-Fa-f]{1,4}:){6}(\\\\d|[1-9]\\\\d|1\\\\d{2}|2[0-4]\\\\d|25[0-5])(\\\\.(\\\\d|[1-9]\\\\d|1\\\\d{2}|2[0-4]\\\\d|25[0-5])){3})|(([0-9A-Fa-f]{1,4}:){5}:(\\\\d|[1-9]\\\\d|1\\\\d{2}|2[0-4]\\\\d|25[0-5])(\\\\.(\\\\d|[1-9]\\\\d|1\\\\d{2}|2[0-4]\\\\d|25[0-5])){3})|(([0-9A-Fa-f]{1,4}:){4}(:[0-9A-Fa-f]{1,4}){0,1}:(\\\\d|[1-9]\\\\d|1\\\\d{2}|2[0-4]\\\\d|25[0-5])(\\\\.(\\\\d|[1-9]\\\\d|1\\\\d{2}|2[0-4]\\\\d|25[0-5])){3})|(([0-9A-Fa-f]{1,4}:){3}(:[0-9A-Fa-f]{1,4}){0,2}:(\\\\d|[1-9]\\\\d|1\\\\d{2}|2[0-4]\\\\d|25[0-5])(\\\\.(\\\\d|[1-9]\\\\d|1\\\\d{2}|2[0-4]\\\\d|25[0-5])){3})|(([0-9A-Fa-f]{1,4}:){2}(:[0-9A-Fa-f]{1,4}){0,3}:(\\\\d|[1-9]\\\\d|1\\\\d{2}|2[0-4]\\\\d|25[0-5])(\\\\.(\\\\d|[1-9]\\\\d|1\\\\d{2}|2[0-4]\\\\d|25[0-5])){3})|([0-9A-Fa-f]{1,4}:(:[0-9A-Fa-f]{1,4}){0,4}:(\\\\d|[1-9]\\\\d|1\\\\d{2}|2[0-4]\\\\d|25[0-5])(\\\\.(\\\\d|[1-9]\\\\d|1\\\\d{2}|2[0-4]\\\\d|25[0-5])){3})|(:(:[0-9A-Fa-f]{1,4}){0,5}:(\\\\d|[1-9]\\\\d|1\\\\d{2}|2[0-4]\\\\d|25[0-5])(\\\\.(\\\\d|[1-9]\\\\d|1\\\\d{2}|2[0-4]\\\\d|25[0-5])){3}))$").matcher(str).matches();
    }

    public static boolean m(String str) {
        int a10 = a(str);
        if (a10 >= a("10.0.0.1") && a10 <= a("10.255.255.255")) {
            return true;
        }
        if (a10 < a("172.16.0.1") || a10 > a("172.31.255.255")) {
            return a10 >= a("192.168.0.1") && a10 <= a("192.168.255.255");
        }
        return true;
    }

    public static boolean n(String str) {
        return str != null && str.matches("(?!(00-00-00-00-00-00|([Ff]{2}-){5}[Ff]{2}))^([0-9A-Fa-f][02468AaCcEe])(-[0-9A-Fa-f]{2}){5}$");
    }

    public static boolean o(String str) {
        return str != null && str.matches("([A-Fa-f0-9]{2}-){5}[A-Fa-f0-9]{2}");
    }

    public static boolean p(String str) {
        if (str != null) {
            return Pattern.compile("^([A-Za-z0-9`~!@#$\\\\%^&*()-=_+\\[\\]{};:'\"|/?.,<> ]{8,63}|[0-9a-fA-F]{8,64})$").matcher(str).matches();
        }
        return false;
    }

    public static boolean q(String str) {
        int i10;
        if (str == null) {
            return false;
        }
        try {
            i10 = str.getBytes("UTF-8").length;
        } catch (UnsupportedEncodingException unused) {
            i10 = str.length();
        }
        long j10 = (long) i10;
        return j10 > 0 && j10 <= 32;
    }

    public static boolean r(String str) {
        if (str.length() == 0) {
            return false;
        }
        int i10 = (~a(str)) + 1;
        return (i10 & (i10 + -1)) == 0;
    }

    public static boolean s(String str) {
        int i10;
        if (str == null || !str.startsWith("255.")) {
            return false;
        }
        String[] split = str.split("\\.");
        if (split.length != 4) {
            return false;
        }
        int i11 = 0;
        for (String str2 : split) {
            if (!str2.matches("25[0-5]|2[0-4]\\d|1\\d{2}|[1-9]?\\d")) {
                return false;
            }
            i11 = (i11 << 8) + Integer.parseInt(str2);
        }
        int i12 = 0;
        while (true) {
            i10 = -1;
            if (i12 >= 32) {
                break;
            } else if (((1 << i12) & i11) > 0) {
                i10 = -1 << i12;
                break;
            } else {
                i12++;
            }
        }
        return i10 == i11;
    }

    public static boolean t(String str) {
        return l(str) ? str.matches("[23]+.*") : g(str) && !j(str);
    }

    public static boolean u(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return Pattern.compile("^(?=^.{3,255}$)[a-zA-Z0-9][-a-zA-Z0-9]{0,62}[\\\\.]([a-zA-Z0-9][-a-zA-Z0-9]{0,62}[\\\\.]?)*([a-zA-Z0-9][-a-zA-Z0-9]{0,62})$").matcher(str).matches();
    }

    public static boolean v(String str) {
        return j(str) || g(str) || u(str);
    }

    public static boolean w(String str) {
        return j(str) || g(str);
    }
}
