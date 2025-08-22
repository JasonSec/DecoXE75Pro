package org.bouncycastle.crypto.engines;

public class o extends f1 {
    public String b() {
        return "ChaCha7539";
    }

    /* access modifiers changed from: protected */
    public void d() {
        int[] iArr = this.f49812c;
        int i10 = iArr[12] + 1;
        iArr[12] = i10;
        if (i10 == 0) {
            throw new IllegalStateException("attempt to increase counter past 2^32.");
        }
    }

    /* access modifiers changed from: protected */
    public void f(long j10) {
        int i10 = (int) (j10 >>> 32);
        int i11 = (int) j10;
        if (i10 <= 0) {
            int[] iArr = this.f49812c;
            int i12 = iArr[12];
            int i13 = i11 + i12;
            iArr[12] = i13;
            if (i12 != 0 && i13 < i12) {
                throw new IllegalStateException("attempt to increase counter past 2^32.");
            }
            return;
        }
        throw new IllegalStateException("attempt to increase counter past 2^32.");
    }

    /* access modifiers changed from: protected */
    public void g(byte[] bArr) {
        p.s(this.f49810a, this.f49812c, this.f49813d);
        org.bouncycastle.util.o.o(this.f49813d, bArr, 0);
    }

    /* access modifiers changed from: protected */
    public long h() {
        return ((long) this.f49812c[12]) & 4294967295L;
    }

    /* access modifiers changed from: protected */
    public int i() {
        return 12;
    }

    /* access modifiers changed from: protected */
    public void m() {
        this.f49812c[12] = 0;
    }

    /* access modifiers changed from: protected */
    public void o() {
        int[] iArr = this.f49812c;
        int i10 = iArr[12];
        if (i10 != 0) {
            iArr[12] = i10 - 1;
            return;
        }
        throw new IllegalStateException("attempt to reduce counter past zero.");
    }

    /* access modifiers changed from: protected */
    public void p(long j10) {
        int i10 = (int) (j10 >>> 32);
        int i11 = (int) j10;
        if (i10 == 0) {
            int[] iArr = this.f49812c;
            int i12 = iArr[12];
            if ((((long) i12) & 4294967295L) >= (4294967295L & ((long) i11))) {
                iArr[12] = i12 - i11;
                return;
            }
            throw new IllegalStateException("attempt to reduce counter past zero.");
        }
        throw new IllegalStateException("attempt to reduce counter past zero.");
    }

    /* access modifiers changed from: protected */
    public void r(byte[] bArr, byte[] bArr2) {
        if (bArr != null) {
            if (bArr.length == 32) {
                l(bArr.length, this.f49812c, 0);
                org.bouncycastle.util.o.t(bArr, 0, this.f49812c, 4, 8);
            } else {
                throw new IllegalArgumentException(b() + " requires 256 bit key");
            }
        }
        org.bouncycastle.util.o.t(bArr2, 0, this.f49812c, 13, 3);
    }
}
