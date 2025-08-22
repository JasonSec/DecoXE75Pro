package org.bouncycastle.crypto.digests;

import org.bouncycastle.crypto.m0;

public class j0 extends q implements m0 {
    public j0() {
        this(128);
    }

    public j0(int i10) {
        super(q(i10));
    }

    public j0(j0 j0Var) {
        super((q) j0Var);
    }

    private static int q(int i10) {
        if (i10 == 128 || i10 == 256) {
            return i10;
        }
        throw new IllegalArgumentException("'bitLength' " + i10 + " not supported for SHAKE");
    }

    public String b() {
        return "SHAKE" + this.f34486e;
    }

    public int doFinal(byte[] bArr, int i10) {
        return g(bArr, i10, e());
    }

    public int e() {
        return this.f34486e / 4;
    }

    public int f(byte[] bArr, int i10, int i11) {
        if (!this.f34487f) {
            k(15, 4);
        }
        p(bArr, i10, ((long) i11) * 8);
        return i11;
    }

    public int g(byte[] bArr, int i10, int i11) {
        int f10 = f(bArr, i10, i11);
        reset();
        return f10;
    }

    /* access modifiers changed from: protected */
    public int l(byte[] bArr, int i10, byte b10, int i11) {
        return r(bArr, i10, e(), b10, i11);
    }

    /* access modifiers changed from: protected */
    public int r(byte[] bArr, int i10, int i11, byte b10, int i12) {
        if (i12 < 0 || i12 > 7) {
            throw new IllegalArgumentException("'partialBits' must be in the range [0,7]");
        }
        int i13 = (b10 & ((1 << i12) - 1)) | (15 << i12);
        int i14 = i12 + 4;
        if (i14 >= 8) {
            i((byte) i13);
            i14 -= 8;
            i13 >>>= 8;
        }
        if (i14 > 0) {
            k(i13, i14);
        }
        p(bArr, i10, ((long) i11) * 8);
        reset();
        return i11;
    }
}
