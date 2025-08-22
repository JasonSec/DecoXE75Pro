package org.bouncycastle.math.ec.custom.djb;

import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.math.ec.i;

public class d extends i.c {
    d(e eVar, f fVar, f fVar2) {
        super(eVar, fVar, fVar2);
    }

    d(e eVar, f fVar, f fVar2, f[] fVarArr) {
        super(eVar, fVar, fVar2, fVarArr);
    }

    public i A() {
        return v() ? this : new d(i(), this.f100277b, this.f100278c.n(), this.f100279d);
    }

    public i K() {
        return (!v() && !this.f100278c.j()) ? Q(false).a(this) : this;
    }

    public i M() {
        if (v()) {
            return this;
        }
        return this.f100278c.j() ? i().w() : Q(true);
    }

    public i N(i iVar) {
        return this == iVar ? K() : v() ? iVar : iVar.v() ? M() : this.f100278c.j() ? iVar : Q(false).a(iVar);
    }

    /* access modifiers changed from: protected */
    public c O(c cVar, int[] iArr) {
        c cVar2 = (c) i().o();
        if (cVar.i()) {
            return cVar2;
        }
        c cVar3 = new c();
        if (iArr == null) {
            iArr = cVar3.f99870g;
            b.q(cVar.f99870g, iArr);
        }
        b.q(iArr, cVar3.f99870g);
        int[] iArr2 = cVar3.f99870g;
        b.j(iArr2, cVar2.f99870g, iArr2);
        return cVar3;
    }

    /* access modifiers changed from: protected */
    public c P() {
        f[] fVarArr = this.f100279d;
        c cVar = (c) fVarArr[1];
        if (cVar != null) {
            return cVar;
        }
        c O = O((c) fVarArr[0], (int[]) null);
        fVarArr[1] = O;
        return O;
    }

    /* access modifiers changed from: protected */
    public d Q(boolean z10) {
        c cVar;
        c cVar2 = (c) this.f100277b;
        c cVar3 = (c) this.f100278c;
        c cVar4 = (c) this.f100279d[0];
        c P = P();
        int[] l10 = vo.i.l();
        b.q(cVar2.f99870g, l10);
        b.p(vo.i.d(l10, l10, l10) + vo.i.f(P.f99870g, l10), l10);
        int[] l11 = vo.i.l();
        b.w(cVar3.f99870g, l11);
        int[] l12 = vo.i.l();
        b.j(l11, cVar3.f99870g, l12);
        int[] l13 = vo.i.l();
        b.j(l12, cVar2.f99870g, l13);
        b.w(l13, l13);
        int[] l14 = vo.i.l();
        b.q(l12, l14);
        b.w(l14, l14);
        c cVar5 = new c(l12);
        b.q(l10, cVar5.f99870g);
        int[] iArr = cVar5.f99870g;
        b.u(iArr, l13, iArr);
        int[] iArr2 = cVar5.f99870g;
        b.u(iArr2, l13, iArr2);
        c cVar6 = new c(l13);
        b.u(l13, cVar5.f99870g, cVar6.f99870g);
        int[] iArr3 = cVar6.f99870g;
        b.j(iArr3, l10, iArr3);
        int[] iArr4 = cVar6.f99870g;
        b.u(iArr4, l14, iArr4);
        c cVar7 = new c(l11);
        if (!vo.i.x(cVar4.f99870g)) {
            int[] iArr5 = cVar7.f99870g;
            b.j(iArr5, cVar4.f99870g, iArr5);
        }
        if (z10) {
            cVar = new c(l14);
            int[] iArr6 = cVar.f99870g;
            b.j(iArr6, P.f99870g, iArr6);
            int[] iArr7 = cVar.f99870g;
            b.w(iArr7, iArr7);
        } else {
            cVar = null;
        }
        return new d(i(), cVar5, cVar6, new f[]{cVar7, cVar});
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
        c cVar3 = (c) this.f100279d[0];
        c cVar4 = (c) iVar.q();
        c cVar5 = (c) iVar.r();
        c cVar6 = (c) iVar.s(0);
        int[] n10 = vo.i.n();
        int[] l10 = vo.i.l();
        int[] l11 = vo.i.l();
        int[] l12 = vo.i.l();
        boolean i11 = cVar3.i();
        if (i11) {
            iArr2 = cVar4.f99870g;
            iArr = cVar5.f99870g;
        } else {
            b.q(cVar3.f99870g, l11);
            b.j(l11, cVar4.f99870g, l10);
            b.j(l11, cVar3.f99870g, l11);
            b.j(l11, cVar5.f99870g, l11);
            iArr2 = l10;
            iArr = l11;
        }
        boolean i12 = cVar6.i();
        if (i12) {
            iArr4 = cVar.f99870g;
            iArr3 = cVar2.f99870g;
        } else {
            b.q(cVar6.f99870g, l12);
            b.j(l12, cVar.f99870g, n10);
            b.j(l12, cVar6.f99870g, l12);
            b.j(l12, cVar2.f99870g, l12);
            iArr4 = n10;
            iArr3 = l12;
        }
        int[] l13 = vo.i.l();
        b.u(iArr4, iArr2, l13);
        b.u(iArr3, iArr, l10);
        if (vo.i.z(l13)) {
            return vo.i.z(l10) ? M() : i10.w();
        }
        int[] l14 = vo.i.l();
        b.q(l13, l14);
        int[] l15 = vo.i.l();
        b.j(l14, l13, l15);
        b.j(l14, iArr4, l11);
        b.l(l15, l15);
        vo.i.C(iArr3, l15, n10);
        b.p(vo.i.d(l11, l11, l15), l15);
        c cVar7 = new c(l12);
        b.q(l10, cVar7.f99870g);
        int[] iArr5 = cVar7.f99870g;
        b.u(iArr5, l15, iArr5);
        c cVar8 = new c(l15);
        b.u(l11, cVar7.f99870g, cVar8.f99870g);
        b.k(cVar8.f99870g, l10, n10);
        b.o(n10, cVar8.f99870g);
        c cVar9 = new c(l13);
        if (!i11) {
            int[] iArr6 = cVar9.f99870g;
            b.j(iArr6, cVar3.f99870g, iArr6);
        }
        if (!i12) {
            int[] iArr7 = cVar9.f99870g;
            b.j(iArr7, cVar6.f99870g, iArr7);
        }
        if (!i11 || !i12) {
            l14 = null;
        }
        return new d(i10, cVar7, cVar8, new f[]{cVar9, O(cVar9, l14)});
    }

    /* access modifiers changed from: protected */
    public i d() {
        return new d((e) null, f(), g());
    }

    public f s(int i10) {
        return i10 == 1 ? P() : super.s(i10);
    }
}
