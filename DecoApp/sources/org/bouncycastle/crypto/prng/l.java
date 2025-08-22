package org.bouncycastle.crypto.prng;

import org.bouncycastle.crypto.f;

public class l {

    /* renamed from: h  reason: collision with root package name */
    private static final long f51297h = 32768;

    /* renamed from: i  reason: collision with root package name */
    private static final long f51298i = 8388608;

    /* renamed from: j  reason: collision with root package name */
    private static final int f51299j = 4096;

    /* renamed from: k  reason: collision with root package name */
    private static final int f51300k = 262144;

    /* renamed from: a  reason: collision with root package name */
    private final f f51301a;

    /* renamed from: b  reason: collision with root package name */
    private final d f51302b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f51303c;

    /* renamed from: d  reason: collision with root package name */
    private final byte[] f51304d;

    /* renamed from: e  reason: collision with root package name */
    private final byte[] f51305e;

    /* renamed from: f  reason: collision with root package name */
    private byte[] f51306f;

    /* renamed from: g  reason: collision with root package name */
    private long f51307g = 1;

    public l(f fVar, byte[] bArr, d dVar) {
        this.f51301a = fVar;
        this.f51302b = dVar;
        byte[] bArr2 = new byte[fVar.getBlockSize()];
        this.f51303c = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
        this.f51304d = new byte[fVar.getBlockSize()];
        this.f51305e = new byte[fVar.getBlockSize()];
    }

    private void c(byte[] bArr) {
        int length = bArr.length - 1;
        while (length >= 0) {
            byte b10 = (byte) (bArr[length] + 1);
            bArr[length] = b10;
            if (b10 == 0) {
                length--;
            } else {
                return;
            }
        }
    }

    private static boolean d(byte[] bArr, int i10) {
        return bArr != null && bArr.length > i10;
    }

    private void e(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        for (int i10 = 0; i10 != bArr.length; i10++) {
            bArr[i10] = (byte) (bArr2[i10] ^ bArr3[i10]);
        }
        this.f51301a.d(bArr, 0, bArr, 0);
    }

    /* access modifiers changed from: package-private */
    public int a(byte[] bArr, boolean z10) {
        if (this.f51305e.length == 8) {
            if (this.f51307g > 32768) {
                return -1;
            }
            if (d(bArr, 512)) {
                throw new IllegalArgumentException("Number of bits per request limited to 4096");
            }
        } else if (this.f51307g > f51298i) {
            return -1;
        } else {
            if (d(bArr, 32768)) {
                throw new IllegalArgumentException("Number of bits per request limited to 262144");
            }
        }
        if (z10 || this.f51306f == null) {
            byte[] a10 = this.f51302b.a();
            this.f51306f = a10;
            if (a10.length != this.f51301a.getBlockSize()) {
                throw new IllegalStateException("Insufficient entropy returned");
            }
        }
        int length = bArr.length / this.f51305e.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f51301a.d(this.f51303c, 0, this.f51304d, 0);
            e(this.f51305e, this.f51304d, this.f51306f);
            e(this.f51306f, this.f51305e, this.f51304d);
            byte[] bArr2 = this.f51305e;
            System.arraycopy(bArr2, 0, bArr, bArr2.length * i10, bArr2.length);
            c(this.f51303c);
        }
        int length2 = bArr.length - (this.f51305e.length * length);
        if (length2 > 0) {
            this.f51301a.d(this.f51303c, 0, this.f51304d, 0);
            e(this.f51305e, this.f51304d, this.f51306f);
            e(this.f51306f, this.f51305e, this.f51304d);
            byte[] bArr3 = this.f51305e;
            System.arraycopy(bArr3, 0, bArr, length * bArr3.length, length2);
            c(this.f51303c);
        }
        this.f51307g++;
        return bArr.length;
    }

    /* access modifiers changed from: package-private */
    public d b() {
        return this.f51302b;
    }

    /* access modifiers changed from: package-private */
    public void f() {
        byte[] a10 = this.f51302b.a();
        this.f51306f = a10;
        if (a10.length == this.f51301a.getBlockSize()) {
            this.f51307g = 1;
            return;
        }
        throw new IllegalStateException("Insufficient entropy returned");
    }
}
