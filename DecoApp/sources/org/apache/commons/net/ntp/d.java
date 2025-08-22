package org.apache.commons.net.ntp;

import java.net.DatagramPacket;

public interface d {

    /* renamed from: a  reason: collision with root package name */
    public static final int f95159a = 123;

    /* renamed from: b  reason: collision with root package name */
    public static final int f95160b = 0;

    /* renamed from: c  reason: collision with root package name */
    public static final int f95161c = 1;

    /* renamed from: d  reason: collision with root package name */
    public static final int f95162d = 2;

    /* renamed from: e  reason: collision with root package name */
    public static final int f95163e = 3;

    /* renamed from: f  reason: collision with root package name */
    public static final int f95164f = 0;

    /* renamed from: g  reason: collision with root package name */
    public static final int f95165g = 1;

    /* renamed from: h  reason: collision with root package name */
    public static final int f95166h = 2;

    /* renamed from: i  reason: collision with root package name */
    public static final int f95167i = 3;

    /* renamed from: j  reason: collision with root package name */
    public static final int f95168j = 4;

    /* renamed from: k  reason: collision with root package name */
    public static final int f95169k = 5;

    /* renamed from: l  reason: collision with root package name */
    public static final int f95170l = 6;

    /* renamed from: m  reason: collision with root package name */
    public static final int f95171m = 7;

    /* renamed from: n  reason: collision with root package name */
    public static final int f95172n = 4;

    /* renamed from: o  reason: collision with root package name */
    public static final int f95173o = 14;

    /* renamed from: p  reason: collision with root package name */
    public static final int f95174p = 1;

    /* renamed from: q  reason: collision with root package name */
    public static final int f95175q = 10;

    /* renamed from: r  reason: collision with root package name */
    public static final int f95176r = 3;

    /* renamed from: s  reason: collision with root package name */
    public static final int f95177s = 4;

    /* renamed from: t  reason: collision with root package name */
    public static final String f95178t = "NTP";

    /* renamed from: u  reason: collision with root package name */
    public static final String f95179u = "ICMP";

    /* renamed from: v  reason: collision with root package name */
    public static final String f95180v = "TIME";

    /* renamed from: w  reason: collision with root package name */
    public static final String f95181w = "DAYTIME";

    void A(TimeStamp timeStamp);

    void B(DatagramPacket datagramPacket);

    String C();

    String D();

    void E(int i10);

    int a();

    int b();

    int c();

    int d();

    TimeStamp e();

    void f(int i10);

    double g();

    String getType();

    int getVersion();

    DatagramPacket h();

    int i();

    TimeStamp j();

    long k();

    void l(int i10);

    void m(int i10);

    int n();

    TimeStamp o();

    void p(TimeStamp timeStamp);

    void q(int i10);

    void r(int i10);

    int s();

    void setVersion(int i10);

    void t(TimeStamp timeStamp);

    int u();

    void v(TimeStamp timeStamp);

    void w(int i10);

    double x();

    void y(int i10);

    TimeStamp z();
}
