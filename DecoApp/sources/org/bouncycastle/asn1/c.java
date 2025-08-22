package org.bouncycastle.asn1;

import java.io.IOException;

public abstract class c extends c0 implements k0 {

    /* renamed from: b  reason: collision with root package name */
    static final t0 f95491b = new a(c.class, 30);

    /* renamed from: a  reason: collision with root package name */
    final char[] f95492a;

    static class a extends t0 {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        /* access modifiers changed from: package-private */
        public c0 e(f2 f2Var) {
            return c.Y(f2Var.b0());
        }
    }

    c(String str) {
        if (str != null) {
            this.f95492a = str.toCharArray();
            return;
        }
        throw new NullPointerException("'string' cannot be null");
    }

    c(byte[] bArr) {
        if (bArr != null) {
            int length = bArr.length;
            if ((length & 1) == 0) {
                int i10 = length / 2;
                char[] cArr = new char[i10];
                for (int i11 = 0; i11 != i10; i11++) {
                    int i12 = i11 * 2;
                    cArr[i11] = (char) ((bArr[i12 + 1] & 255) | (bArr[i12] << 8));
                }
                this.f95492a = cArr;
                return;
            }
            throw new IllegalArgumentException("malformed BMPString encoding encountered");
        }
        throw new NullPointerException("'string' cannot be null");
    }

    c(char[] cArr) {
        if (cArr != null) {
            this.f95492a = cArr;
            return;
        }
        throw new NullPointerException("'string' cannot be null");
    }

    static c Y(byte[] bArr) {
        return new t1(bArr);
    }

    static c Z(char[] cArr) {
        return new t1(cArr);
    }

    public static c a0(Object obj) {
        if (obj == null || (obj instanceof c)) {
            return (c) obj;
        }
        if (obj instanceof h) {
            c0 o10 = ((h) obj).o();
            if (o10 instanceof c) {
                return (c) o10;
            }
        }
        if (obj instanceof byte[]) {
            try {
                return (c) f95491b.c((byte[]) obj);
            } catch (Exception e10) {
                throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
            }
        } else {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
    }

    public static c b0(n0 n0Var, boolean z10) {
        return (c) f95491b.f(n0Var, z10);
    }

    /* access modifiers changed from: package-private */
    public final boolean J(c0 c0Var) {
        if (!(c0Var instanceof c)) {
            return false;
        }
        return org.bouncycastle.util.a.h(this.f95492a, ((c) c0Var).f95492a);
    }

    /* access modifiers changed from: package-private */
    public final void K(b0 b0Var, boolean z10) throws IOException {
        int length = this.f95492a.length;
        b0Var.v(z10, 30);
        b0Var.m(length * 2);
        byte[] bArr = new byte[8];
        int i10 = length & -4;
        int i11 = 0;
        while (i11 < i10) {
            char[] cArr = this.f95492a;
            char c10 = cArr[i11];
            char c11 = cArr[i11 + 1];
            char c12 = cArr[i11 + 2];
            char c13 = cArr[i11 + 3];
            i11 += 4;
            bArr[0] = (byte) (c10 >> 8);
            bArr[1] = (byte) c10;
            bArr[2] = (byte) (c11 >> 8);
            bArr[3] = (byte) c11;
            bArr[4] = (byte) (c12 >> 8);
            bArr[5] = (byte) c12;
            bArr[6] = (byte) (c13 >> 8);
            bArr[7] = (byte) c13;
            b0Var.l(bArr, 0, 8);
        }
        if (i11 < length) {
            int i12 = 0;
            do {
                char c14 = this.f95492a[i11];
                i11++;
                int i13 = i12 + 1;
                bArr[i12] = (byte) (c14 >> 8);
                i12 = i13 + 1;
                bArr[i13] = (byte) c14;
            } while (i11 < length);
            b0Var.l(bArr, 0, i12);
        }
    }

    /* access modifiers changed from: package-private */
    public final boolean L() {
        return false;
    }

    /* access modifiers changed from: package-private */
    public final int Q(boolean z10) {
        return b0.i(z10, this.f95492a.length * 2);
    }

    public final String getString() {
        return new String(this.f95492a);
    }

    public final int hashCode() {
        return org.bouncycastle.util.a.u0(this.f95492a);
    }

    public String toString() {
        return getString();
    }
}
