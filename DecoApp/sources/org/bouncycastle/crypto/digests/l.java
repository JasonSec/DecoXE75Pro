package org.bouncycastle.crypto.digests;

import org.bouncycastle.crypto.v;
import org.bouncycastle.util.m;
import org.bouncycastle.util.o;

public abstract class l implements v, m {

    /* renamed from: d  reason: collision with root package name */
    private static final int f34391d = 64;

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f34392a;

    /* renamed from: b  reason: collision with root package name */
    private int f34393b;

    /* renamed from: c  reason: collision with root package name */
    private long f34394c;

    protected l() {
        this.f34392a = new byte[4];
        this.f34393b = 0;
    }

    protected l(l lVar) {
        this.f34392a = new byte[4];
        c(lVar);
    }

    protected l(byte[] bArr) {
        byte[] bArr2 = new byte[4];
        this.f34392a = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
        this.f34393b = o.a(bArr, 4);
        this.f34394c = o.d(bArr, 8);
    }

    /* access modifiers changed from: protected */
    public void c(l lVar) {
        byte[] bArr = lVar.f34392a;
        System.arraycopy(bArr, 0, this.f34392a, 0, bArr.length);
        this.f34393b = lVar.f34393b;
        this.f34394c = lVar.f34394c;
    }

    public int h() {
        return 64;
    }

    public void j() {
        long j10 = this.f34394c << 3;
        byte b10 = Byte.MIN_VALUE;
        while (true) {
            update(b10);
            if (this.f34393b != 0) {
                b10 = 0;
            } else {
                m(j10);
                l();
                return;
            }
        }
    }

    /* access modifiers changed from: protected */
    public void k(byte[] bArr) {
        System.arraycopy(this.f34392a, 0, bArr, 0, this.f34393b);
        o.h(this.f34393b, bArr, 4);
        o.z(this.f34394c, bArr, 8);
    }

    /* access modifiers changed from: protected */
    public abstract void l();

    /* access modifiers changed from: protected */
    public abstract void m(long j10);

    /* access modifiers changed from: protected */
    public abstract void n(byte[] bArr, int i10);

    public void reset() {
        this.f34394c = 0;
        this.f34393b = 0;
        int i10 = 0;
        while (true) {
            byte[] bArr = this.f34392a;
            if (i10 < bArr.length) {
                bArr[i10] = 0;
                i10++;
            } else {
                return;
            }
        }
    }

    public void update(byte b10) {
        byte[] bArr = this.f34392a;
        int i10 = this.f34393b;
        int i11 = i10 + 1;
        this.f34393b = i11;
        bArr[i10] = b10;
        if (i11 == bArr.length) {
            n(bArr, 0);
            this.f34393b = 0;
        }
        this.f34394c++;
    }

    public void update(byte[] bArr, int i10, int i11) {
        int i12 = 0;
        int max = Math.max(0, i11);
        if (this.f34393b != 0) {
            int i13 = 0;
            while (true) {
                if (i13 >= max) {
                    i12 = i13;
                    break;
                }
                byte[] bArr2 = this.f34392a;
                int i14 = this.f34393b;
                int i15 = i14 + 1;
                this.f34393b = i15;
                int i16 = i13 + 1;
                bArr2[i14] = bArr[i13 + i10];
                if (i15 == 4) {
                    n(bArr2, 0);
                    this.f34393b = 0;
                    i12 = i16;
                    break;
                }
                i13 = i16;
            }
        }
        int i17 = ((max - i12) & -4) + i12;
        while (i12 < i17) {
            n(bArr, i10 + i12);
            i12 += 4;
        }
        while (i12 < max) {
            byte[] bArr3 = this.f34392a;
            int i18 = this.f34393b;
            this.f34393b = i18 + 1;
            bArr3[i18] = bArr[i12 + i10];
            i12++;
        }
        this.f34394c += (long) max;
    }
}
