package org.bouncycastle.math.ec.custom.sec;

import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.math.ec.i;
import vo.o;

public class l0 extends i.c {
    l0(e eVar, f fVar, f fVar2) {
        super(eVar, fVar, fVar2);
    }

    l0(e eVar, f fVar, f fVar2, f[] fVarArr) {
        super(eVar, fVar, fVar2, fVarArr);
    }

    public i A() {
        return v() ? this : new l0(this.f100276a, this.f100277b, this.f100278c.n(), this.f100279d);
    }

    public i K() {
        return (v() || this.f100278c.j()) ? this : M().a(this);
    }

    public i M() {
        if (v()) {
            return this;
        }
        e i10 = i();
        k0 k0Var = (k0) this.f100278c;
        if (k0Var.j()) {
            return i10.w();
        }
        k0 k0Var2 = (k0) this.f100277b;
        k0 k0Var3 = (k0) this.f100279d[0];
        int[] l10 = vo.i.l();
        int[] l11 = vo.i.l();
        int[] l12 = vo.i.l();
        j0.p(k0Var.f100024g, l12);
        int[] l13 = vo.i.l();
        j0.p(l12, l13);
        boolean i11 = k0Var3.i();
        int[] iArr = k0Var3.f100024g;
        if (!i11) {
            j0.p(iArr, l11);
            iArr = l11;
        }
        j0.s(k0Var2.f100024g, iArr, l10);
        j0.a(k0Var2.f100024g, iArr, l11);
        j0.i(l11, l10, l11);
        j0.o(vo.i.d(l11, l11, l11), l11);
        j0.i(l12, k0Var2.f100024g, l12);
        j0.o(o.E0(8, l12, 2, 0), l12);
        j0.o(o.H0(8, l13, 3, 0, l10), l10);
        k0 k0Var4 = new k0(l13);
        j0.p(l11, k0Var4.f100024g);
        int[] iArr2 = k0Var4.f100024g;
        j0.s(iArr2, l12, iArr2);
        int[] iArr3 = k0Var4.f100024g;
        j0.s(iArr3, l12, iArr3);
        k0 k0Var5 = new k0(l12);
        j0.s(l12, k0Var4.f100024g, k0Var5.f100024g);
        int[] iArr4 = k0Var5.f100024g;
        j0.i(iArr4, l11, iArr4);
        int[] iArr5 = k0Var5.f100024g;
        j0.s(iArr5, l10, iArr5);
        k0 k0Var6 = new k0(l11);
        j0.u(k0Var.f100024g, k0Var6.f100024g);
        if (!i11) {
            int[] iArr6 = k0Var6.f100024g;
            j0.i(iArr6, k0Var3.f100024g, iArr6);
        }
        return new l0(i10, k0Var4, k0Var5, new f[]{k0Var6});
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
        k0 k0Var = (k0) this.f100277b;
        k0 k0Var2 = (k0) this.f100278c;
        k0 k0Var3 = (k0) iVar.q();
        k0 k0Var4 = (k0) iVar.r();
        k0 k0Var5 = (k0) this.f100279d[0];
        k0 k0Var6 = (k0) iVar.s(0);
        int[] n10 = vo.i.n();
        int[] l10 = vo.i.l();
        int[] l11 = vo.i.l();
        int[] l12 = vo.i.l();
        boolean i11 = k0Var5.i();
        if (i11) {
            iArr2 = k0Var3.f100024g;
            iArr = k0Var4.f100024g;
        } else {
            j0.p(k0Var5.f100024g, l11);
            j0.i(l11, k0Var3.f100024g, l10);
            j0.i(l11, k0Var5.f100024g, l11);
            j0.i(l11, k0Var4.f100024g, l11);
            iArr2 = l10;
            iArr = l11;
        }
        boolean i12 = k0Var6.i();
        if (i12) {
            iArr4 = k0Var.f100024g;
            iArr3 = k0Var2.f100024g;
        } else {
            j0.p(k0Var6.f100024g, l12);
            j0.i(l12, k0Var.f100024g, n10);
            j0.i(l12, k0Var6.f100024g, l12);
            j0.i(l12, k0Var2.f100024g, l12);
            iArr4 = n10;
            iArr3 = l12;
        }
        int[] l13 = vo.i.l();
        j0.s(iArr4, iArr2, l13);
        j0.s(iArr3, iArr, l10);
        if (vo.i.z(l13)) {
            return vo.i.z(l10) ? M() : i10.w();
        }
        j0.p(l13, l11);
        int[] l14 = vo.i.l();
        j0.i(l11, l13, l14);
        j0.i(l11, iArr4, l11);
        j0.k(l14, l14);
        vo.i.C(iArr3, l14, n10);
        j0.o(vo.i.d(l11, l11, l14), l14);
        k0 k0Var7 = new k0(l12);
        j0.p(l10, k0Var7.f100024g);
        int[] iArr5 = k0Var7.f100024g;
        j0.s(iArr5, l14, iArr5);
        k0 k0Var8 = new k0(l14);
        j0.s(l11, k0Var7.f100024g, k0Var8.f100024g);
        j0.j(k0Var8.f100024g, l10, n10);
        j0.n(n10, k0Var8.f100024g);
        k0 k0Var9 = new k0(l13);
        if (!i11) {
            int[] iArr6 = k0Var9.f100024g;
            j0.i(iArr6, k0Var5.f100024g, iArr6);
        }
        if (!i12) {
            int[] iArr7 = k0Var9.f100024g;
            j0.i(iArr7, k0Var6.f100024g, iArr7);
        }
        return new l0(i10, k0Var7, k0Var8, new f[]{k0Var9});
    }

    /* access modifiers changed from: protected */
    public i d() {
        return new l0((e) null, f(), g());
    }
}
