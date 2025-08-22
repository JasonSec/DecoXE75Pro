package org.apache.commons.net.ntp;

public final class b {
    public static String a(int i10) {
        return ((i10 >>> 24) & 255) + com.alibaba.android.arouter.utils.b.f17338h + ((i10 >>> 16) & 255) + com.alibaba.android.arouter.utils.b.f17338h + ((i10 >>> 8) & 255) + com.alibaba.android.arouter.utils.b.f17338h + ((i10 >>> 0) & 255);
    }

    public static String b(int i10) {
        switch (i10) {
            case 0:
                return "Reserved";
            case 1:
                return "Symmetric Active";
            case 2:
                return "Symmetric Passive";
            case 3:
                return "Client";
            case 4:
                return "Server";
            case 5:
                return "Broadcast";
            case 6:
                return "Control";
            case 7:
                return "Private";
            default:
                return "Unknown";
        }
    }

    public static String c(d dVar) {
        return a(dVar == null ? 0 : dVar.d());
    }

    public static String d(d dVar) {
        int d10;
        if (dVar == null || (d10 = dVar.d()) == 0) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(4);
        int i10 = 24;
        while (i10 >= 0) {
            char c10 = (char) ((d10 >>> i10) & 255);
            if (c10 == 0) {
                break;
            } else if (!Character.isLetterOrDigit(c10)) {
                return "";
            } else {
                sb2.append(c10);
                i10 -= 8;
            }
        }
        return sb2.toString();
    }
}
