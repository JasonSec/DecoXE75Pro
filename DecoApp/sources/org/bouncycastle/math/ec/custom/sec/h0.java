package org.bouncycastle.math.ec.custom.sec;

import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.math.ec.i;
import vo.o;

public class h0 extends i.c {
    h0(e eVar, f fVar, f fVar2) {
        super(eVar, fVar, fVar2);
    }

    h0(e eVar, f fVar, f fVar2, f[] fVarArr) {
        super(eVar, fVar, fVar2, fVarArr);
    }

    public i A() {
        return v() ? this : new h0(this.f100276a, this.f100277b, this.f100278c.n(), this.f100279d);
    }

    public i K() {
        return (v() || this.f100278c.j()) ? this : M().a(this);
    }

    public i M() {
        if (v()) {
            return this;
        }
        e i10 = i();
        g0 g0Var = (g0) this.f100278c;
        if (g0Var.j()) {
            return i10.w();
        }
        g0 g0Var2 = (g0) this.f100277b;
        g0 g0Var3 = (g0) this.f100279d[0];
        int[] l10 = vo.i.l();
        f0.o(g0Var.f99972g, l10);
        int[] l11 = vo.i.l();
        f0.o(l10, l11);
        int[] l12 = vo.i.l();
        f0.o(g0Var2.f99972g, l12);
        f0.n(vo.i.d(l12, l12, l12), l12);
        f0.h(l10, g0Var2.f99972g, l10);
        f0.n(o.E0(8, l10, 2, 0), l10);
        int[] l13 = vo.i.l();
        f0.n(o.H0(8, l11, 3, 0, l13), l13);
        g0 g0Var4 = new g0(l11);
        f0.o(l12, g0Var4.f99972g);
        int[] iArr = g0Var4.f99972g;
        f0.q(iArr, l10, iArr);
        int[] iArr2 = g0Var4.f99972g;
        f0.q(iArr2, l10, iArr2);
        g0 g0Var5 = new g0(l10);
        f0.q(l10, g0Var4.f99972g, g0Var5.f99972g);
        int[] iArr3 = g0Var5.f99972g;
        f0.h(iArr3, l12, iArr3);
        int[] iArr4 = g0Var5.f99972g;
        f0.q(iArr4, l13, iArr4);
        g0 g0Var6 = new g0(l12);
        f0.s(g0Var.f99972g, g0Var6.f99972g);
        if (!g0Var3.i()) {
            int[] iArr5 = g0Var6.f99972g;
            f0.h(iArr5, g0Var3.f99972g, iArr5);
        }
        return new h0(i10, g0Var4, g0Var5, new f[]{g0Var6});
    }

    public i N(i iVar) {
        return this == iVar ? K() : v() ? iVar : iVar.v() ? M() : this.f100278c.j() ? iVar : M().a(iVar);
    }

    public i a(i iVar) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        if (v()) {
            return iVar;
        }
        if (iVar.v()) {
            return this;
        }
        if (this == iVar) {
            return M();
        }
        e i10 = i();
        g0 g0Var = (g0) this.f100277b;
        g0 g0Var2 = (g0) this.f100278c;
        g0 g0Var3 = (g0) iVar.q();
        g0 g0Var4 = (g0) iVar.r();
        g0 g0Var5 = (g0) this.f100279d[0];
        g0 g0Var6 = (g0) iVar.s(0);
        int[] n10 = vo.i.n();
        int[] l10 = vo.i.l();
        int[] l11 = vo.i.l();
        int[] l12 = vo.i.l();
        boolean i11 = g0Var5.i();
        if (i11) {
            iArr2 = g0Var3.f99972g;
            iArr = g0Var4.f99972g;
        } else {
            f0.o(g0Var5.f99972g, l11);
            f0.h(l11, g0Var3.f99972g, l10);
            f0.h(l11, g0Var5.f99972g, l11);
            f0.h(l11, g0Var4.f99972g, l11);
            iArr2 = l10;
            iArr = l11;
        }
        boolean i12 = g0Var6.i();
        if (i12) {
            iArr4 = g0Var.f99972g;
            iArr3 = g0Var2.f99972g;
        } else {
            f0.o(g0Var6.f99972g, l12);
            f0.h(l12, g0Var.f99972g, n10);
            f0.h(l12, g0Var6.f99972g, l12);
            f0.h(l12, g0Var2.f99972g, l12);
            iArr4 = n10;
            iArr3 = l12;
        }
        int[] l13 = vo.i.l();
        f0.q(iArr4, iArr2, l13);
        f0.q(iArr3, iArr, l10);
        if (vo.i.z(l13)) {
            return vo.i.z(l10) ? M() : i10.w();
        }
        f0.o(l13, l11);
        int[] l14 = vo.i.l();
        f0.h(l11, l13, l14);
        f0.h(l11, iArr4, l11);
        f0.j(l14, l14);
        vo.i.C(iArr3, l14, n10);
        f0.n(vo.i.d(l11, l11, l14), l14);
        g0 g0Var7 = new g0(l12);
        f0.o(l10, g0Var7.f99972g);
        int[] iArr5 = g0Var7.f99972g;
        f0.q(iArr5, l14, iArr5);
        g0 g0Var8 = new g0(l14);
        f0.q(l11, g0Var7.f99972g, g0Var8.f99972g);
        f0.i(g0Var8.f99972g, l10, n10);
        f0.m(n10, g0Var8.f99972g);
        g0 g0Var9 = new g0(l13);
        if (!i11) {
            int[] iArr6 = g0Var9.f99972g;
            f0.h(iArr6, g0Var5.f99972g, iArr6);
        }
        if (!i12) {
            int[] iArr7 = g0Var9.f99972g;
            f0.h(iArr7, g0Var6.f99972g, iArr7);
        }
        return new h0(i10, g0Var7, g0Var8, new f[]{g0Var9});
    }

    /* access modifiers changed from: protected */
    public i d() {
        return new h0((e) null, f(), g());
    }
}
