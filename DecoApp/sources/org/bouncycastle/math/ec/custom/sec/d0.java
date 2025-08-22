package org.bouncycastle.math.ec.custom.sec;

import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.math.ec.i;
import vo.h;
import vo.o;

public class d0 extends i.c {
    d0(e eVar, f fVar, f fVar2) {
        super(eVar, fVar, fVar2);
    }

    d0(e eVar, f fVar, f fVar2, f[] fVarArr) {
        super(eVar, fVar, fVar2, fVarArr);
    }

    public i A() {
        return v() ? this : new d0(this.f100276a, this.f100277b, this.f100278c.n(), this.f100279d);
    }

    public i K() {
        return (v() || this.f100278c.j()) ? this : M().a(this);
    }

    public i M() {
        if (v()) {
            return this;
        }
        e i10 = i();
        c0 c0Var = (c0) this.f100278c;
        if (c0Var.j()) {
            return i10.w();
        }
        c0 c0Var2 = (c0) this.f100277b;
        c0 c0Var3 = (c0) this.f100279d[0];
        int[] j10 = h.j();
        int[] j11 = h.j();
        int[] j12 = h.j();
        b0.p(c0Var.f99921g, j12);
        int[] j13 = h.j();
        b0.p(j12, j13);
        boolean i11 = c0Var3.i();
        int[] iArr = c0Var3.f99921g;
        if (!i11) {
            b0.p(iArr, j11);
            iArr = j11;
        }
        b0.s(c0Var2.f99921g, iArr, j10);
        b0.a(c0Var2.f99921g, iArr, j11);
        b0.i(j11, j10, j11);
        b0.o(h.d(j11, j11, j11), j11);
        b0.i(j12, c0Var2.f99921g, j12);
        b0.o(o.E0(7, j12, 2, 0), j12);
        b0.o(o.H0(7, j13, 3, 0, j10), j10);
        c0 c0Var4 = new c0(j13);
        b0.p(j11, c0Var4.f99921g);
        int[] iArr2 = c0Var4.f99921g;
        b0.s(iArr2, j12, iArr2);
        int[] iArr3 = c0Var4.f99921g;
        b0.s(iArr3, j12, iArr3);
        c0 c0Var5 = new c0(j12);
        b0.s(j12, c0Var4.f99921g, c0Var5.f99921g);
        int[] iArr4 = c0Var5.f99921g;
        b0.i(iArr4, j11, iArr4);
        int[] iArr5 = c0Var5.f99921g;
        b0.s(iArr5, j10, iArr5);
        c0 c0Var6 = new c0(j11);
        b0.u(c0Var.f99921g, c0Var6.f99921g);
        if (!i11) {
            int[] iArr6 = c0Var6.f99921g;
            b0.i(iArr6, c0Var3.f99921g, iArr6);
        }
        return new d0(i10, c0Var4, c0Var5, new f[]{c0Var6});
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
        c0 c0Var = (c0) this.f100277b;
        c0 c0Var2 = (c0) this.f100278c;
        c0 c0Var3 = (c0) iVar.q();
        c0 c0Var4 = (c0) iVar.r();
        c0 c0Var5 = (c0) this.f100279d[0];
        c0 c0Var6 = (c0) iVar.s(0);
        int[] k10 = h.k();
        int[] j10 = h.j();
        int[] j11 = h.j();
        int[] j12 = h.j();
        boolean i11 = c0Var5.i();
        if (i11) {
            iArr2 = c0Var3.f99921g;
            iArr = c0Var4.f99921g;
        } else {
            b0.p(c0Var5.f99921g, j11);
            b0.i(j11, c0Var3.f99921g, j10);
            b0.i(j11, c0Var5.f99921g, j11);
            b0.i(j11, c0Var4.f99921g, j11);
            iArr2 = j10;
            iArr = j11;
        }
        boolean i12 = c0Var6.i();
        if (i12) {
            iArr4 = c0Var.f99921g;
            iArr3 = c0Var2.f99921g;
        } else {
            b0.p(c0Var6.f99921g, j12);
            b0.i(j12, c0Var.f99921g, k10);
            b0.i(j12, c0Var6.f99921g, j12);
            b0.i(j12, c0Var2.f99921g, j12);
            iArr4 = k10;
            iArr3 = j12;
        }
        int[] j13 = h.j();
        b0.s(iArr4, iArr2, j13);
        b0.s(iArr3, iArr, j10);
        if (h.s(j13)) {
            return h.s(j10) ? M() : i10.w();
        }
        b0.p(j13, j11);
        int[] j14 = h.j();
        b0.i(j11, j13, j14);
        b0.i(j11, iArr4, j11);
        b0.k(j14, j14);
        h.u(iArr3, j14, k10);
        b0.o(h.d(j11, j11, j14), j14);
        c0 c0Var7 = new c0(j12);
        b0.p(j10, c0Var7.f99921g);
        int[] iArr5 = c0Var7.f99921g;
        b0.s(iArr5, j14, iArr5);
        c0 c0Var8 = new c0(j14);
        b0.s(j11, c0Var7.f99921g, c0Var8.f99921g);
        b0.j(c0Var8.f99921g, j10, k10);
        b0.n(k10, c0Var8.f99921g);
        c0 c0Var9 = new c0(j13);
        if (!i11) {
            int[] iArr6 = c0Var9.f99921g;
            b0.i(iArr6, c0Var5.f99921g, iArr6);
        }
        if (!i12) {
            int[] iArr7 = c0Var9.f99921g;
            b0.i(iArr7, c0Var6.f99921g, iArr7);
        }
        return new d0(i10, c0Var7, c0Var8, new f[]{c0Var9});
    }

    /* access modifiers changed from: protected */
    public i d() {
        return new d0((e) null, f(), g());
    }
}
