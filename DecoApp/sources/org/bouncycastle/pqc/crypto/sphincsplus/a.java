package org.bouncycastle.pqc.crypto.sphincsplus;

import org.bouncycastle.util.o;

class a {

    /* renamed from: b  reason: collision with root package name */
    public static final int f101822b = 0;

    /* renamed from: c  reason: collision with root package name */
    public static final int f101823c = 1;

    /* renamed from: d  reason: collision with root package name */
    public static final int f101824d = 2;

    /* renamed from: e  reason: collision with root package name */
    public static final int f101825e = 3;

    /* renamed from: f  reason: collision with root package name */
    public static final int f101826f = 4;

    /* renamed from: g  reason: collision with root package name */
    static final int f101827g = 0;

    /* renamed from: h  reason: collision with root package name */
    static final int f101828h = 4;

    /* renamed from: i  reason: collision with root package name */
    static final int f101829i = 24;

    /* renamed from: j  reason: collision with root package name */
    static final int f101830j = 28;

    /* renamed from: k  reason: collision with root package name */
    static final int f101831k = 16;

    /* renamed from: l  reason: collision with root package name */
    static final int f101832l = 20;

    /* renamed from: m  reason: collision with root package name */
    static final int f101833m = 24;

    /* renamed from: n  reason: collision with root package name */
    static final int f101834n = 28;

    /* renamed from: a  reason: collision with root package name */
    final byte[] f101835a;

    a() {
        this.f101835a = new byte[32];
    }

    a(a aVar) {
        byte[] bArr = new byte[32];
        this.f101835a = bArr;
        byte[] bArr2 = aVar.f101835a;
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
    }

    public int a() {
        return o.a(this.f101835a, 20);
    }

    public int b() {
        return o.a(this.f101835a, 0);
    }

    public long c() {
        return o.d(this.f101835a, 8);
    }

    public int d() {
        return o.a(this.f101835a, 24);
    }

    public int e() {
        return o.a(this.f101835a, 28);
    }

    public int f() {
        return o.a(this.f101835a, 16);
    }

    public void g(int i10) {
        o.h(i10, this.f101835a, 24);
    }

    public void h(int i10) {
        o.h(i10, this.f101835a, 28);
    }

    public void i(int i10) {
        o.h(i10, this.f101835a, 20);
    }

    public void j(int i10) {
        o.h(i10, this.f101835a, 0);
    }

    public void k(long j10) {
        o.z(j10, this.f101835a, 8);
    }

    public void l(int i10) {
        o.h(i10, this.f101835a, 24);
    }

    public void m(int i10) {
        o.h(i10, this.f101835a, 28);
    }

    public void n(int i10) {
        o.h(i10, this.f101835a, 16);
        byte[] bArr = this.f101835a;
        org.bouncycastle.util.a.e0(bArr, 20, bArr.length, (byte) 0);
    }
}
