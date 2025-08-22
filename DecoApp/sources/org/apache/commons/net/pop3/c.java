package org.apache.commons.net.pop3;

public final class c {

    /* renamed from: a  reason: collision with root package name */
    public static final int f95195a = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final int f95196b = 1;

    /* renamed from: c  reason: collision with root package name */
    public static final int f95197c = 2;

    /* renamed from: d  reason: collision with root package name */
    public static final int f95198d = 3;

    /* renamed from: e  reason: collision with root package name */
    public static final int f95199e = 4;

    /* renamed from: f  reason: collision with root package name */
    public static final int f95200f = 5;

    /* renamed from: g  reason: collision with root package name */
    public static final int f95201g = 6;

    /* renamed from: h  reason: collision with root package name */
    public static final int f95202h = 7;

    /* renamed from: i  reason: collision with root package name */
    public static final int f95203i = 8;

    /* renamed from: j  reason: collision with root package name */
    public static final int f95204j = 9;

    /* renamed from: k  reason: collision with root package name */
    public static final int f95205k = 10;

    /* renamed from: l  reason: collision with root package name */
    public static final int f95206l = 11;

    /* renamed from: m  reason: collision with root package name */
    public static final int f95207m = 12;

    /* renamed from: n  reason: collision with root package name */
    public static final int f95208n = 13;

    /* renamed from: o  reason: collision with root package name */
    private static final int f95209o = 14;

    /* renamed from: p  reason: collision with root package name */
    static final String[] f95210p;

    static {
        String[] strArr = {"USER", "PASS", "QUIT", "STAT", "LIST", "RETR", "DELE", "NOOP", "RSET", "APOP", "TOP", "UIDL", "CAPA", "AUTH"};
        f95210p = strArr;
        if (strArr.length != 14) {
            throw new RuntimeException("Error in array definition");
        }
    }

    private c() {
    }

    public static final String a(int i10) {
        return f95210p[i10];
    }
}
