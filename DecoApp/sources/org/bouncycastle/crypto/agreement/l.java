package org.bouncycastle.crypto.agreement;

import java.math.BigInteger;
import org.bouncycastle.crypto.digests.k0;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.g0;
import org.bouncycastle.crypto.params.g2;
import org.bouncycastle.crypto.params.h2;
import org.bouncycastle.crypto.params.l0;
import org.bouncycastle.crypto.params.u1;
import org.bouncycastle.crypto.s;
import org.bouncycastle.math.ec.c;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.math.ec.i;
import org.bouncycastle.util.a;
import org.bouncycastle.util.m;
import org.bouncycastle.util.o;

public class l {

    /* renamed from: a  reason: collision with root package name */
    private final s f34114a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f34115b;

    /* renamed from: c  reason: collision with root package name */
    private l0 f34116c;

    /* renamed from: d  reason: collision with root package name */
    private i f34117d;

    /* renamed from: e  reason: collision with root package name */
    private i f34118e;

    /* renamed from: f  reason: collision with root package name */
    private g0 f34119f;

    /* renamed from: g  reason: collision with root package name */
    private int f34120g;

    /* renamed from: h  reason: collision with root package name */
    private l0 f34121h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f34122i;

    public l() {
        this(new k0());
    }

    public l(s sVar) {
        this.f34114a = sVar;
    }

    private byte[] a(s sVar, i iVar, byte[] bArr) {
        sVar.update((byte) 2);
        c(sVar, iVar.g());
        sVar.update(bArr, 0, bArr.length);
        return i();
    }

    private byte[] b(s sVar, i iVar, byte[] bArr) {
        sVar.update((byte) 3);
        c(sVar, iVar.g());
        sVar.update(bArr, 0, bArr.length);
        return i();
    }

    private void c(s sVar, f fVar) {
        byte[] e10 = fVar.e();
        sVar.update(e10, 0, e10.length);
    }

    private void d(s sVar, byte[] bArr) {
        int length = bArr.length * 8;
        sVar.update((byte) (length >>> 8));
        sVar.update((byte) length);
        sVar.update(bArr, 0, bArr.length);
    }

    private byte[] e(s sVar, i iVar, byte[] bArr, byte[] bArr2, i iVar2, i iVar3) {
        c(sVar, iVar.f());
        sVar.update(bArr, 0, bArr.length);
        sVar.update(bArr2, 0, bArr2.length);
        c(sVar, iVar2.f());
        c(sVar, iVar2.g());
        c(sVar, iVar3.f());
        c(sVar, iVar3.g());
        return i();
    }

    private i h(h2 h2Var) {
        g0 f10 = this.f34116c.f();
        i a10 = c.a(f10.a(), h2Var.b().g());
        i a11 = c.a(f10.a(), h2Var.a().g());
        BigInteger m10 = m(this.f34118e.f().v());
        BigInteger m11 = m(a11.f().v());
        BigInteger mod = this.f34119f.c().multiply(this.f34116c.g().add(m10.multiply(this.f34121h.g()))).mod(this.f34119f.e());
        return c.v(a10, mod, a11, mod.multiply(m11).mod(this.f34119f.e())).B();
    }

    private byte[] i() {
        byte[] bArr = new byte[this.f34114a.e()];
        this.f34114a.doFinal(bArr, 0);
        return bArr;
    }

    private byte[] j(s sVar, byte[] bArr, i iVar) {
        d(sVar, bArr);
        c(sVar, this.f34119f.a().o());
        c(sVar, this.f34119f.a().q());
        c(sVar, this.f34119f.b().f());
        c(sVar, this.f34119f.b().g());
        c(sVar, iVar.f());
        c(sVar, iVar.g());
        return i();
    }

    private byte[] l(i iVar, byte[] bArr, byte[] bArr2, int i10) {
        m mVar;
        m mVar2;
        int e10 = this.f34114a.e();
        byte[] bArr3 = new byte[Math.max(4, e10)];
        int i11 = (i10 + 7) / 8;
        byte[] bArr4 = new byte[i11];
        s sVar = this.f34114a;
        if (sVar instanceof m) {
            c(sVar, iVar.f());
            c(this.f34114a, iVar.g());
            this.f34114a.update(bArr, 0, bArr.length);
            this.f34114a.update(bArr2, 0, bArr2.length);
            mVar2 = (m) this.f34114a;
            mVar = mVar2.copy();
        } else {
            mVar2 = null;
            mVar = null;
        }
        int i12 = 0;
        int i13 = 0;
        while (i12 < i11) {
            if (mVar2 != null) {
                mVar2.i(mVar);
            } else {
                c(this.f34114a, iVar.f());
                c(this.f34114a, iVar.g());
                this.f34114a.update(bArr, 0, bArr.length);
                this.f34114a.update(bArr2, 0, bArr2.length);
            }
            i13++;
            o.h(i13, bArr3, 0);
            this.f34114a.update(bArr3, 0, 4);
            this.f34114a.doFinal(bArr3, 0);
            int min = Math.min(e10, i11 - i12);
            System.arraycopy(bArr3, 0, bArr4, i12, min);
            i12 += min;
        }
        return bArr4;
    }

    private BigInteger m(BigInteger bigInteger) {
        return bigInteger.and(BigInteger.valueOf(1).shiftLeft(this.f34120g).subtract(BigInteger.valueOf(1))).setBit(this.f34120g);
    }

    public byte[] f(int i10, k kVar) {
        byte[] bArr;
        h2 h2Var;
        if (kVar instanceof u1) {
            u1 u1Var = (u1) kVar;
            h2Var = (h2) u1Var.b();
            bArr = u1Var.a();
        } else {
            h2Var = (h2) kVar;
            bArr = new byte[0];
        }
        byte[] j10 = j(this.f34114a, this.f34115b, this.f34117d);
        byte[] j11 = j(this.f34114a, bArr, h2Var.b().g());
        i h10 = h(h2Var);
        return this.f34122i ? l(h10, j10, j11, i10) : l(h10, j11, j10, i10);
    }

    public byte[][] g(int i10, byte[] bArr, k kVar) {
        h2 h2Var;
        byte[] bArr2;
        int i11 = i10;
        byte[] bArr3 = bArr;
        k kVar2 = kVar;
        if (kVar2 instanceof u1) {
            u1 u1Var = (u1) kVar2;
            h2Var = (h2) u1Var.b();
            bArr2 = u1Var.a();
        } else {
            h2Var = (h2) kVar2;
            bArr2 = new byte[0];
        }
        if (!this.f34122i || bArr3 != null) {
            byte[] j10 = j(this.f34114a, this.f34115b, this.f34117d);
            byte[] j11 = j(this.f34114a, bArr2, h2Var.b().g());
            i h10 = h(h2Var);
            if (this.f34122i) {
                byte[] l10 = l(h10, j10, j11, i11);
                byte[] e10 = e(this.f34114a, h10, j10, j11, this.f34118e, h2Var.a().g());
                if (a.I(a(this.f34114a, h10, e10), bArr3)) {
                    return new byte[][]{l10, b(this.f34114a, h10, e10)};
                }
                throw new IllegalStateException("confirmation tag mismatch");
            }
            byte[] l11 = l(h10, j11, j10, i11);
            byte[] e11 = e(this.f34114a, h10, j11, j10, h2Var.a().g(), this.f34118e);
            return new byte[][]{l11, a(this.f34114a, h10, e11), b(this.f34114a, h10, e11)};
        }
        throw new IllegalArgumentException("if initiating, confirmationTag must be set");
    }

    public void k(k kVar) {
        g2 g2Var;
        if (kVar instanceof u1) {
            u1 u1Var = (u1) kVar;
            g2Var = (g2) u1Var.b();
            this.f34115b = u1Var.a();
        } else {
            g2Var = (g2) kVar;
            this.f34115b = new byte[0];
        }
        this.f34122i = g2Var.e();
        this.f34116c = g2Var.c();
        this.f34121h = g2Var.a();
        this.f34119f = this.f34116c.f();
        this.f34117d = g2Var.d();
        this.f34118e = g2Var.b();
        this.f34120g = (this.f34119f.a().v() / 2) - 1;
    }
}
