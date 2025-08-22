package org.bouncycastle.crypto.digests;

import org.bouncycastle.util.a;

public class e extends j0 {

    /* renamed from: i  reason: collision with root package name */
    private static final byte[] f34307i = new byte[100];

    /* renamed from: h  reason: collision with root package name */
    private final byte[] f34308h;

    public e(int i10, byte[] bArr, byte[] bArr2) {
        super(i10);
        if ((bArr == null || bArr.length == 0) && (bArr2 == null || bArr2.length == 0)) {
            this.f34308h = null;
            return;
        }
        this.f34308h = a.C(r0.c((long) (this.f34484c / 8)), t(bArr), t(bArr2));
        s();
    }

    e(e eVar) {
        super((j0) eVar);
        this.f34308h = a.p(eVar.f34308h);
    }

    private void s() {
        int i10 = this.f34484c / 8;
        byte[] bArr = this.f34308h;
        j(bArr, 0, bArr.length);
        int length = this.f34308h.length % i10;
        if (length != 0) {
            while (true) {
                i10 -= length;
                byte[] bArr2 = f34307i;
                if (i10 > bArr2.length) {
                    j(bArr2, 0, bArr2.length);
                    length = bArr2.length;
                } else {
                    j(bArr2, 0, i10);
                    return;
                }
            }
        }
    }

    private byte[] t(byte[] bArr) {
        return (bArr == null || bArr.length == 0) ? r0.c(0) : a.B(r0.c(((long) bArr.length) * 8), bArr);
    }

    public String b() {
        return "CSHAKE" + this.f34486e;
    }

    public int f(byte[] bArr, int i10, int i11) {
        if (this.f34308h == null) {
            return super.f(bArr, i10, i11);
        }
        if (!this.f34487f) {
            k(0, 2);
        }
        p(bArr, i10, ((long) i11) * 8);
        return i11;
    }

    public void reset() {
        super.reset();
        if (this.f34308h != null) {
            s();
        }
    }
}
