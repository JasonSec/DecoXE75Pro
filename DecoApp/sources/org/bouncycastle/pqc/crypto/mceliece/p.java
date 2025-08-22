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

public class p implements e {

    /* renamed from: h  reason: collision with root package name */
    public static final String f101596h = "1.3.6.1.4.1.8301.3.1.3.4.2.2";

    /* renamed from: a  reason: collision with root package name */
    private s f101597a;

    /* renamed from: b  reason: collision with root package name */
    private SecureRandom f101598b;

    /* renamed from: c  reason: collision with root package name */
    private int f101599c;

    /* renamed from: d  reason: collision with root package name */
    private int f101600d;

    /* renamed from: e  reason: collision with root package name */
    private int f101601e;

    /* renamed from: f  reason: collision with root package name */
    d f101602f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f101603g;

    private void g(g gVar) {
        this.f101597a = s.a(gVar.f());
        this.f101599c = gVar.k();
        this.f101600d = gVar.j();
        this.f101601e = gVar.n();
    }

    private void h(h hVar) {
        this.f101597a = s.a(hVar.f());
        this.f101599c = hVar.i();
        this.f101600d = hVar.h();
        this.f101601e = hVar.j();
    }

    public void a(boolean z10, k kVar) {
        this.f101603g = z10;
        if (!z10) {
            g gVar = (g) kVar;
            this.f101602f = gVar;
            g(gVar);
        } else if (kVar instanceof w1) {
            w1 w1Var = (w1) kVar;
            this.f101598b = w1Var.b();
            h hVar = (h) w1Var.a();
            this.f101602f = hVar;
            h(hVar);
        } else {
            this.f101598b = n.f();
            h hVar2 = (h) kVar;
            this.f101602f = hVar2;
            h(hVar2);
        }
    }

    public byte[] b(byte[] bArr) {
        if (this.f101603g) {
            int i10 = this.f101600d >> 3;
            byte[] bArr2 = new byte[i10];
            this.f101598b.nextBytes(bArr2);
            g gVar = new g(this.f101600d, this.f101598b);
            byte[] b10 = gVar.b();
            byte[] b11 = c.b(bArr, bArr2);
            this.f101597a.update(b11, 0, b11.length);
            byte[] bArr3 = new byte[this.f101597a.e()];
            this.f101597a.doFinal(bArr3, 0);
            byte[] b12 = f.b((h) this.f101602f, gVar, a.b(this.f101599c, this.f101601e, bArr3)).b();
            org.bouncycastle.crypto.prng.c cVar = new org.bouncycastle.crypto.prng.c(new c0());
            cVar.a(b10);
            byte[] bArr4 = new byte[(bArr.length + i10)];
            cVar.b(bArr4);
            for (int i11 = 0; i11 < bArr.length; i11++) {
                bArr4[i11] = (byte) (bArr4[i11] ^ bArr[i11]);
            }
            for (int i12 = 0; i12 < i10; i12++) {
                int length = bArr.length + i12;
                bArr4[length] = (byte) (bArr4[length] ^ bArr2[i12]);
            }
            return c.b(b12, bArr4);
        }
        throw new IllegalStateException("cipher initialised for decryption");
    }

    public byte[] c(byte[] bArr) throws InvalidCipherTextException {
        if (!this.f101603g) {
            int i10 = (this.f101599c + 7) >> 3;
            int length = bArr.length - i10;
            byte[][] k10 = c.k(bArr, i10);
            byte[] bArr2 = k10[0];
            byte[] bArr3 = k10[1];
            g[] a10 = f.a((g) this.f101602f, g.f(this.f101599c, bArr2));
            byte[] b10 = a10[0].b();
            g gVar = a10[1];
            org.bouncycastle.crypto.prng.c cVar = new org.bouncycastle.crypto.prng.c(new c0());
            cVar.a(b10);
            byte[] bArr4 = new byte[length];
            cVar.b(bArr4);
            for (int i11 = 0; i11 < length; i11++) {
                bArr4[i11] = (byte) (bArr4[i11] ^ bArr3[i11]);
            }
            this.f101597a.update(bArr4, 0, length);
            byte[] bArr5 = new byte[this.f101597a.e()];
            this.f101597a.doFinal(bArr5, 0);
            if (a.b(this.f101599c, this.f101601e, bArr5).equals(gVar)) {
                return c.k(bArr4, length - (this.f101600d >> 3))[0];
            }
            throw new InvalidCipherTextException("Bad Padding: Invalid ciphertext.");
        }
        throw new IllegalStateException("cipher initialised for decryption");
    }

    /* access modifiers changed from: protected */
    public int d(int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int e(int i10) {
        return 0;
    }

    public int f(d dVar) throws IllegalArgumentException {
        if (dVar instanceof h) {
            return ((h) dVar).i();
        }
        if (dVar instanceof g) {
            return ((g) dVar).k();
        }
        throw new IllegalArgumentException("unsupported type");
    }
}
