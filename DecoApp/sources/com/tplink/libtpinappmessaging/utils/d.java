package com.tplink.libtpinappmessaging.utils;

public class d {
    public static String a() {
        return Long.toString(System.currentTimeMillis());
    }

    public static boolean b(String str, String str2, int i10) {
        try {
            long parseLong = Long.parseLong(str2) - Long.parseLong(str);
            long j10 = parseLong / 86400000;
            long j11 = parseLong - (86400000 * j10);
            long j12 = (j11 - ((j11 / 3600000) * 3600000)) / 60000;
            return j10 >= ((long) i10);
        } catch (Exception e10) {
            j.a("url存储时间计算出错了\n" + e10.getMessage());
            return true;
        }
    }
}
