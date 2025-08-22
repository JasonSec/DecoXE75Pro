package org.apache.commons.net.telnet;

public final class f {

    /* renamed from: a  reason: collision with root package name */
    public static final int f95284a = 255;

    /* renamed from: b  reason: collision with root package name */
    public static final int f95285b = 255;

    /* renamed from: c  reason: collision with root package name */
    public static final int f95286c = 254;

    /* renamed from: d  reason: collision with root package name */
    public static final int f95287d = 253;

    /* renamed from: e  reason: collision with root package name */
    public static final int f95288e = 252;

    /* renamed from: f  reason: collision with root package name */
    public static final int f95289f = 251;

    /* renamed from: g  reason: collision with root package name */
    public static final int f95290g = 250;

    /* renamed from: h  reason: collision with root package name */
    public static final int f95291h = 249;

    /* renamed from: i  reason: collision with root package name */
    public static final int f95292i = 248;

    /* renamed from: j  reason: collision with root package name */
    public static final int f95293j = 247;

    /* renamed from: k  reason: collision with root package name */
    public static final int f95294k = 246;

    /* renamed from: l  reason: collision with root package name */
    public static final int f95295l = 245;

    /* renamed from: m  reason: collision with root package name */
    public static final int f95296m = 244;

    /* renamed from: n  reason: collision with root package name */
    public static final int f95297n = 243;

    /* renamed from: o  reason: collision with root package name */
    public static final int f95298o = 242;

    /* renamed from: p  reason: collision with root package name */
    public static final int f95299p = 241;

    /* renamed from: q  reason: collision with root package name */
    public static final int f95300q = 240;

    /* renamed from: r  reason: collision with root package name */
    public static final int f95301r = 239;

    /* renamed from: s  reason: collision with root package name */
    public static final int f95302s = 238;

    /* renamed from: t  reason: collision with root package name */
    public static final int f95303t = 237;

    /* renamed from: u  reason: collision with root package name */
    public static final int f95304u = 236;

    /* renamed from: v  reason: collision with root package name */
    public static final int f95305v = 242;

    /* renamed from: w  reason: collision with root package name */
    private static final String[] f95306w = {"IAC", "DONT", "DO", "WONT", "WILL", "SB", "GA", "EL", "EC", "AYT", "AO", "IP", "BRK", "DMARK", "NOP", "SE", "EOR", "ABORT", "SUSP", "EOF"};

    /* renamed from: x  reason: collision with root package name */
    private static final int f95307x = 255;

    /* renamed from: y  reason: collision with root package name */
    private static final int f95308y = 236;

    private f() {
    }

    public static final String a(int i10) {
        return f95306w[255 - i10];
    }

    public static final boolean b(int i10) {
        return i10 <= 255 && i10 >= 236;
    }
}
