package org.bouncycastle.pqc.crypto.mceliece;

import java.security.SecureRandom;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.digests.c0;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.crypto.prng.c;
import org.bouncycastle.crypto.s;
import org.bouncycastle.pqc.math.linearalgebra.g;
import org.bouncycastle.pqc.math.linearalgebra.u;
import zo.e;

public class n implements e {

    /* renamed from: h  reason: collision with root package name */
    public static final String f101579h = "1.3.6.1.4.1.8301.3.1.3.4.2.3";

    /* renamed from: i  reason: collision with root package name */
    private static final String f101580i = "SHA1PRNG";

    /* renamed from: j  reason: collision with root package name */
    public static final byte[] f101581j = "a predetermined public constant".getBytes();

    /* renamed from: a  reason: collision with root package name */
    private s f101582a;

    /* renamed from: b  reason: collision with root package name */
    private SecureRandom f101583b;

    /* renamed from: c  reason: collision with root package name */
    d f101584c;

    /* renamed from: d  reason: collision with root package name */
    private int f101585d;

    /* renamed from: e  reason: collision with root package name */
    private int f101586e;

    /* renamed from: f  reason: collision with root package name */
    private int f101587f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f101588g;

    private void e(g gVar) {
        this.f101582a = s.a(gVar.f());
        this.f101585d = gVar.k();
        this.f101586e = gVar.j();
        this.f101587f = gVar.n();
    }

    private void f(h hVar) {
        this.f101582a = s.a(hVar.f());
        this.f101585d = hVar.i();
        this.f101586e = hVar.h();
        this.f101587f = hVar.j();
    }

    public void a(boolean z10, k kVar) {
        this.f101588g = z10;
        if (!z10) {
            g gVar = (g) kVar;
            this.f101584c = gVar;
            e(gVar);
        } else if (kVar instanceof w1) {
            w1 w1Var = (w1) kVar;
            this.f101583b = w1Var.b();
            h hVar = (h) w1Var.a();
            this.f101584c = hVar;
            f(hVar);
        } else {
            this.f101583b = org.bouncycastle.crypto.n.f();
            h hVar2 = (h) kVar;
            this.f101584c = hVar2;
            f(hVar2);
        }
    }

    public byte[] b(byte[] bArr) {
        if (this.f101588g) {
            int e10 = this.f101582a.e();
            int i10 = this.f101586e >> 3;
            int bitLength = (u.a(this.f101585d, this.f101587f).bitLength() - 1) >> 3;
            byte[] bArr2 = f101581j;
            int length = ((i10 + bitLength) - e10) - bArr2.length;
            if (bArr.length > length) {
                length = bArr.length;
            }
            int length2 = bArr2.length + length;
            int i11 = ((length2 + e10) - i10) - bitLength;
            byte[] bArr3 = new byte[length2];
            System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
            System.arraycopy(bArr2, 0, bArr3, length, bArr2.length);
            byte[] bArr4 = new byte[e10];
            this.f101583b.nextBytes(bArr4);
            c cVar = new c(new c0());
            cVar.a(bArr4);
            byte[] bArr5 = new byte[length2];
            cVar.b(bArr5);
            for (int i12 = length2 - 1; i12 >= 0; i12--) {
                bArr5[i12] = (byte) (bArr5[i12] ^ bArr3[i12]);
            }
            byte[] bArr6 = new byte[this.f101582a.e()];
            this.f101582a.update(bArr5, 0, length2);
            this.f101582a.doFinal(bArr6, 0);
            for (int i13 = e10 - 1; i13 >= 0; i13--) {
                bArr6[i13] = (byte) (bArr6[i13] ^ bArr4[i13]);
            }
            byte[] b10 = org.bouncycastle.pqc.math.linearalgebra.c.b(bArr6, bArr5);
            byte[] bArr7 = new byte[0];
            if (i11 > 0) {
                bArr7 = new byte[i11];
                System.arraycopy(b10, 0, bArr7, 0, i11);
            }
            byte[] bArr8 = new byte[bitLength];
            System.arraycopy(b10, i11, bArr8, 0, bitLength);
            byte[] bArr9 = new byte[i10];
            System.arraycopy(b10, bitLength + i11, bArr9, 0, i10);
            byte[] b11 = f.b((h) this.f101584c, g.f(this.f101586e, bArr9), a.b(this.f101585d, this.f101587f, bArr8)).b();
            return i11 > 0 ? org.bouncycastle.pqc.math.linearalgebra.c.b(bArr7, b11) : b11;
        }
        throw new IllegalStateException("cipher initialised for decryption");
    }

    public byte[] c(byte[] bArr) throws InvalidCipherTextException {
        byte[] bArr2;
        if (!this.f101588g) {
            int i10 = this.f101585d >> 3;
            if (bArr.length >= i10) {
                int e10 = this.f101582a.e();
                int i11 = this.f101586e >> 3;
                int bitLength = (u.a(this.f101585d, this.f101587f).bitLength() - 1) >> 3;
                int length = bArr.length - i10;
                if (length > 0) {
                    byte[][] k10 = org.bouncycastle.pqc.math.linearalgebra.c.k(bArr, length);
                    bArr2 = k10[0];
                    bArr = k10[1];
                } else {
                    bArr2 = new byte[0];
                }
                g[] a10 = f.a((g) this.f101584c, g.f(this.f101585d, bArr));
                byte[] b10 = a10[0].b();
                g gVar = a10[1];
                if (b10.length > i11) {
                    b10 = org.bouncycastle.pqc.math.linearalgebra.c.m(b10, 0, i11);
                }
                byte[] a11 = a.a(this.f101585d, this.f101587f, gVar);
                if (a11.length < bitLength) {
                    byte[] bArr3 = new byte[bitLength];
                    System.arraycopy(a11, 0, bArr3, bitLength - a11.length, a11.length);
                    a11 = bArr3;
                }
                byte[] b11 = org.bouncycastle.pqc.math.linearalgebra.c.b(org.bouncycastle.pqc.math.linearalgebra.c.b(bArr2, a11), b10);
                int length2 = b11.length - e10;
                byte[][] k11 = org.bouncycastle.pqc.math.linearalgebra.c.k(b11, e10);
                byte[] bArr4 = k11[0];
                byte[] bArr5 = k11[1];
                byte[] bArr6 = new byte[this.f101582a.e()];
                this.f101582a.update(bArr5, 0, bArr5.length);
                this.f101582a.doFinal(bArr6, 0);
                for (int i12 = e10 - 1; i12 >= 0; i12--) {
                    bArr6[i12] = (byte) (bArr6[i12] ^ bArr4[i12]);
                }
                c cVar = new c(new c0());
                cVar.a(bArr6);
                byte[] bArr7 = new byte[length2];
                cVar.b(bArr7);
                for (int i13 = length2 - 1; i13 >= 0; i13--) {
                    bArr7[i13] = (byte) (bArr7[i13] ^ bArr5[i13]);
                }
                byte[] bArr8 = f101581j;
                byte[][] k12 = org.bouncycastle.pqc.math.linearalgebra.c.k(bArr7, length2 - bArr8.length);
                byte[] bArr9 = k12[0];
                if (org.bouncycastle.pqc.math.linearalgebra.c.g(k12[1], bArr8)) {
                    return bArr9;
                }
                throw new InvalidCipherTextException("Bad Padding: invalid ciphertext");
            }
            throw new InvalidCipherTextException("Bad Padding: Ciphertext too short.");
        }
        throw new IllegalStateException("cipher initialised for decryption");
    }

    public int d(d dVar) {
        if (dVar instanceof h) {
            return ((h) dVar).i();
        }
        if (dVar instanceof g) {
            return ((g) dVar).k();
        }
        throw new IllegalArgumentException("unsupported type");
    }
}
