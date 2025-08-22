package org.bouncycastle.crypto.prng;

public class h implements g {

    /* renamed from: a  reason: collision with root package name */
    private final g f51270a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f51271b;

    /* renamed from: c  reason: collision with root package name */
    private int f51272c;

    public h(g gVar, int i10) {
        if (gVar == null) {
            throw new IllegalArgumentException("generator cannot be null");
        } else if (i10 >= 2) {
            this.f51270a = gVar;
            this.f51271b = new byte[i10];
        } else {
            throw new IllegalArgumentException("windowSize must be at least 2");
        }
    }

    private void e(byte[] bArr, int i10, int i11) {
        synchronized (this) {
            for (int i12 = 0; i12 < i11; i12++) {
                if (this.f51272c < 1) {
                    g gVar = this.f51270a;
                    byte[] bArr2 = this.f51271b;
                    gVar.c(bArr2, 0, bArr2.length);
                    this.f51272c = this.f51271b.length;
                }
                byte[] bArr3 = this.f51271b;
                int i13 = this.f51272c - 1;
                this.f51272c = i13;
                bArr[i12 + i10] = bArr3[i13];
            }
        }
    }

    public void a(byte[] bArr) {
        synchronized (this) {
            this.f51272c = 0;
            this.f51270a.a(bArr);
        }
    }

    public void b(byte[] bArr) {
        e(bArr, 0, bArr.length);
    }

    public void c(byte[] bArr, int i10, int i11) {
        e(bArr, i10, i11);
    }

    public void d(long j10) {
        synchronized (this) {
            this.f51272c = 0;
            this.f51270a.d(j10);
        }
    }
}
