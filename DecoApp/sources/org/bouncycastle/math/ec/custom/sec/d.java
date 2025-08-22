package org.bouncycastle.math.ec.custom.sec;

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
        int[] j10 = vo.e.j();
        int[] j11 = vo.e.j();
        int[] j12 = vo.e.j();
        b.p(cVar.f99919g, j12);
        int[] j13 = vo.e.j();
        b.p(j12, j13);
        boolean i11 = cVar3.i();
        int[] iArr = cVar3.f99919g;
        if (!i11) {
            b.p(iArr, j11);
            iArr = j11;
        }
        b.s(cVar2.f99919g, iArr, j10);
        b.a(cVar2.f99919g, iArr, j11);
        b.i(j11, j10, j11);
        b.o(vo.e.b(j11, j11, j11), j11);
        b.i(j12, cVar2.f99919g, j12);
        b.o(o.E0(4, j12, 2, 0), j12);
        b.o(o.H0(4, j13, 3, 0, j10), j10);
        c cVar4 = new c(j13);
        b.p(j11, cVar4.f99919g);
        int[] iArr2 = cVar4.f99919g;
        b.s(iArr2, j12, iArr2);
        int[] iArr3 = cVar4.f99919g;
        b.s(iArr3, j12, iArr3);
        c cVar5 = new c(j12);
        b.s(j12, cVar4.f99919g, cVar5.f99919g);
        int[] iArr4 = cVar5.f99919g;
        b.i(iArr4, j11, iArr4);
        int[] iArr5 = cVar5.f99919g;
        b.s(iArr5, j10, iArr5);
        c cVar6 = new c(j11);
        b.u(cVar.f99919g, cVar6.f99919g);
        if (!i11) {
            int[] iArr6 = cVar6.f99919g;
            b.i(iArr6, cVar3.f99919g, iArr6);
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
        int[] l10 = vo.e.l();
        int[] j10 = vo.e.j();
        int[] j11 = vo.e.j();
        int[] j12 = vo.e.j();
        boolean i11 = cVar5.i();
        if (i11) {
            iArr2 = cVar3.f99919g;
            iArr = cVar4.f99919g;
        } else {
            b.p(cVar5.f99919g, j11);
            b.i(j11, cVar3.f99919g, j10);
            b.i(j11, cVar5.f99919g, j11);
            b.i(j11, cVar4.f99919g, j11);
            iArr2 = j10;
            iArr = j11;
        }
        boolean i12 = cVar6.i();
        if (i12) {
            iArr4 = cVar.f99919g;
            iArr3 = cVar2.f99919g;
        } else {
            b.p(cVar6.f99919g, j12);
            b.i(j12, cVar.f99919g, l10);
            b.i(j12, cVar6.f99919g, j12);
            b.i(j12, cVar2.f99919g, j12);
            iArr4 = l10;
            iArr3 = j12;
        }
        int[] j13 = vo.e.j();
        b.s(iArr4, iArr2, j13);
        b.s(iArr3, iArr, j10);
        if (vo.e.x(j13)) {
            return vo.e.x(j10) ? M() : i10.w();
        }
        b.p(j13, j11);
        int[] j14 = vo.e.j();
        b.i(j11, j13, j14);
        b.i(j11, iArr4, j11);
        b.k(j14, j14);
        vo.e.A(iArr3, j14, l10);
        b.o(vo.e.b(j11, j11, j14), j14);
        c cVar7 = new c(j12);
        b.p(j10, cVar7.f99919g);
        int[] iArr5 = cVar7.f99919g;
        b.s(iArr5, j14, iArr5);
        c cVar8 = new c(j14);
        b.s(j11, cVar7.f99919g, cVar8.f99919g);
        b.j(cVar8.f99919g, j10, l10);
        b.n(l10, cVar8.f99919g);
        c cVar9 = new c(j13);
        if (!i11) {
            int[] iArr6 = cVar9.f99919g;
            b.i(iArr6, cVar5.f99919g, iArr6);
        }
        if (!i12) {
            int[] iArr7 = cVar9.f99919g;
            b.i(iArr7, cVar6.f99919g, iArr7);
        }
        return new d(i10, cVar7, cVar8, new f[]{cVar9});
    }

    /* access modifiers changed from: protected */
    public i d() {
        return new d((e) null, f(), g());
    }
}
