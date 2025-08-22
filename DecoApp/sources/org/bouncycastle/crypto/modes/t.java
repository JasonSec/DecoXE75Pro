package org.bouncycastle.crypto.modes;

import fo.d;
import fo.i;
import fo.j;
import java.io.ByteArrayOutputStream;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.h;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.v1;
import org.bouncycastle.util.o;

public class t implements a {

    /* renamed from: m  reason: collision with root package name */
    private static final int f50867m = 64;

    /* renamed from: a  reason: collision with root package name */
    private f f50868a;

    /* renamed from: b  reason: collision with root package name */
    private h f50869b;

    /* renamed from: c  reason: collision with root package name */
    private int f50870c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f50871d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f50872e;

    /* renamed from: f  reason: collision with root package name */
    private byte[] f50873f;

    /* renamed from: g  reason: collision with root package name */
    private byte[] f50874g;

    /* renamed from: h  reason: collision with root package name */
    private d f50875h;

    /* renamed from: i  reason: collision with root package name */
    private long[] f50876i;

    /* renamed from: j  reason: collision with root package name */
    private final int f50877j;

    /* renamed from: k  reason: collision with root package name */
    private a f50878k = new a();

    /* renamed from: l  reason: collision with root package name */
    private a f50879l = new a();

    private class a extends ByteArrayOutputStream {
        public a() {
        }

        public byte[] a() {
            return this.buf;
        }
    }

    public t(f fVar) {
        this.f50868a = fVar;
        this.f50869b = new h(new s(fVar));
        this.f50870c = -1;
        int blockSize = this.f50868a.getBlockSize();
        this.f50877j = blockSize;
        this.f50872e = new byte[blockSize];
        this.f50874g = new byte[blockSize];
        this.f50875h = k(blockSize);
        this.f50876i = new long[(blockSize >>> 3)];
        this.f50873f = null;
    }

    private void j(byte[] bArr, int i10, int i11, int i12) {
        int i13 = i10 + i11;
        while (i10 < i13) {
            m(this.f50876i, bArr, i10);
            this.f50875h.b(this.f50876i);
            i10 += this.f50877j;
        }
        long[] jArr = this.f50876i;
        jArr[0] = ((((long) i12) & 4294967295L) << 3) ^ jArr[0];
        int i14 = this.f50877j >>> 4;
        jArr[i14] = jArr[i14] ^ ((4294967295L & ((long) i11)) << 3);
        byte[] J = o.J(jArr);
        this.f50873f = J;
        this.f50868a.d(J, 0, J, 0);
    }

    private static d k(int i10) {
        if (i10 == 16) {
            return new i();
        }
        if (i10 == 32) {
            return new j();
        }
        if (i10 == 64) {
            return new fo.h();
        }
        throw new IllegalArgumentException("Only 128, 256, and 512 -bit block sizes supported");
    }

    private void l(byte[] bArr, int i10, int i11) {
        int i12 = i11 + i10;
        while (i10 < i12) {
            m(this.f50876i, bArr, i10);
            this.f50875h.b(this.f50876i);
            i10 += this.f50877j;
        }
    }

    private static void m(long[] jArr, byte[] bArr, int i10) {
        for (int i11 = 0; i11 < jArr.length; i11++) {
            jArr[i11] = jArr[i11] ^ o.v(bArr, i10);
            i10 += 8;
        }
    }

    public void a(boolean z10, k kVar) throws IllegalArgumentException {
        n1 n1Var;
        this.f50871d = z10;
        if (kVar instanceof org.bouncycastle.crypto.params.a) {
            org.bouncycastle.crypto.params.a aVar = (org.bouncycastle.crypto.params.a) kVar;
            byte[] d10 = aVar.d();
            byte[] bArr = this.f50874g;
            org.bouncycastle.util.a.d0(bArr, (byte) 0);
            System.arraycopy(d10, 0, this.f50874g, bArr.length - d10.length, d10.length);
            this.f50872e = aVar.a();
            int c10 = aVar.c();
            if (c10 < 64 || c10 > (this.f50877j << 3) || (c10 & 7) != 0) {
                throw new IllegalArgumentException("Invalid value for MAC size: " + c10);
            }
            this.f50870c = c10 >>> 3;
            n1Var = aVar.b();
            byte[] bArr2 = this.f50872e;
            if (bArr2 != null) {
                i(bArr2, 0, bArr2.length);
            }
        } else if (kVar instanceof v1) {
            v1 v1Var = (v1) kVar;
            byte[] a10 = v1Var.a();
            byte[] bArr3 = this.f50874g;
            org.bouncycastle.util.a.d0(bArr3, (byte) 0);
            System.arraycopy(a10, 0, this.f50874g, bArr3.length - a10.length, a10.length);
            this.f50872e = null;
            this.f50870c = this.f50877j;
            n1Var = (n1) v1Var.b();
        } else {
            throw new IllegalArgumentException("Invalid parameter passed");
        }
        this.f50873f = new byte[this.f50877j];
        this.f50869b.f(true, new v1(n1Var, this.f50874g));
        this.f50868a.a(true, n1Var);
    }

    public String b() {
        return this.f50868a.b() + "/KGCM";
    }

    public int c(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws DataLengthException, IllegalStateException {
        if (bArr.length >= i10 + i11) {
            this.f50879l.write(bArr, i10, i11);
            return 0;
        }
        throw new DataLengthException("input buffer too short");
    }

    public int d(int i10) {
        return 0;
    }

    public int doFinal(byte[] bArr, int i10) throws IllegalStateException, InvalidCipherTextException {
        int i11;
        int size = this.f50879l.size();
        if (this.f50871d || size >= this.f50870c) {
            byte[] bArr2 = new byte[this.f50877j];
            this.f50868a.d(bArr2, 0, bArr2, 0);
            long[] jArr = new long[(this.f50877j >>> 3)];
            o.w(bArr2, 0, jArr);
            this.f50875h.a(jArr);
            org.bouncycastle.util.a.d0(bArr2, (byte) 0);
            org.bouncycastle.util.a.k0(jArr, 0);
            int size2 = this.f50878k.size();
            if (size2 > 0) {
                l(this.f50878k.a(), 0, size2);
            }
            if (!this.f50871d) {
                int i12 = size - this.f50870c;
                if (bArr.length - i10 >= i12) {
                    j(this.f50879l.a(), 0, i12, size2);
                    int h10 = this.f50869b.h(this.f50879l.a(), 0, i12, bArr, i10);
                    i11 = h10 + this.f50869b.a(bArr, i10 + h10);
                } else {
                    throw new OutputLengthException("Output buffer too short");
                }
            } else if ((bArr.length - i10) - this.f50870c >= size) {
                int h11 = this.f50869b.h(this.f50879l.a(), 0, size, bArr, i10);
                i11 = h11 + this.f50869b.a(bArr, i10 + h11);
                j(bArr, i10, size, size2);
            } else {
                throw new OutputLengthException("Output buffer too short");
            }
            byte[] bArr3 = this.f50873f;
            if (bArr3 == null) {
                throw new IllegalStateException("mac is not calculated");
            } else if (this.f50871d) {
                System.arraycopy(bArr3, 0, bArr, i10 + i11, this.f50870c);
                reset();
                return i11 + this.f50870c;
            } else {
                byte[] bArr4 = new byte[this.f50870c];
                byte[] a10 = this.f50879l.a();
                int i13 = this.f50870c;
                System.arraycopy(a10, size - i13, bArr4, 0, i13);
                int i14 = this.f50870c;
                byte[] bArr5 = new byte[i14];
                System.arraycopy(this.f50873f, 0, bArr5, 0, i14);
                if (org.bouncycastle.util.a.I(bArr4, bArr5)) {
                    reset();
                    return i11;
                }
                throw new InvalidCipherTextException("mac verification failed");
            }
        } else {
            throw new InvalidCipherTextException("data too short");
        }
    }

    public int e(int i10) {
        int size = i10 + this.f50879l.size();
        if (this.f50871d) {
            return size + this.f50870c;
        }
        int i11 = this.f50870c;
        if (size < i11) {
            return 0;
        }
        return size - i11;
    }

    public f f() {
        return this.f50868a;
    }

    public int g(byte b10, byte[] bArr, int i10) throws DataLengthException, IllegalStateException {
        this.f50879l.write(b10);
        return 0;
    }

    public byte[] getMac() {
        int i10 = this.f50870c;
        byte[] bArr = new byte[i10];
        System.arraycopy(this.f50873f, 0, bArr, 0, i10);
        return bArr;
    }

    public void h(byte b10) {
        this.f50878k.write(b10);
    }

    public void i(byte[] bArr, int i10, int i11) {
        this.f50878k.write(bArr, i10, i11);
    }

    public void reset() {
        org.bouncycastle.util.a.k0(this.f50876i, 0);
        this.f50868a.reset();
        this.f50879l.reset();
        this.f50878k.reset();
        byte[] bArr = this.f50872e;
        if (bArr != null) {
            i(bArr, 0, bArr.length);
        }
    }
}
