package org.bouncycastle.asn1;

import java.io.IOException;
import java.math.BigInteger;
import org.bouncycastle.util.p;

public class t extends c0 {

    /* renamed from: c  reason: collision with root package name */
    static final t0 f96984c = new a(t.class, 2);

    /* renamed from: d  reason: collision with root package name */
    static final int f96985d = -1;

    /* renamed from: e  reason: collision with root package name */
    static final int f96986e = 255;

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f96987a;

    /* renamed from: b  reason: collision with root package name */
    private final int f96988b;

    static class a extends t0 {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        /* access modifiers changed from: package-private */
        public c0 e(f2 f2Var) {
            return t.Y(f2Var.b0());
        }
    }

    public t(long j10) {
        this.f96987a = BigInteger.valueOf(j10).toByteArray();
        this.f96988b = 0;
    }

    public t(BigInteger bigInteger) {
        this.f96987a = bigInteger.toByteArray();
        this.f96988b = 0;
    }

    public t(byte[] bArr) {
        this(bArr, true);
    }

    t(byte[] bArr, boolean z10) {
        if (!j0(bArr)) {
            this.f96987a = z10 ? org.bouncycastle.util.a.p(bArr) : bArr;
            this.f96988b = m0(bArr);
            return;
        }
        throw new IllegalArgumentException("malformed integer");
    }

    static t Y(byte[] bArr) {
        return new t(bArr, false);
    }

    public static t Z(Object obj) {
        if (obj == null || (obj instanceof t)) {
            return (t) obj;
        }
        if (obj instanceof byte[]) {
            try {
                return (t) f96984c.c((byte[]) obj);
            } catch (Exception e10) {
                throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
            }
        } else {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
    }

    public static t a0(n0 n0Var, boolean z10) {
        return (t) f96984c.f(n0Var, z10);
    }

    static int h0(byte[] bArr, int i10, int i11) {
        int length = bArr.length;
        int max = Math.max(i10, length - 4);
        byte b10 = i11 & bArr[max];
        while (true) {
            max++;
            if (max >= length) {
                return b10;
            }
            b10 = (b10 << 8) | (bArr[max] & 255);
        }
    }

    static boolean j0(byte[] bArr) {
        int length = bArr.length;
        if (length == 0) {
            return true;
        }
        if (length != 1) {
            return bArr[0] == (bArr[1] >> 7) && !p.d("org.bouncycastle.asn1.allow_unsafe_integer");
        }
        return false;
    }

    static long k0(byte[] bArr, int i10, int i11) {
        int length = bArr.length;
        int max = Math.max(i10, length - 8);
        long j10 = (long) (i11 & bArr[max]);
        while (true) {
            max++;
            if (max >= length) {
                return j10;
            }
            j10 = (j10 << 8) | ((long) (bArr[max] & 255));
        }
    }

    static int m0(byte[] bArr) {
        int length = bArr.length - 1;
        int i10 = 0;
        while (i10 < length) {
            int i11 = i10 + 1;
            if (bArr[i10] != (bArr[i11] >> 7)) {
                break;
            }
            i10 = i11;
        }
        return i10;
    }

    /* access modifiers changed from: package-private */
    public boolean J(c0 c0Var) {
        if (!(c0Var instanceof t)) {
            return false;
        }
        return org.bouncycastle.util.a.g(this.f96987a, ((t) c0Var).f96987a);
    }

    /* access modifiers changed from: package-private */
    public void K(b0 b0Var, boolean z10) throws IOException {
        b0Var.r(z10, 2, this.f96987a);
    }

    /* access modifiers changed from: package-private */
    public boolean L() {
        return false;
    }

    /* access modifiers changed from: package-private */
    public int Q(boolean z10) {
        return b0.i(z10, this.f96987a.length);
    }

    public BigInteger b0() {
        return new BigInteger(1, this.f96987a);
    }

    public BigInteger c0() {
        return new BigInteger(this.f96987a);
    }

    public boolean d0(int i10) {
        byte[] bArr = this.f96987a;
        int length = bArr.length;
        int i11 = this.f96988b;
        return length - i11 <= 4 && h0(bArr, i11, -1) == i10;
    }

    public boolean e0(long j10) {
        byte[] bArr = this.f96987a;
        int length = bArr.length;
        int i10 = this.f96988b;
        return length - i10 <= 8 && k0(bArr, i10, -1) == j10;
    }

    public boolean f0(BigInteger bigInteger) {
        return bigInteger != null && h0(this.f96987a, this.f96988b, -1) == bigInteger.intValue() && c0().equals(bigInteger);
    }

    public int g0() {
        byte[] bArr = this.f96987a;
        int length = bArr.length;
        int i10 = this.f96988b;
        int i11 = length - i10;
        if (i11 <= 4 && (i11 != 4 || (bArr[i10] & 128) == 0)) {
            return h0(bArr, i10, 255);
        }
        throw new ArithmeticException("ASN.1 Integer out of positive int range");
    }

    public int hashCode() {
        return org.bouncycastle.util.a.s0(this.f96987a);
    }

    public int i0() {
        byte[] bArr = this.f96987a;
        int length = bArr.length;
        int i10 = this.f96988b;
        if (length - i10 <= 4) {
            return h0(bArr, i10, -1);
        }
        throw new ArithmeticException("ASN.1 Integer out of int range");
    }

    public long l0() {
        byte[] bArr = this.f96987a;
        int length = bArr.length;
        int i10 = this.f96988b;
        if (length - i10 <= 8) {
            return k0(bArr, i10, -1);
        }
        throw new ArithmeticException("ASN.1 Integer out of long range");
    }

    public String toString() {
        return c0().toString();
    }
}
