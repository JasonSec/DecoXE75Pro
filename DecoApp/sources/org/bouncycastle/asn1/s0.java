package org.bouncycastle.asn1;

import java.io.IOException;

public abstract class s0 extends c0 implements k0 {

    /* renamed from: b  reason: collision with root package name */
    static final t0 f96927b = new a(s0.class, 28);

    /* renamed from: c  reason: collision with root package name */
    private static final char[] f96928c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a  reason: collision with root package name */
    final byte[] f96929a;

    static class a extends t0 {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        /* access modifiers changed from: package-private */
        public c0 e(f2 f2Var) {
            return s0.Y(f2Var.b0());
        }
    }

    s0(byte[] bArr, boolean z10) {
        this.f96929a = z10 ? org.bouncycastle.util.a.p(bArr) : bArr;
    }

    static s0 Y(byte[] bArr) {
        return new q2(bArr, false);
    }

    private static void Z(StringBuffer stringBuffer, int i10) {
        char[] cArr = f96928c;
        stringBuffer.append(cArr[(i10 >>> 4) & 15]);
        stringBuffer.append(cArr[i10 & 15]);
    }

    private static void a0(StringBuffer stringBuffer, int i10) {
        if (i10 < 128) {
            Z(stringBuffer, i10);
            return;
        }
        byte[] bArr = new byte[5];
        int i11 = 5;
        do {
            i11--;
            bArr[i11] = (byte) i10;
            i10 >>>= 8;
        } while (i10 != 0);
        int i12 = 5 - i11;
        int i13 = i11 - 1;
        bArr[i13] = (byte) (i12 | 128);
        while (true) {
            int i14 = i13 + 1;
            Z(stringBuffer, bArr[i13]);
            if (i14 < 5) {
                i13 = i14;
            } else {
                return;
            }
        }
    }

    public static s0 b0(Object obj) {
        if (obj == null || (obj instanceof s0)) {
            return (s0) obj;
        }
        if (obj instanceof h) {
            c0 o10 = ((h) obj).o();
            if (o10 instanceof s0) {
                return (s0) o10;
            }
        }
        if (obj instanceof byte[]) {
            try {
                return (s0) f96927b.c((byte[]) obj);
            } catch (Exception e10) {
                throw new IllegalArgumentException("encoding error getInstance: " + e10.toString());
            }
        } else {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
    }

    public static s0 c0(n0 n0Var, boolean z10) {
        return (s0) f96927b.f(n0Var, z10);
    }

    /* access modifiers changed from: package-private */
    public final boolean J(c0 c0Var) {
        if (!(c0Var instanceof s0)) {
            return false;
        }
        return org.bouncycastle.util.a.g(this.f96929a, ((s0) c0Var).f96929a);
    }

    /* access modifiers changed from: package-private */
    public final void K(b0 b0Var, boolean z10) throws IOException {
        b0Var.r(z10, 28, this.f96929a);
    }

    /* access modifiers changed from: package-private */
    public final boolean L() {
        return false;
    }

    /* access modifiers changed from: package-private */
    public final int Q(boolean z10) {
        return b0.i(z10, this.f96929a.length);
    }

    public final byte[] d0() {
        return org.bouncycastle.util.a.p(this.f96929a);
    }

    public final String getString() {
        StringBuffer stringBuffer = new StringBuffer(((b0.h(r0) + r0) * 2) + 3);
        stringBuffer.append("#1C");
        a0(stringBuffer, r0);
        for (byte Z : this.f96929a) {
            Z(stringBuffer, Z);
        }
        return stringBuffer.toString();
    }

    public final int hashCode() {
        return org.bouncycastle.util.a.s0(this.f96929a);
    }

    public String toString() {
        return getString();
    }
}
