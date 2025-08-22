package com.tplink.libtputility.tlv.stream;

import com.tplink.libtputility.tlv.b;

public class c extends b {

    /* renamed from: k  reason: collision with root package name */
    private static final String f57303k = "c";

    /* renamed from: l  reason: collision with root package name */
    private static final byte[] f57304l = {-1, 0, 0, 0};

    /* renamed from: j  reason: collision with root package name */
    private short f57305j;

    public c() {
        this.f57300a = new byte[0];
    }

    private void c(int i10) {
        byte[] bArr = this.f57300a;
        byte[] bArr2 = new byte[(bArr.length + i10)];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        this.f57300a = bArr2;
    }

    public byte[] d() {
        return this.f57300a;
    }

    public void e(Boolean bool) {
        f(Byte.valueOf(bool.booleanValue() ? (byte) 1 : 0));
    }

    public void f(Byte b10) {
        g(new byte[]{b10.byteValue()});
    }

    public void g(byte[] bArr) {
        if (this.f57302c == 0) {
            p(this.f57305j);
        }
        short length = (short) bArr.length;
        int i10 = 4 - (length & 3);
        c(length + 2 + i10);
        System.arraycopy(b.f(length), 0, this.f57300a, this.f57301b, 2);
        int i11 = this.f57301b + 2;
        this.f57301b = i11;
        if (length != 0) {
            System.arraycopy(bArr, 0, this.f57300a, i11, length);
            this.f57301b += length;
        }
        System.arraycopy(f57304l, 0, this.f57300a, this.f57301b, i10);
        this.f57301b += i10;
        this.f57302c = 0;
    }

    public void h(Character ch2) {
        g(b.a(ch2.charValue()));
    }

    public void i(Double d10) {
        g(b.b(d10.doubleValue()));
    }

    public void j() {
        g(new byte[0]);
    }

    public void k(Float f10) {
        g(b.c(f10.floatValue()));
    }

    public void l(Integer num) {
        g(b.d(num.intValue()));
    }

    public void m(Long l10) {
        g(b.e(l10.longValue()));
    }

    public void n(Short sh2) {
        g(b.f(sh2.shortValue()));
    }

    public void o(String str) {
        g(str.getBytes());
    }

    public void p(short s10) {
        if (this.f57302c == 1) {
            j();
        }
        c(2);
        System.arraycopy(b.f(s10), 0, this.f57300a, this.f57301b, 2);
        this.f57301b += 2;
        this.f57305j = s10;
        this.f57302c = 1;
    }
}
