package com.tplink.libtputility.tlv.stream;

import com.tplink.libtputility.tlv.b;
import java.io.UnsupportedEncodingException;

public class a extends b {

    /* renamed from: l  reason: collision with root package name */
    private static final String f57291l = "a";

    /* renamed from: j  reason: collision with root package name */
    private short f57292j;

    /* renamed from: k  reason: collision with root package name */
    private int f57293k = -1;

    public a(byte[] bArr) {
        this.f57300a = bArr;
        this.f57293k = bArr.length - 1;
    }

    public a(byte[] bArr, int i10) {
        this.f57300a = bArr;
        this.f57301b = i10;
        this.f57293k = bArr.length - 1;
    }

    public a(byte[] bArr, int i10, int i11) {
        this.f57300a = bArr;
        this.f57301b = i10;
        if (i11 >= 0) {
            this.f57293k = Math.min(i10 + i11, bArr.length - 1);
        }
    }

    private void A(short s10) {
        this.f57301b += 4 - (s10 & 3);
    }

    private short l() {
        byte[] bArr = new byte[2];
        System.arraycopy(this.f57300a, this.f57301b, bArr, 0, 2);
        this.f57301b += 2;
        return y(bArr);
    }

    private boolean r(byte[] bArr) {
        return s(bArr) == 1;
    }

    private byte s(byte[] bArr) {
        if (bArr == null || bArr.length < 1) {
            return 0;
        }
        return bArr[0];
    }

    private char t(byte[] bArr) {
        if (bArr == null || bArr.length < 2) {
            return 0;
        }
        return b.i(bArr);
    }

    private double u(byte[] bArr) {
        if (bArr == null || bArr.length < 8) {
            return 0.0d;
        }
        return b.j(bArr);
    }

    private float v(byte[] bArr) {
        if (bArr == null || bArr.length < 4) {
            return 0.0f;
        }
        return b.k(bArr);
    }

    private int w(byte[] bArr) {
        if (bArr == null || bArr.length < 4) {
            return 0;
        }
        return b.l(bArr);
    }

    private long x(byte[] bArr) {
        if (bArr == null || bArr.length < 8) {
            return 0;
        }
        return b.m(bArr);
    }

    private short y(byte[] bArr) {
        if (bArr == null || bArr.length < 2) {
            return 0;
        }
        return b.n(bArr);
    }

    private String z(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        try {
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
            return "";
        }
    }

    public short c() {
        byte[] bArr = new byte[2];
        System.arraycopy(this.f57300a, this.f57301b, bArr, 0, 2);
        return y(bArr);
    }

    public boolean d() {
        if (this.f57302c == 1) {
            q();
        }
        return this.f57301b < this.f57293k;
    }

    public short e() {
        return this.f57292j;
    }

    public Boolean f() {
        return Boolean.valueOf(r(q()));
    }

    public Byte g() {
        return Byte.valueOf(s(q()));
    }

    public Character h() {
        return Character.valueOf(t(q()));
    }

    public Double i() {
        return Double.valueOf(u(q()));
    }

    public Float j() {
        return Float.valueOf(v(q()));
    }

    public Integer k() {
        return Integer.valueOf(w(q()));
    }

    public Long m() {
        return Long.valueOf(x(q()));
    }

    public Short n() {
        return Short.valueOf(y(q()));
    }

    public String o() {
        return z(q());
    }

    public short p() {
        if (this.f57302c == 1) {
            q();
        }
        byte[] bArr = new byte[2];
        System.arraycopy(this.f57300a, this.f57301b, bArr, 0, 2);
        this.f57301b += 2;
        this.f57302c = 1;
        short y10 = y(bArr);
        this.f57292j = y10;
        return y10;
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [short, int] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public byte[] q() {
        /*
            r5 = this;
            byte r0 = r5.f57302c
            if (r0 != 0) goto L_0x0007
            r5.p()
        L_0x0007:
            short r0 = r5.l()
            byte[] r1 = new byte[r0]
            r2 = 0
            if (r0 == 0) goto L_0x001c
            byte[] r3 = r5.f57300a
            int r4 = r5.f57301b
            java.lang.System.arraycopy(r3, r4, r1, r2, r0)
            int r3 = r5.f57301b
            int r3 = r3 + r0
            r5.f57301b = r3
        L_0x001c:
            r5.A(r0)
            r5.f57302c = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtputility.tlv.stream.a.q():byte[]");
    }
}
