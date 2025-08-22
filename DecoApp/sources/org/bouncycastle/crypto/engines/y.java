package org.bouncycastle.crypto.engines;

import androidx.core.view.e0;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.a0;
import org.bouncycastle.crypto.e;
import org.bouncycastle.crypto.generators.u;
import org.bouncycastle.crypto.h;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.c;
import org.bouncycastle.crypto.params.g1;
import org.bouncycastle.crypto.params.h1;
import org.bouncycastle.crypto.params.i1;
import org.bouncycastle.crypto.params.m1;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.v1;
import org.bouncycastle.crypto.q;
import org.bouncycastle.crypto.r;
import org.bouncycastle.crypto.s;
import org.bouncycastle.crypto.t;
import org.bouncycastle.crypto.z;
import org.bouncycastle.util.b;
import org.bouncycastle.util.o;

public class y {

    /* renamed from: a  reason: collision with root package name */
    e f50257a;

    /* renamed from: b  reason: collision with root package name */
    q f50258b;

    /* renamed from: c  reason: collision with root package name */
    a0 f50259c;

    /* renamed from: d  reason: collision with root package name */
    h f50260d;

    /* renamed from: e  reason: collision with root package name */
    byte[] f50261e;

    /* renamed from: f  reason: collision with root package name */
    byte[] f50262f;

    /* renamed from: g  reason: collision with root package name */
    boolean f50263g;

    /* renamed from: h  reason: collision with root package name */
    k f50264h;

    /* renamed from: i  reason: collision with root package name */
    k f50265i;

    /* renamed from: j  reason: collision with root package name */
    g1 f50266j;

    /* renamed from: k  reason: collision with root package name */
    byte[] f50267k;

    /* renamed from: l  reason: collision with root package name */
    private u f50268l;

    /* renamed from: m  reason: collision with root package name */
    private z f50269m;

    /* renamed from: n  reason: collision with root package name */
    private byte[] f50270n;

    public static class a implements t {

        /* renamed from: a  reason: collision with root package name */
        private int f50271a;

        /* renamed from: b  reason: collision with root package name */
        private s f50272b;

        /* renamed from: c  reason: collision with root package name */
        private byte[] f50273c;

        /* renamed from: d  reason: collision with root package name */
        private byte[] f50274d;

        public a(int i10, s sVar) {
            this.f50271a = i10;
            this.f50272b = sVar;
        }

        public void a(r rVar) {
            if (rVar instanceof m1) {
                m1 m1Var = (m1) rVar;
                this.f50273c = m1Var.b();
                this.f50274d = m1Var.a();
            } else if (rVar instanceof i1) {
                this.f50273c = ((i1) rVar).a();
                this.f50274d = null;
            } else {
                throw new IllegalArgumentException("KDF parameters required for generator");
            }
        }

        public int b(byte[] bArr, int i10, int i11) throws DataLengthException, IllegalArgumentException {
            byte[] bArr2 = bArr;
            int i12 = i11;
            int i13 = i10;
            if (bArr2.length - i12 >= i13) {
                long j10 = (long) i12;
                int e10 = this.f50272b.e();
                if (j10 <= 8589934591L) {
                    long j11 = (long) e10;
                    int i14 = (int) (((j10 + j11) - 1) / j11);
                    byte[] bArr3 = new byte[this.f50272b.e()];
                    int i15 = 4;
                    byte[] bArr4 = new byte[4];
                    o.h(this.f50271a, bArr4, 0);
                    int i16 = this.f50271a & e0.f9840u;
                    int i17 = 0;
                    while (i17 < i14) {
                        this.f50272b.update(bArr4, 0, i15);
                        s sVar = this.f50272b;
                        byte[] bArr5 = this.f50273c;
                        sVar.update(bArr5, 0, bArr5.length);
                        byte[] bArr6 = this.f50274d;
                        if (bArr6 != null) {
                            this.f50272b.update(bArr6, 0, bArr6.length);
                        }
                        this.f50272b.doFinal(bArr3, 0);
                        if (i12 > e10) {
                            System.arraycopy(bArr3, 0, bArr2, i13, e10);
                            i13 += e10;
                            i12 -= e10;
                        } else {
                            System.arraycopy(bArr3, 0, bArr2, i13, i12);
                        }
                        byte b10 = (byte) (bArr4[3] + 1);
                        bArr4[3] = b10;
                        if (b10 == 0) {
                            i16 += 256;
                            o.h(i16, bArr4, 0);
                        }
                        i17++;
                        i15 = 4;
                    }
                    this.f50272b.reset();
                    return (int) j10;
                }
                throw new IllegalArgumentException("output length too large");
            }
            throw new OutputLengthException("output buffer too small");
        }

        public s c() {
            return this.f50272b;
        }
    }

    public y(e eVar, q qVar, a0 a0Var, byte[] bArr) {
        this.f50257a = eVar;
        this.f50258b = qVar;
        this.f50259c = a0Var;
        this.f50261e = new byte[a0Var.c()];
        this.f50262f = bArr;
        this.f50260d = null;
    }

    public y(e eVar, q qVar, a0 a0Var, byte[] bArr, h hVar) {
        this.f50257a = eVar;
        this.f50258b = qVar;
        this.f50259c = a0Var;
        this.f50261e = new byte[a0Var.c()];
        this.f50262f = bArr;
        this.f50260d = hVar;
    }

    private byte[] a(byte[] bArr, int i10, int i11) throws InvalidCipherTextException {
        byte[] bArr2;
        byte[] bArr3;
        int i12;
        if (i11 >= this.f50267k.length + this.f50259c.c()) {
            if (this.f50260d == null) {
                int length = (i11 - this.f50267k.length) - this.f50259c.c();
                byte[] bArr4 = new byte[length];
                int c10 = this.f50266j.c() / 8;
                bArr2 = new byte[c10];
                int i13 = length + c10;
                byte[] bArr5 = new byte[i13];
                this.f50258b.b(bArr5, 0, i13);
                if (this.f50267k.length != 0) {
                    System.arraycopy(bArr5, 0, bArr2, 0, c10);
                    System.arraycopy(bArr5, c10, bArr4, 0, length);
                } else {
                    System.arraycopy(bArr5, 0, bArr4, 0, length);
                    System.arraycopy(bArr5, length, bArr2, 0, c10);
                }
                bArr3 = new byte[length];
                for (int i14 = 0; i14 != length; i14++) {
                    bArr3[i14] = (byte) (bArr[(this.f50267k.length + i10) + i14] ^ bArr4[i14]);
                }
                i12 = 0;
            } else {
                int d10 = ((h1) this.f50266j).d() / 8;
                byte[] bArr6 = new byte[d10];
                int c11 = this.f50266j.c() / 8;
                bArr2 = new byte[c11];
                int i15 = d10 + c11;
                byte[] bArr7 = new byte[i15];
                this.f50258b.b(bArr7, 0, i15);
                System.arraycopy(bArr7, 0, bArr6, 0, d10);
                System.arraycopy(bArr7, d10, bArr2, 0, c11);
                k n1Var = new n1(bArr6);
                byte[] bArr8 = this.f50270n;
                if (bArr8 != null) {
                    n1Var = new v1(n1Var, bArr8);
                }
                this.f50260d.f(false, n1Var);
                bArr3 = new byte[this.f50260d.c((i11 - this.f50267k.length) - this.f50259c.c())];
                h hVar = this.f50260d;
                byte[] bArr9 = this.f50267k;
                i12 = hVar.h(bArr, i10 + bArr9.length, (i11 - bArr9.length) - this.f50259c.c(), bArr3, 0);
            }
            byte[] b10 = this.f50266j.b();
            byte[] e10 = this.f50267k.length != 0 ? e(b10) : null;
            int i16 = i10 + i11;
            byte[] W = org.bouncycastle.util.a.W(bArr, i16 - this.f50259c.c(), i16);
            int length2 = W.length;
            byte[] bArr10 = new byte[length2];
            org.bouncycastle.crypto.digests.e0 e0Var = new org.bouncycastle.crypto.digests.e0();
            byte[] bArr11 = new byte[e0Var.e()];
            e0Var.reset();
            e0Var.update(bArr2, 0, bArr2.length);
            e0Var.doFinal(bArr11, 0);
            this.f50259c.a(new n1(bArr11));
            a0 a0Var = this.f50259c;
            byte[] bArr12 = this.f50270n;
            a0Var.update(bArr12, 0, bArr12.length);
            a0 a0Var2 = this.f50259c;
            byte[] bArr13 = this.f50267k;
            a0Var2.update(bArr, i10 + bArr13.length, (i11 - bArr13.length) - length2);
            if (b10 != null) {
                this.f50259c.update(b10, 0, b10.length);
            }
            if (this.f50267k.length != 0) {
                this.f50259c.update(e10, 0, e10.length);
            }
            a0 a0Var3 = this.f50259c;
            byte[] bArr14 = this.f50262f;
            a0Var3.update(bArr14, 0, bArr14.length);
            this.f50259c.doFinal(bArr10, 0);
            if (org.bouncycastle.util.a.I(W, bArr10)) {
                h hVar2 = this.f50260d;
                return hVar2 == null ? bArr3 : org.bouncycastle.util.a.W(bArr3, 0, i12 + hVar2.a(bArr3, i12));
            }
            throw new InvalidCipherTextException("invalid MAC");
        }
        throw new InvalidCipherTextException("length of input must be greater than the MAC and V combined");
    }

    private byte[] b(byte[] bArr, int i10, int i11) throws InvalidCipherTextException {
        byte[] bArr2;
        byte[] bArr3;
        k kVar;
        h hVar;
        if (this.f50260d == null) {
            byte[] bArr4 = new byte[i11];
            int c10 = this.f50266j.c() / 8;
            bArr2 = new byte[c10];
            int i12 = i11 + c10;
            byte[] bArr5 = new byte[i12];
            this.f50258b.b(bArr5, 0, i12);
            if (this.f50267k.length != 0) {
                System.arraycopy(bArr5, 0, bArr2, 0, c10);
                System.arraycopy(bArr5, c10, bArr4, 0, i11);
            } else {
                System.arraycopy(bArr5, 0, bArr4, 0, i11);
                System.arraycopy(bArr5, i11, bArr2, 0, c10);
            }
            bArr3 = new byte[i11];
            for (int i13 = 0; i13 != i11; i13++) {
                bArr3[i13] = (byte) (bArr[i10 + i13] ^ bArr4[i13]);
            }
        } else {
            int d10 = ((h1) this.f50266j).d() / 8;
            byte[] bArr6 = new byte[d10];
            int c11 = this.f50266j.c() / 8;
            byte[] bArr7 = new byte[c11];
            int i14 = d10 + c11;
            byte[] bArr8 = new byte[i14];
            this.f50258b.b(bArr8, 0, i14);
            System.arraycopy(bArr8, 0, bArr6, 0, d10);
            System.arraycopy(bArr8, d10, bArr7, 0, c11);
            if (this.f50270n != null) {
                hVar = this.f50260d;
                kVar = new v1(new n1(bArr6), this.f50270n);
            } else {
                hVar = this.f50260d;
                kVar = new n1(bArr6);
            }
            hVar.f(true, kVar);
            bArr3 = new byte[this.f50260d.c(i11)];
            int h10 = this.f50260d.h(bArr, i10, i11, bArr3, 0);
            i11 = h10 + this.f50260d.a(bArr3, h10);
            bArr2 = bArr7;
        }
        byte[] b10 = this.f50266j.b();
        byte[] e10 = this.f50267k.length != 0 ? e(b10) : null;
        int c12 = this.f50259c.c();
        byte[] bArr9 = new byte[c12];
        org.bouncycastle.crypto.digests.e0 e0Var = new org.bouncycastle.crypto.digests.e0();
        byte[] bArr10 = new byte[e0Var.e()];
        e0Var.reset();
        e0Var.update(bArr2, 0, bArr2.length);
        e0Var.doFinal(bArr10, 0);
        this.f50259c.a(new n1(bArr10));
        a0 a0Var = this.f50259c;
        byte[] bArr11 = this.f50270n;
        a0Var.update(bArr11, 0, bArr11.length);
        this.f50259c.update(bArr3, 0, bArr3.length);
        if (b10 != null) {
            this.f50259c.update(b10, 0, b10.length);
        }
        if (this.f50267k.length != 0) {
            this.f50259c.update(e10, 0, e10.length);
        }
        a0 a0Var2 = this.f50259c;
        byte[] bArr12 = this.f50262f;
        a0Var2.update(bArr12, 0, bArr12.length);
        this.f50259c.doFinal(bArr9, 0);
        byte[] bArr13 = this.f50267k;
        byte[] bArr14 = new byte[(bArr13.length + i11 + c12)];
        System.arraycopy(bArr13, 0, bArr14, 0, bArr13.length);
        System.arraycopy(bArr3, 0, bArr14, this.f50267k.length, i11);
        System.arraycopy(bArr9, 0, bArr14, this.f50267k.length + i11, c12);
        return bArr14;
    }

    private void c(k kVar) {
        if (kVar instanceof v1) {
            v1 v1Var = (v1) kVar;
            this.f50270n = v1Var.a();
            kVar = v1Var.b();
        } else {
            this.f50270n = null;
        }
        this.f50266j = (g1) kVar;
    }

    public h d() {
        return this.f50260d;
    }

    /* access modifiers changed from: protected */
    public byte[] e(byte[] bArr) {
        byte[] bArr2 = new byte[8];
        if (bArr != null) {
            o.z(((long) bArr.length) * 8, bArr2, 0);
        }
        return bArr2;
    }

    public a0 f() {
        return this.f50259c;
    }

    public void g(c cVar, k kVar, z zVar) {
        this.f50263g = false;
        this.f50264h = cVar;
        this.f50269m = zVar;
        c(kVar);
    }

    public void h(c cVar, k kVar, u uVar) {
        this.f50263g = true;
        this.f50265i = cVar;
        this.f50268l = uVar;
        c(kVar);
    }

    public void i(boolean z10, k kVar, k kVar2, k kVar3) {
        this.f50263g = z10;
        this.f50264h = kVar;
        this.f50265i = kVar2;
        this.f50267k = new byte[0];
        c(kVar3);
    }

    public byte[] j(byte[] bArr, int i10, int i11) throws InvalidCipherTextException {
        if (this.f50263g) {
            u uVar = this.f50268l;
            if (uVar != null) {
                org.bouncycastle.crypto.u a10 = uVar.a();
                this.f50264h = a10.b().a();
                this.f50267k = a10.a();
            }
        } else if (this.f50269m != null) {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr, i10, i11);
            try {
                this.f50265i = this.f50269m.a(byteArrayInputStream);
                this.f50267k = org.bouncycastle.util.a.W(bArr, i10, (i11 - byteArrayInputStream.available()) + i10);
            } catch (IOException e10) {
                throw new InvalidCipherTextException("unable to recover ephemeral public key: " + e10.getMessage(), e10);
            } catch (IllegalArgumentException e11) {
                throw new InvalidCipherTextException("unable to recover ephemeral public key: " + e11.getMessage(), e11);
            }
        }
        this.f50257a.a(this.f50264h);
        byte[] b10 = b.b(this.f50257a.b(), this.f50257a.c(this.f50265i));
        byte[] bArr2 = this.f50267k;
        if (bArr2.length != 0) {
            byte[] B = org.bouncycastle.util.a.B(bArr2, b10);
            org.bouncycastle.util.a.d0(b10, (byte) 0);
            b10 = B;
        }
        try {
            this.f50258b.a(new m1(b10, this.f50266j.a()));
            return this.f50263g ? b(bArr, i10, i11) : a(bArr, i10, i11);
        } finally {
            org.bouncycastle.util.a.d0(b10, (byte) 0);
        }
    }
}
