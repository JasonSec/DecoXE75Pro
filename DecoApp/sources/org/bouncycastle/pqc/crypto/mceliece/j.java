package org.bouncycastle.pqc.crypto.mceliece;

import java.security.SecureRandom;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.digests.c0;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.crypto.s;
import org.bouncycastle.pqc.math.linearalgebra.c;
import org.bouncycastle.pqc.math.linearalgebra.g;
import zo.e;

public class j implements e {

    /* renamed from: h  reason: collision with root package name */
    public static final String f101560h = "1.3.6.1.4.1.8301.3.1.3.4.2.1";

    /* renamed from: i  reason: collision with root package name */
    private static final String f101561i = "SHA1PRNG";

    /* renamed from: a  reason: collision with root package name */
    private s f101562a;

    /* renamed from: b  reason: collision with root package name */
    private SecureRandom f101563b;

    /* renamed from: c  reason: collision with root package name */
    private int f101564c;

    /* renamed from: d  reason: collision with root package name */
    private int f101565d;

    /* renamed from: e  reason: collision with root package name */
    private int f101566e;

    /* renamed from: f  reason: collision with root package name */
    d f101567f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f101568g;

    private void e(g gVar) {
        this.f101562a = s.a(gVar.f());
        this.f101564c = gVar.k();
        this.f101566e = gVar.n();
    }

    private void f(h hVar) {
        this.f101562a = s.a(hVar.f());
        this.f101564c = hVar.i();
        this.f101565d = hVar.h();
        this.f101566e = hVar.j();
    }

    public void a(boolean z10, k kVar) {
        this.f101568g = z10;
        if (!z10) {
            g gVar = (g) kVar;
            this.f101567f = gVar;
            e(gVar);
        } else if (kVar instanceof w1) {
            w1 w1Var = (w1) kVar;
            this.f101563b = w1Var.b();
            h hVar = (h) w1Var.a();
            this.f101567f = hVar;
            f(hVar);
        } else {
            this.f101563b = n.f();
            h hVar2 = (h) kVar;
            this.f101567f = hVar2;
            f(hVar2);
        }
    }

    public byte[] b(byte[] bArr) {
        if (this.f101568g) {
            g gVar = new g(this.f101565d, this.f101563b);
            byte[] b10 = gVar.b();
            byte[] b11 = c.b(b10, bArr);
            this.f101562a.update(b11, 0, b11.length);
            byte[] bArr2 = new byte[this.f101562a.e()];
            this.f101562a.doFinal(bArr2, 0);
            byte[] b12 = f.b((h) this.f101567f, gVar, a.b(this.f101564c, this.f101566e, bArr2)).b();
            org.bouncycastle.crypto.prng.c cVar = new org.bouncycastle.crypto.prng.c(new c0());
            cVar.a(b10);
            byte[] bArr3 = new byte[bArr.length];
            cVar.b(bArr3);
            for (int i10 = 0; i10 < bArr.length; i10++) {
                bArr3[i10] = (byte) (bArr3[i10] ^ bArr[i10]);
            }
            return c.b(b12, bArr3);
        }
        throw new IllegalStateException("cipher initialised for decryption");
    }

    public byte[] c(byte[] bArr) throws InvalidCipherTextException {
        if (!this.f101568g) {
            int i10 = (this.f101564c + 7) >> 3;
            int length = bArr.length - i10;
            byte[][] k10 = c.k(bArr, i10);
            byte[] bArr2 = k10[0];
            byte[] bArr3 = k10[1];
            g[] a10 = f.a((g) this.f101567f, g.f(this.f101564c, bArr2));
            byte[] b10 = a10[0].b();
            g gVar = a10[1];
            org.bouncycastle.crypto.prng.c cVar = new org.bouncycastle.crypto.prng.c(new c0());
            cVar.a(b10);
            byte[] bArr4 = new byte[length];
            cVar.b(bArr4);
            for (int i11 = 0; i11 < length; i11++) {
                bArr4[i11] = (byte) (bArr4[i11] ^ bArr3[i11]);
            }
            byte[] b11 = c.b(b10, bArr4);
            byte[] bArr5 = new byte[this.f101562a.e()];
            this.f101562a.update(b11, 0, b11.length);
            this.f101562a.doFinal(bArr5, 0);
            if (a.b(this.f101564c, this.f101566e, bArr5).equals(gVar)) {
                return bArr4;
            }
            throw new InvalidCipherTextException("Bad Padding: invalid ciphertext");
        }
        throw new IllegalStateException("cipher initialised for decryption");
    }

    public int d(d dVar) throws IllegalArgumentException {
        if (dVar instanceof h) {
            return ((h) dVar).i();
        }
        if (dVar instanceof g) {
            return ((g) dVar).k();
        }
        throw new IllegalArgumentException("unsupported type");
    }
}
