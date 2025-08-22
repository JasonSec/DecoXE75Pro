package org.bouncycastle.asn1;

import java.io.IOException;
import java.math.BigInteger;

public class k extends c0 {

    /* renamed from: c  reason: collision with root package name */
    static final t0 f96496c = new a(k.class, 10);

    /* renamed from: d  reason: collision with root package name */
    private static final k[] f96497d = new k[12];

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f96498a;

    /* renamed from: b  reason: collision with root package name */
    private final int f96499b;

    static class a extends t0 {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        /* access modifiers changed from: package-private */
        public c0 e(f2 f2Var) {
            return k.Y(f2Var.b0(), false);
        }
    }

    public k(int i10) {
        if (i10 >= 0) {
            this.f96498a = BigInteger.valueOf((long) i10).toByteArray();
            this.f96499b = 0;
            return;
        }
        throw new IllegalArgumentException("enumerated must be non-negative");
    }

    public k(BigInteger bigInteger) {
        if (bigInteger.signum() >= 0) {
            this.f96498a = bigInteger.toByteArray();
            this.f96499b = 0;
            return;
        }
        throw new IllegalArgumentException("enumerated must be non-negative");
    }

    public k(byte[] bArr) {
        this(bArr, true);
    }

    k(byte[] bArr, boolean z10) {
        if (t.j0(bArr)) {
            throw new IllegalArgumentException("malformed enumerated");
        } else if ((bArr[0] & 128) == 0) {
            this.f96498a = z10 ? org.bouncycastle.util.a.p(bArr) : bArr;
            this.f96499b = t.m0(bArr);
        } else {
            throw new IllegalArgumentException("enumerated must be non-negative");
        }
    }

    static k Y(byte[] bArr, boolean z10) {
        if (bArr.length > 1) {
            return new k(bArr, z10);
        }
        if (bArr.length != 0) {
            byte b10 = bArr[0] & 255;
            k[] kVarArr = f96497d;
            if (b10 >= kVarArr.length) {
                return new k(bArr, z10);
            }
            k kVar = kVarArr[b10];
            if (kVar != null) {
                return kVar;
            }
            k kVar2 = new k(bArr, z10);
            kVarArr[b10] = kVar2;
            return kVar2;
        }
        throw new IllegalArgumentException("ENUMERATED has zero length");
    }

    public static k Z(Object obj) {
        if (obj == null || (obj instanceof k)) {
            return (k) obj;
        }
        if (obj instanceof byte[]) {
            try {
                return (k) f96496c.c((byte[]) obj);
            } catch (Exception e10) {
                throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
            }
        } else {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
    }

    public static k a0(n0 n0Var, boolean z10) {
        return (k) f96496c.f(n0Var, z10);
    }

    /* access modifiers changed from: package-private */
    public boolean J(c0 c0Var) {
        if (!(c0Var instanceof k)) {
            return false;
        }
        return org.bouncycastle.util.a.g(this.f96498a, ((k) c0Var).f96498a);
    }

    /* access modifiers changed from: package-private */
    public void K(b0 b0Var, boolean z10) throws IOException {
        b0Var.r(z10, 10, this.f96498a);
    }

    /* access modifiers changed from: package-private */
    public boolean L() {
        return false;
    }

    /* access modifiers changed from: package-private */
    public int Q(boolean z10) {
        return b0.i(z10, this.f96498a.length);
    }

    public BigInteger b0() {
        return new BigInteger(this.f96498a);
    }

    public boolean c0(int i10) {
        byte[] bArr = this.f96498a;
        int length = bArr.length;
        int i11 = this.f96499b;
        return length - i11 <= 4 && t.h0(bArr, i11, -1) == i10;
    }

    public boolean d0(BigInteger bigInteger) {
        return bigInteger != null && t.h0(this.f96498a, this.f96499b, -1) == bigInteger.intValue() && b0().equals(bigInteger);
    }

    public int e0() {
        byte[] bArr = this.f96498a;
        int length = bArr.length;
        int i10 = this.f96499b;
        if (length - i10 <= 4) {
            return t.h0(bArr, i10, -1);
        }
        throw new ArithmeticException("ASN.1 Enumerated out of int range");
    }

    public int hashCode() {
        return org.bouncycastle.util.a.s0(this.f96498a);
    }
}
