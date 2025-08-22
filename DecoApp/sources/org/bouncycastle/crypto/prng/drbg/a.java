package org.bouncycastle.crypto.prng.drbg;

import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.prng.d;
import org.bouncycastle.util.encoders.h;

public class a implements f {

    /* renamed from: j  reason: collision with root package name */
    private static final long f51206j = 2147483648L;

    /* renamed from: k  reason: collision with root package name */
    private static final long f51207k = 140737488355328L;

    /* renamed from: l  reason: collision with root package name */
    private static final int f51208l = 4096;

    /* renamed from: m  reason: collision with root package name */
    private static final int f51209m = 262144;

    /* renamed from: n  reason: collision with root package name */
    private static final byte[] f51210n = h.d("000102030405060708090A0B0C0D0E0F101112131415161718191A1B1C1D1E1F");

    /* renamed from: a  reason: collision with root package name */
    private d f51211a;

    /* renamed from: b  reason: collision with root package name */
    private f f51212b;

    /* renamed from: c  reason: collision with root package name */
    private int f51213c;

    /* renamed from: d  reason: collision with root package name */
    private int f51214d;

    /* renamed from: e  reason: collision with root package name */
    private int f51215e;

    /* renamed from: f  reason: collision with root package name */
    private byte[] f51216f;

    /* renamed from: g  reason: collision with root package name */
    private byte[] f51217g;

    /* renamed from: h  reason: collision with root package name */
    private long f51218h = 0;

    /* renamed from: i  reason: collision with root package name */
    private boolean f51219i = false;

    public a(f fVar, int i10, int i11, d dVar, byte[] bArr, byte[] bArr2) {
        this.f51211a = dVar;
        this.f51212b = fVar;
        this.f51213c = i10;
        this.f51215e = i11;
        this.f51214d = (fVar.getBlockSize() * 8) + i10;
        this.f51219i = n(fVar);
        if (i11 > 256) {
            throw new IllegalArgumentException("Requested security strength is not supported by the derivation function");
        } else if (m(fVar, i10) < i11) {
            throw new IllegalArgumentException("Requested security strength is not supported by block cipher and key size");
        } else if (dVar.c() >= i11) {
            e(l(), bArr2, bArr);
        } else {
            throw new IllegalArgumentException("Not enough entropy for security strength required");
        }
    }

    private void c(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        int blockSize = this.f51212b.getBlockSize();
        byte[] bArr5 = new byte[blockSize];
        int length = bArr4.length / blockSize;
        byte[] bArr6 = new byte[blockSize];
        this.f51212b.a(true, new n1(k(bArr2)));
        this.f51212b.d(bArr3, 0, bArr5, 0);
        for (int i10 = 0; i10 < length; i10++) {
            h(bArr6, bArr5, bArr4, i10 * blockSize);
            this.f51212b.d(bArr6, 0, bArr5, 0);
        }
        System.arraycopy(bArr5, 0, bArr, 0, bArr.length);
    }

    private byte[] d(byte[] bArr, int i10) {
        byte[] bArr2 = bArr;
        int blockSize = this.f51212b.getBlockSize();
        int length = bArr2.length;
        int i11 = i10 / 8;
        int i12 = length + 8;
        byte[] bArr3 = new byte[(((((i12 + 1) + blockSize) - 1) / blockSize) * blockSize)];
        j(bArr3, length, 0);
        j(bArr3, i11, 4);
        System.arraycopy(bArr2, 0, bArr3, 8, length);
        bArr3[i12] = Byte.MIN_VALUE;
        int i13 = this.f51213c;
        int i14 = (i13 / 8) + blockSize;
        byte[] bArr4 = new byte[i14];
        byte[] bArr5 = new byte[blockSize];
        byte[] bArr6 = new byte[blockSize];
        int i15 = i13 / 8;
        byte[] bArr7 = new byte[i15];
        System.arraycopy(f51210n, 0, bArr7, 0, i15);
        int i16 = 0;
        while (true) {
            int i17 = i16 * blockSize;
            if (i17 * 8 >= this.f51213c + (blockSize * 8)) {
                break;
            }
            j(bArr6, i16, 0);
            c(bArr5, bArr7, bArr6, bArr3);
            int i18 = i14 - i17;
            if (i18 > blockSize) {
                i18 = blockSize;
            }
            System.arraycopy(bArr5, 0, bArr4, i17, i18);
            i16++;
        }
        byte[] bArr8 = new byte[blockSize];
        System.arraycopy(bArr4, 0, bArr7, 0, i15);
        System.arraycopy(bArr4, i15, bArr8, 0, blockSize);
        byte[] bArr9 = new byte[i11];
        this.f51212b.a(true, new n1(k(bArr7)));
        int i19 = 0;
        while (true) {
            int i20 = i19 * blockSize;
            if (i20 >= i11) {
                return bArr9;
            }
            this.f51212b.d(bArr8, 0, bArr8, 0);
            int i21 = i11 - i20;
            if (i21 > blockSize) {
                i21 = blockSize;
            }
            System.arraycopy(bArr8, 0, bArr9, i20, i21);
            i19++;
        }
    }

    private void e(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        byte[] d10 = d(org.bouncycastle.util.a.C(bArr, bArr2, bArr3), this.f51214d);
        int blockSize = this.f51212b.getBlockSize();
        byte[] bArr4 = new byte[((this.f51213c + 7) / 8)];
        this.f51216f = bArr4;
        byte[] bArr5 = new byte[blockSize];
        this.f51217g = bArr5;
        g(d10, bArr4, bArr5);
        this.f51218h = 1;
    }

    private void f(byte[] bArr) {
        g(d(org.bouncycastle.util.a.B(l(), bArr), this.f51214d), this.f51216f, this.f51217g);
        this.f51218h = 1;
    }

    private void g(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        int length = bArr.length;
        byte[] bArr4 = new byte[length];
        byte[] bArr5 = new byte[this.f51212b.getBlockSize()];
        int blockSize = this.f51212b.getBlockSize();
        this.f51212b.a(true, new n1(k(bArr2)));
        int i10 = 0;
        while (true) {
            int i11 = i10 * blockSize;
            if (i11 < bArr.length) {
                i(bArr3);
                this.f51212b.d(bArr3, 0, bArr5, 0);
                int i12 = length - i11;
                if (i12 > blockSize) {
                    i12 = blockSize;
                }
                System.arraycopy(bArr5, 0, bArr4, i11, i12);
                i10++;
            } else {
                h(bArr4, bArr, bArr4, 0);
                System.arraycopy(bArr4, 0, bArr2, 0, bArr2.length);
                System.arraycopy(bArr4, bArr2.length, bArr3, 0, bArr3.length);
                return;
            }
        }
    }

    private void h(byte[] bArr, byte[] bArr2, byte[] bArr3, int i10) {
        for (int i11 = 0; i11 < bArr.length; i11++) {
            bArr[i11] = (byte) (bArr2[i11] ^ bArr3[i11 + i10]);
        }
    }

    private void i(byte[] bArr) {
        byte b10 = 1;
        for (int i10 = 1; i10 <= bArr.length; i10++) {
            int i11 = (bArr[bArr.length - i10] & 255) + b10;
            b10 = i11 > 255 ? (byte) 1 : 0;
            bArr[bArr.length - i10] = (byte) i11;
        }
    }

    private void j(byte[] bArr, int i10, int i11) {
        bArr[i11 + 0] = (byte) (i10 >> 24);
        bArr[i11 + 1] = (byte) (i10 >> 16);
        bArr[i11 + 2] = (byte) (i10 >> 8);
        bArr[i11 + 3] = (byte) i10;
    }

    private byte[] l() {
        byte[] a10 = this.f51211a.a();
        if (a10.length >= (this.f51215e + 7) / 8) {
            return a10;
        }
        throw new IllegalStateException("Insufficient entropy provided by entropy source");
    }

    private int m(f fVar, int i10) {
        if (n(fVar) && i10 == 168) {
            return 112;
        }
        if (fVar.b().equals("AES")) {
            return i10;
        }
        return -1;
    }

    private boolean n(f fVar) {
        return fVar.b().equals("DESede") || fVar.b().equals("TDEA");
    }

    private void o(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int i12 = i10 + 0;
        bArr2[i11 + 0] = (byte) (bArr[i12] & 254);
        int i13 = i10 + 1;
        bArr2[i11 + 1] = (byte) ((bArr[i12] << 7) | ((bArr[i13] & 252) >>> 1));
        int i14 = i10 + 2;
        bArr2[i11 + 2] = (byte) ((bArr[i13] << 6) | ((bArr[i14] & 248) >>> 2));
        int i15 = i10 + 3;
        bArr2[i11 + 3] = (byte) ((bArr[i14] << 5) | ((bArr[i15] & 240) >>> 3));
        int i16 = i10 + 4;
        bArr2[i11 + 4] = (byte) ((bArr[i15] << 4) | ((bArr[i16] & 224) >>> 4));
        int i17 = i10 + 5;
        bArr2[i11 + 5] = (byte) ((bArr[i16] << 3) | ((bArr[i17] & 192) >>> 5));
        int i18 = i10 + 6;
        bArr2[i11 + 6] = (byte) ((bArr[i17] << 2) | ((bArr[i18] & 128) >>> 6));
        int i19 = i11 + 7;
        bArr2[i19] = (byte) (bArr[i18] << 1);
        while (i11 <= i19) {
            byte b10 = bArr2[i11];
            bArr2[i11] = (byte) (((((b10 >> 7) ^ ((((((b10 >> 1) ^ (b10 >> 2)) ^ (b10 >> 3)) ^ (b10 >> 4)) ^ (b10 >> 5)) ^ (b10 >> 6))) ^ 1) & 1) | (b10 & 254));
            i11++;
        }
    }

    public int a(byte[] bArr, byte[] bArr2, boolean z10) {
        byte[] bArr3;
        boolean z11 = this.f51219i;
        long j10 = this.f51218h;
        if (z11) {
            if (j10 > f51206j) {
                return -1;
            }
            if (g.d(bArr, 512)) {
                throw new IllegalArgumentException("Number of bits per request limited to 4096");
            }
        } else if (j10 > f51207k) {
            return -1;
        } else {
            if (g.d(bArr, 32768)) {
                throw new IllegalArgumentException("Number of bits per request limited to 262144");
            }
        }
        if (z10) {
            f(bArr2);
            bArr2 = null;
        }
        if (bArr2 != null) {
            bArr3 = d(bArr2, this.f51214d);
            g(bArr3, this.f51216f, this.f51217g);
        } else {
            bArr3 = new byte[(this.f51214d / 8)];
        }
        int length = this.f51217g.length;
        byte[] bArr4 = new byte[length];
        this.f51212b.a(true, new n1(k(this.f51216f)));
        for (int i10 = 0; i10 <= bArr.length / length; i10++) {
            int i11 = i10 * length;
            int length2 = bArr.length - i11 > length ? length : bArr.length - (this.f51217g.length * i10);
            if (length2 != 0) {
                i(this.f51217g);
                this.f51212b.d(this.f51217g, 0, bArr4, 0);
                System.arraycopy(bArr4, 0, bArr, i11, length2);
            }
        }
        g(bArr3, this.f51216f, this.f51217g);
        this.f51218h++;
        return bArr.length * 8;
    }

    public void b(byte[] bArr) {
        f(bArr);
    }

    public int getBlockSize() {
        return this.f51217g.length * 8;
    }

    /* access modifiers changed from: package-private */
    public byte[] k(byte[] bArr) {
        if (!this.f51219i) {
            return bArr;
        }
        byte[] bArr2 = new byte[24];
        o(bArr, 0, bArr2, 0);
        o(bArr, 7, bArr2, 8);
        o(bArr, 14, bArr2, 16);
        return bArr2;
    }
}
