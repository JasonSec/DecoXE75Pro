package org.apache.commons.net.smtp;

public final class d {
    public static final int A = 8;
    public static final int B = 9;
    public static final int C = 13;
    private static final String[] D;

    /* renamed from: a  reason: collision with root package name */
    public static final int f95225a = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final int f95226b = 1;

    /* renamed from: c  reason: collision with root package name */
    public static final int f95227c = 2;

    /* renamed from: d  reason: collision with root package name */
    public static final int f95228d = 3;

    /* renamed from: e  reason: collision with root package name */
    public static final int f95229e = 4;

    /* renamed from: f  reason: collision with root package name */
    public static final int f95230f = 5;

    /* renamed from: g  reason: collision with root package name */
    public static final int f95231g = 6;

    /* renamed from: h  reason: collision with root package name */
    public static final int f95232h = 7;

    /* renamed from: i  reason: collision with root package name */
    public static final int f95233i = 8;

    /* renamed from: j  reason: collision with root package name */
    public static final int f95234j = 9;

    /* renamed from: k  reason: collision with root package name */
    public static final int f95235k = 10;

    /* renamed from: l  reason: collision with root package name */
    public static final int f95236l = 11;

    /* renamed from: m  reason: collision with root package name */
    public static final int f95237m = 12;

    /* renamed from: n  reason: collision with root package name */
    public static final int f95238n = 13;

    /* renamed from: o  reason: collision with root package name */
    public static final int f95239o = 14;

    /* renamed from: p  reason: collision with root package name */
    public static final int f95240p = 15;

    /* renamed from: q  reason: collision with root package name */
    private static final int f95241q = 16;

    /* renamed from: r  reason: collision with root package name */
    public static final int f95242r = 0;

    /* renamed from: s  reason: collision with root package name */
    public static final int f95243s = 0;

    /* renamed from: t  reason: collision with root package name */
    public static final int f95244t = 1;

    /* renamed from: u  reason: collision with root package name */
    public static final int f95245u = 2;

    /* renamed from: v  reason: collision with root package name */
    public static final int f95246v = 3;

    /* renamed from: w  reason: collision with root package name */
    public static final int f95247w = 4;

    /* renamed from: x  reason: collision with root package name */
    public static final int f95248x = 5;

    /* renamed from: y  reason: collision with root package name */
    public static final int f95249y = 6;

    /* renamed from: z  reason: collision with root package name */
    public static final int f95250z = 7;

    static {
        String[] strArr = {"HELO", "MAIL FROM:", "RCPT TO:", "DATA", "SEND FROM:", "SOML FROM:", "SAML FROM:", "RSET", "VRFY", "EXPN", "HELP", "NOOP", "TURN", "QUIT", "AUTH", "EHLO"};
        D = strArr;
        if (strArr.length != 16) {
            throw new RuntimeException("Error in array definition");
        }
    }

    private d() {
    }

    public static final String a(int i10) {
        return D[i10];
    }
}
