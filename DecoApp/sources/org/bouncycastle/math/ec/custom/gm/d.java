package org.bouncycastle.math.ec.custom.gm;

import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.math.ec.i;
import vo.o;

public class d extends i.c {
    d(e eVar, f fVar, f fVar2) {
        super(eVar, fVar, fVar2);
    }

    d(e eVar, f fVar, f fVar2, f[] fVarArr) {
        super(eVar, fVar, fVar2, fVarArr);
    }

    public i A() {
        return v() ? this : new d(this.f100276a, this.f100277b, this.f100278c.n(), this.f100279d);
    }

    public i K() {
        return (v() || this.f100278c.j()) ? this : M().a(this);
    }

    public i M() {
        if (v()) {
            return this;
        }
        e i10 = i();
        c cVar = (c) this.f100278c;
        if (cVar.j()) {
            return i10.w();
        }
        c cVar2 = (c) this.f100277b;
        c cVar3 = (c) this.f100279d[0];
        int[] l10 = vo.i.l();
        int[] l11 = vo.i.l();
        int[] l12 = vo.i.l();
        b.p(cVar.f99884g, l12);
        int[] l13 = vo.i.l();
        b.p(l12, l13);
        boolean i11 = cVar3.i();
        int[] iArr = cVar3.f99884g;
        if (!i11) {
            b.p(iArr, l11);
            iArr = l11;
        }
        b.s(cVar2.f99884g, iArr, l10);
        b.a(cVar2.f99884g, iArr, l11);
        b.i(l11, l10, l11);
        b.o(vo.i.d(l11, l11, l11), l11);
        b.i(l12, cVar2.f99884g, l12);
        b.o(o.E0(8, l12, 2, 0), l12);
        b.o(o.H0(8, l13, 3, 0, l10), l10);
        c cVar4 = new c(l13);
        b.p(l11, cVar4.f99884g);
        int[] iArr2 = cVar4.f99884g;
        b.s(iArr2, l12, iArr2);
        int[] iArr3 = cVar4.f99884g;
        b.s(iArr3, l12, iArr3);
        c cVar5 = new c(l12);
        b.s(l12, cVar4.f99884g, cVar5.f99884g);
        int[] iArr4 = cVar5.f99884g;
        b.i(iArr4, l11, iArr4);
        int[] iArr5 = cVar5.f99884g;
        b.s(iArr5, l10, iArr5);
        c cVar6 = new c(l11);
        b.u(cVar.f99884g, cVar6.f99884g);
        if (!i11) {
            int[] iArr6 = cVar6.f99884g;
            b.i(iArr6, cVar3.f99884g, iArr6);
        }
        return new d(i10, cVar4, cVar5, new f[]{cVar6});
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
        c cVar = (c) this.f100277b;
        c cVar2 = (c) this.f100278c;
        c cVar3 = (c) iVar.q();
        c cVar4 = (c) iVar.r();
        c cVar5 = (c) this.f100279d[0];
        c cVar6 = (c) iVar.s(0);
        int[] n10 = vo.i.n();
        int[] l10 = vo.i.l();
        int[] l11 = vo.i.l();
        int[] l12 = vo.i.l();
        boolean i11 = cVar5.i();
        if (i11) {
            iArr2 = cVar3.f99884g;
            iArr = cVar4.f99884g;
        } else {
            b.p(cVar5.f99884g, l11);
            b.i(l11, cVar3.f99884g, l10);
            b.i(l11, cVar5.f99884g, l11);
            b.i(l11, cVar4.f99884g, l11);
            iArr2 = l10;
            iArr = l11;
        }
        boolean i12 = cVar6.i();
        if (i12) {
            iArr4 = cVar.f99884g;
            iArr3 = cVar2.f99884g;
        } else {
            b.p(cVar6.f99884g, l12);
            b.i(l12, cVar.f99884g, n10);
            b.i(l12, cVar6.f99884g, l12);
            b.i(l12, cVar2.f99884g, l12);
            iArr4 = n10;
            iArr3 = l12;
        }
        int[] l13 = vo.i.l();
        b.s(iArr4, iArr2, l13);
        b.s(iArr3, iArr, l10);
        if (vo.i.z(l13)) {
            return vo.i.z(l10) ? M() : i10.w();
        }
        b.p(l13, l11);
        int[] l14 = vo.i.l();
        b.i(l11, l13, l14);
        b.i(l11, iArr4, l11);
        b.k(l14, l14);
        vo.i.C(iArr3, l14, n10);
        b.o(vo.i.d(l11, l11, l14), l14);
        c cVar7 = new c(l12);
        b.p(l10, cVar7.f99884g);
        int[] iArr5 = cVar7.f99884g;
        b.s(iArr5, l14, iArr5);
        c cVar8 = new c(l14);
        b.s(l11, cVar7.f99884g, cVar8.f99884g);
        b.j(cVar8.f99884g, l10, n10);
        b.n(n10, cVar8.f99884g);
        c cVar9 = new c(l13);
        if (!i11) {
            int[] iArr6 = cVar9.f99884g;
            b.i(iArr6, cVar5.f99884g, iArr6);
        }
        if (!i12) {
            int[] iArr7 = cVar9.f99884g;
            b.i(iArr7, cVar6.f99884g, iArr7);
        }
        return new d(i10, cVar7, cVar8, new f[]{cVar9});
    }

    /* access modifiers changed from: protected */
    public i d() {
        return new d((e) null, f(), g());
    }
}
