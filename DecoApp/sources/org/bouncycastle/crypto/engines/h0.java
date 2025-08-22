package org.bouncycastle.crypto.engines;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.a0;
import org.bouncycastle.crypto.e;
import org.bouncycastle.crypto.generators.u;
import org.bouncycastle.crypto.h;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.c;
import org.bouncycastle.crypto.params.g1;
import org.bouncycastle.crypto.params.h1;
import org.bouncycastle.crypto.params.m1;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.v1;
import org.bouncycastle.crypto.q;
import org.bouncycastle.crypto.z;
import org.bouncycastle.util.a;
import org.bouncycastle.util.b;
import org.bouncycastle.util.o;

public class h0 {

    /* renamed from: a  reason: collision with root package name */
    e f49823a;

    /* renamed from: b  reason: collision with root package name */
    q f49824b;

    /* renamed from: c  reason: collision with root package name */
    a0 f49825c;

    /* renamed from: d  reason: collision with root package name */
    h f49826d;

    /* renamed from: e  reason: collision with root package name */
    byte[] f49827e;

    /* renamed from: f  reason: collision with root package name */
    boolean f49828f;

    /* renamed from: g  reason: collision with root package name */
    k f49829g;

    /* renamed from: h  reason: collision with root package name */
    k f49830h;

    /* renamed from: i  reason: collision with root package name */
    g1 f49831i;

    /* renamed from: j  reason: collision with root package name */
    byte[] f49832j;

    /* renamed from: k  reason: collision with root package name */
    private u f49833k;

    /* renamed from: l  reason: collision with root package name */
    private z f49834l;

    /* renamed from: m  reason: collision with root package name */
    private byte[] f49835m;

    public h0(e eVar, q qVar, a0 a0Var) {
        this.f49823a = eVar;
        this.f49824b = qVar;
        this.f49825c = a0Var;
        this.f49827e = new byte[a0Var.c()];
        this.f49826d = null;
    }

    public h0(e eVar, q qVar, a0 a0Var, h hVar) {
        this.f49823a = eVar;
        this.f49824b = qVar;
        this.f49825c = a0Var;
        this.f49827e = new byte[a0Var.c()];
        this.f49826d = hVar;
    }

    private byte[] a(byte[] bArr, int i10, int i11) throws InvalidCipherTextException {
        byte[] bArr2;
        byte[] bArr3;
        int i12;
        if (i11 >= this.f49832j.length + this.f49825c.c()) {
            if (this.f49826d == null) {
                int length = (i11 - this.f49832j.length) - this.f49825c.c();
                byte[] bArr4 = new byte[length];
                int c10 = this.f49831i.c() / 8;
                bArr2 = new byte[c10];
                int i13 = length + c10;
                byte[] bArr5 = new byte[i13];
                this.f49824b.b(bArr5, 0, i13);
                if (this.f49832j.length != 0) {
                    System.arraycopy(bArr5, 0, bArr2, 0, c10);
                    System.arraycopy(bArr5, c10, bArr4, 0, length);
                } else {
                    System.arraycopy(bArr5, 0, bArr4, 0, length);
                    System.arraycopy(bArr5, length, bArr2, 0, c10);
                }
                bArr3 = new byte[length];
                for (int i14 = 0; i14 != length; i14++) {
                    bArr3[i14] = (byte) (bArr[(this.f49832j.length + i10) + i14] ^ bArr4[i14]);
                }
                i12 = 0;
            } else {
                int d10 = ((h1) this.f49831i).d() / 8;
                byte[] bArr6 = new byte[d10];
                int c11 = this.f49831i.c() / 8;
                bArr2 = new byte[c11];
                int i15 = d10 + c11;
                byte[] bArr7 = new byte[i15];
                this.f49824b.b(bArr7, 0, i15);
                System.arraycopy(bArr7, 0, bArr6, 0, d10);
                System.arraycopy(bArr7, d10, bArr2, 0, c11);
                k n1Var = new n1(bArr6);
                byte[] bArr8 = this.f49835m;
                if (bArr8 != null) {
                    n1Var = new v1(n1Var, bArr8);
                }
                this.f49826d.f(false, n1Var);
                bArr3 = new byte[this.f49826d.c((i11 - this.f49832j.length) - this.f49825c.c())];
                h hVar = this.f49826d;
                byte[] bArr9 = this.f49832j;
                i12 = hVar.h(bArr, i10 + bArr9.length, (i11 - bArr9.length) - this.f49825c.c(), bArr3, 0);
            }
            byte[] b10 = this.f49831i.b();
            byte[] e10 = this.f49832j.length != 0 ? e(b10) : null;
            int i16 = i10 + i11;
            byte[] W = a.W(bArr, i16 - this.f49825c.c(), i16);
            int length2 = W.length;
            byte[] bArr10 = new byte[length2];
            this.f49825c.a(new n1(bArr2));
            a0 a0Var = this.f49825c;
            byte[] bArr11 = this.f49832j;
            a0Var.update(bArr, i10 + bArr11.length, (i11 - bArr11.length) - length2);
            if (b10 != null) {
                this.f49825c.update(b10, 0, b10.length);
            }
            if (this.f49832j.length != 0) {
                this.f49825c.update(e10, 0, e10.length);
            }
            this.f49825c.doFinal(bArr10, 0);
            if (a.I(W, bArr10)) {
                h hVar2 = this.f49826d;
                return hVar2 == null ? bArr3 : a.W(bArr3, 0, i12 + hVar2.a(bArr3, i12));
            }
            throw new InvalidCipherTextException("invalid MAC");
        }
        throw new InvalidCipherTextException("Length of input must be greater than the MAC and V combined");
    }

    private byte[] b(byte[] bArr, int i10, int i11) throws InvalidCipherTextException {
        byte[] bArr2;
        byte[] bArr3;
        k kVar;
        h hVar;
        if (this.f49826d == null) {
            byte[] bArr4 = new byte[i11];
            int c10 = this.f49831i.c() / 8;
            bArr2 = new byte[c10];
            int i12 = i11 + c10;
            byte[] bArr5 = new byte[i12];
            this.f49824b.b(bArr5, 0, i12);
            if (this.f49832j.length != 0) {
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
            int d10 = ((h1) this.f49831i).d() / 8;
            byte[] bArr6 = new byte[d10];
            int c11 = this.f49831i.c() / 8;
            byte[] bArr7 = new byte[c11];
            int i14 = d10 + c11;
            byte[] bArr8 = new byte[i14];
            this.f49824b.b(bArr8, 0, i14);
            System.arraycopy(bArr8, 0, bArr6, 0, d10);
            System.arraycopy(bArr8, d10, bArr7, 0, c11);
            if (this.f49835m != null) {
                hVar = this.f49826d;
                kVar = new v1(new n1(bArr6), this.f49835m);
            } else {
                hVar = this.f49826d;
                kVar = new n1(bArr6);
            }
            hVar.f(true, kVar);
            bArr3 = new byte[this.f49826d.c(i11)];
            int h10 = this.f49826d.h(bArr, i10, i11, bArr3, 0);
            i11 = h10 + this.f49826d.a(bArr3, h10);
            bArr2 = bArr7;
        }
        byte[] b10 = this.f49831i.b();
        byte[] e10 = this.f49832j.length != 0 ? e(b10) : null;
        int c12 = this.f49825c.c();
        byte[] bArr9 = new byte[c12];
        this.f49825c.a(new n1(bArr2));
        this.f49825c.update(bArr3, 0, bArr3.length);
        if (b10 != null) {
            this.f49825c.update(b10, 0, b10.length);
        }
        if (this.f49832j.length != 0) {
            this.f49825c.update(e10, 0, e10.length);
        }
        this.f49825c.doFinal(bArr9, 0);
        byte[] bArr10 = this.f49832j;
        byte[] bArr11 = new byte[(bArr10.length + i11 + c12)];
        System.arraycopy(bArr10, 0, bArr11, 0, bArr10.length);
        System.arraycopy(bArr3, 0, bArr11, this.f49832j.length, i11);
        System.arraycopy(bArr9, 0, bArr11, this.f49832j.length + i11, c12);
        return bArr11;
    }

    private void c(k kVar) {
        if (kVar instanceof v1) {
            v1 v1Var = (v1) kVar;
            this.f49835m = v1Var.a();
            kVar = v1Var.b();
        } else {
            this.f49835m = null;
        }
        this.f49831i = (g1) kVar;
    }

    public h d() {
        return this.f49826d;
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
        return this.f49825c;
    }

    public void g(c cVar, k kVar, z zVar) {
        this.f49828f = false;
        this.f49829g = cVar;
        this.f49834l = zVar;
        c(kVar);
    }

    public void h(c cVar, k kVar, u uVar) {
        this.f49828f = true;
        this.f49830h = cVar;
        this.f49833k = uVar;
        c(kVar);
    }

    public void i(boolean z10, k kVar, k kVar2, k kVar3) {
        this.f49828f = z10;
        this.f49829g = kVar;
        this.f49830h = kVar2;
        this.f49832j = new byte[0];
        c(kVar3);
    }

    public byte[] j(byte[] bArr, int i10, int i11) throws InvalidCipherTextException {
        if (this.f49828f) {
            u uVar = this.f49833k;
            if (uVar != null) {
                org.bouncycastle.crypto.u a10 = uVar.a();
                this.f49829g = a10.b().a();
                this.f49832j = a10.a();
            }
        } else if (this.f49834l != null) {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr, i10, i11);
            try {
                this.f49830h = this.f49834l.a(byteArrayInputStream);
                this.f49832j = a.W(bArr, i10, (i11 - byteArrayInputStream.available()) + i10);
            } catch (IOException e10) {
                throw new InvalidCipherTextException("unable to recover ephemeral public key: " + e10.getMessage(), e10);
            } catch (IllegalArgumentException e11) {
                throw new InvalidCipherTextException("unable to recover ephemeral public key: " + e11.getMessage(), e11);
            }
        }
        this.f49823a.a(this.f49829g);
        byte[] b10 = b.b(this.f49823a.b(), this.f49823a.c(this.f49830h));
        byte[] bArr2 = this.f49832j;
        if (bArr2.length != 0) {
            byte[] B = a.B(bArr2, b10);
            a.d0(b10, (byte) 0);
            b10 = B;
        }
        try {
            this.f49824b.a(new m1(b10, this.f49831i.a()));
            return this.f49828f ? b(bArr, i10, i11) : a(bArr, i10, i11);
        } finally {
            a.d0(b10, (byte) 0);
        }
    }
}
