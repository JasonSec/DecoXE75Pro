package com.tplink.tmp.business.v2;

import com.tplink.tmp.util.b;
import ze.a;

public final class u extends a {
    public static final byte A = 8;
    public static final byte B = 9;
    public static final byte C = 10;
    public static final byte D = 11;
    public static final byte E = 12;

    /* renamed from: l  reason: collision with root package name */
    public static final byte f57852l = 2;

    /* renamed from: m  reason: collision with root package name */
    public static final short f57853m = 18;

    /* renamed from: n  reason: collision with root package name */
    public static final byte f57854n = 1;

    /* renamed from: o  reason: collision with root package name */
    public static final byte f57855o = 2;

    /* renamed from: p  reason: collision with root package name */
    public static final byte f57856p = 4;

    /* renamed from: q  reason: collision with root package name */
    public static final byte f57857q = 3;

    /* renamed from: r  reason: collision with root package name */
    public static final byte f57858r = 5;

    /* renamed from: s  reason: collision with root package name */
    public static final byte f57859s = 0;

    /* renamed from: t  reason: collision with root package name */
    public static final byte f57860t = 1;

    /* renamed from: u  reason: collision with root package name */
    public static final byte f57861u = 2;

    /* renamed from: v  reason: collision with root package name */
    public static final byte f57862v = 3;

    /* renamed from: w  reason: collision with root package name */
    public static final byte f57863w = 4;

    /* renamed from: x  reason: collision with root package name */
    public static final byte f57864x = 5;

    /* renamed from: y  reason: collision with root package name */
    public static final byte f57865y = 6;

    /* renamed from: z  reason: collision with root package name */
    public static final byte f57866z = 7;

    /* renamed from: e  reason: collision with root package name */
    private short f57867e;

    /* renamed from: f  reason: collision with root package name */
    private byte f57868f;

    /* renamed from: g  reason: collision with root package name */
    private byte f57869g;

    /* renamed from: h  reason: collision with root package name */
    private short f57870h;

    /* renamed from: i  reason: collision with root package name */
    private int f57871i;

    /* renamed from: j  reason: collision with root package name */
    private int f57872j;

    /* renamed from: k  reason: collision with root package name */
    private int f57873k;

    public u(a aVar, byte[] bArr) {
        super(aVar.a(), aVar.b());
        this.f57867e = b.d(bArr, 0);
        this.f57868f = bArr[2];
        this.f57869g = bArr[3];
        this.f57870h = b.d(bArr, 4);
        this.f57871i = b.c(bArr, 6);
        this.f57872j = b.c(bArr, 10);
        this.f57873k = b.c(bArr, 14);
    }

    public u(short s10, byte b10, byte b11, short s11, int i10, int i11, int i12) {
        super((byte) 1, (byte) 2);
        this.f57867e = s10;
        this.f57868f = b10;
        this.f57869g = b11;
        this.f57870h = s11;
        this.f57871i = i10;
        this.f57872j = i11;
        this.f57873k = i12;
    }

    public byte[] c() {
        byte[] bArr = new byte[20];
        System.arraycopy(super.c(), 0, bArr, 0, 2);
        System.arraycopy(b.b(this.f57867e), 0, bArr, 2, 2);
        bArr[4] = this.f57868f;
        bArr[5] = this.f57869g;
        System.arraycopy(b.b(this.f57870h), 0, bArr, 6, 2);
        System.arraycopy(b.a(this.f57871i), 0, bArr, 8, 4);
        System.arraycopy(b.a(this.f57872j), 0, bArr, 12, 4);
        System.arraycopy(b.a(this.f57873k), 0, bArr, 16, 4);
        return bArr;
    }

    public int f() {
        return this.f57871i;
    }

    public byte g() {
        return this.f57869g;
    }

    public byte h() {
        return this.f57868f;
    }

    public short i() {
        return this.f57867e;
    }

    public EnumAppV2PacketType j() {
        byte h10 = h();
        return h10 != 2 ? h10 != 3 ? h10 != 4 ? h10 != 5 ? EnumAppV2PacketType.TYPE_UNKNOWN : EnumAppV2PacketType.TYPE_DATA_PULL_ACK : EnumAppV2PacketType.TYPE_DATA_PULL : EnumAppV2PacketType.TYPE_DATA_PUSH_ACK : EnumAppV2PacketType.TYPE_DATA_PUSH;
    }

    public int k() {
        return this.f57872j;
    }

    public int l() {
        return this.f57873k;
    }

    public short m() {
        return this.f57870h;
    }

    public void n(int i10) {
        this.f57871i = i10;
    }

    public void o(byte b10) {
        this.f57869g = b10;
    }

    public void p(byte b10) {
        this.f57868f = b10;
    }

    public void q(short s10) {
        this.f57867e = s10;
    }

    public void r(int i10) {
        this.f57872j = i10;
    }

    public void s(int i10) {
        this.f57873k = i10;
    }

    public void t(short s10) {
        this.f57870h = s10;
    }
}
