package com.tplink.tdp.packet;

import pe.h;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private int f57627a;

    /* renamed from: b  reason: collision with root package name */
    private byte f57628b;

    /* renamed from: c  reason: collision with root package name */
    private short f57629c;

    /* renamed from: d  reason: collision with root package name */
    private byte f57630d;

    /* renamed from: e  reason: collision with root package name */
    private byte f57631e;

    /* renamed from: f  reason: collision with root package name */
    private short f57632f;

    /* renamed from: g  reason: collision with root package name */
    private short f57633g;

    /* renamed from: h  reason: collision with root package name */
    private byte[] f57634h;

    public a() {
        this.f57627a = h.D;
        this.f57628b = 1;
        this.f57629c = 0;
        this.f57630d = 0;
        this.f57631e = Byte.MIN_VALUE;
        this.f57632f = 0;
        this.f57633g = 0;
        this.f57634h = new byte[0];
    }

    public a(byte b10, short s10, byte b11, byte b12, short s11, byte[] bArr) {
        this.f57627a = h.D;
        this.f57628b = b10;
        this.f57629c = s10;
        this.f57630d = b11;
        this.f57631e = b12;
        this.f57632f = 0;
        this.f57633g = s11;
        this.f57634h = bArr;
    }

    public a(short s10, byte b10, byte b11, byte[] bArr) {
        this((byte) 1, s10, b10, b11, (short) bArr.length, bArr);
    }

    public byte a() {
        return this.f57630d;
    }

    public byte b() {
        return this.f57631e;
    }

    public int c() {
        return this.f57627a;
    }

    public short d() {
        return this.f57629c;
    }

    public byte[] e() {
        return this.f57634h;
    }

    public short f() {
        return this.f57633g;
    }

    public short g() {
        return this.f57632f;
    }

    public byte h() {
        return this.f57628b;
    }

    public byte[] i() {
        byte[] bArr = new byte[(this.f57633g + 12)];
        byte[] p10 = vd.a.p(this.f57627a);
        System.arraycopy(p10, 1, bArr, 0, p10.length - 1);
        int length = (p10.length - 1) + 0;
        System.arraycopy(new byte[]{this.f57628b}, 0, bArr, length, 1);
        int i10 = length + 1;
        byte[] f10 = vd.a.f(this.f57629c);
        System.arraycopy(f10, 0, bArr, i10, f10.length);
        int length2 = i10 + f10.length;
        System.arraycopy(new byte[]{this.f57630d}, 0, bArr, length2, 1);
        int i11 = length2 + 1;
        System.arraycopy(new byte[]{this.f57631e}, 0, bArr, i11, 1);
        int i12 = i11 + 1;
        byte[] q10 = vd.a.q(this.f57632f);
        System.arraycopy(q10, 0, bArr, i12, q10.length);
        int length3 = i12 + q10.length;
        byte[] f11 = vd.a.f(this.f57633g);
        System.arraycopy(f11, 0, bArr, length3, f11.length);
        int length4 = length3 + f11.length;
        short s10 = this.f57633g;
        if (s10 > 0) {
            System.arraycopy(this.f57634h, 0, bArr, length4, s10);
        }
        return bArr;
    }

    public void j(byte b10) {
        this.f57630d = b10;
    }

    public void k(byte b10) {
        this.f57631e = b10;
    }

    public void l(int i10) {
        this.f57627a = i10;
    }

    public void m(short s10) {
        this.f57629c = s10;
    }

    public void n(byte[] bArr) {
        this.f57634h = bArr;
    }

    public void o(short s10) {
        this.f57633g = s10;
    }

    public void p(short s10) {
        this.f57632f = s10;
    }

    public void q(byte b10) {
        this.f57628b = b10;
    }
}
