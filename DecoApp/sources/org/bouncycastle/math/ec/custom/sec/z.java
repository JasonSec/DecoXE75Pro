package org.bouncycastle.math.ec.custom.sec;

import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.math.ec.i;
import vo.h;
import vo.o;

public class z extends i.c {
    z(e eVar, f fVar, f fVar2) {
        super(eVar, fVar, fVar2);
    }

    z(e eVar, f fVar, f fVar2, f[] fVarArr) {
        super(eVar, fVar, fVar2, fVarArr);
    }

    public i A() {
        return v() ? this : new z(this.f100276a, this.f100277b, this.f100278c.n(), this.f100279d);
    }

    public i K() {
        return (v() || this.f100278c.j()) ? this : M().a(this);
    }

    public i M() {
        if (v()) {
            return this;
        }
        e i10 = i();
        y yVar = (y) this.f100278c;
        if (yVar.j()) {
            return i10.w();
        }
        y yVar2 = (y) this.f100277b;
        y yVar3 = (y) this.f100279d[0];
        int[] j10 = h.j();
        x.o(yVar.f100181g, j10);
        int[] j11 = h.j();
        x.o(j10, j11);
        int[] j12 = h.j();
        x.o(yVar2.f100181g, j12);
        x.n(h.d(j12, j12, j12), j12);
        x.h(j10, yVar2.f100181g, j10);
        x.n(o.E0(7, j10, 2, 0), j10);
        int[] j13 = h.j();
        x.n(o.H0(7, j11, 3, 0, j13), j13);
        y yVar4 = new y(j11);
        x.o(j12, yVar4.f100181g);
        int[] iArr = yVar4.f100181g;
        x.q(iArr, j10, iArr);
        int[] iArr2 = yVar4.f100181g;
        x.q(iArr2, j10, iArr2);
        y yVar5 = new y(j10);
        x.q(j10, yVar4.f100181g, yVar5.f100181g);
        int[] iArr3 = yVar5.f100181g;
        x.h(iArr3, j12, iArr3);
        int[] iArr4 = yVar5.f100181g;
        x.q(iArr4, j13, iArr4);
        y yVar6 = new y(j12);
        x.s(yVar.f100181g, yVar6.f100181g);
        if (!yVar3.i()) {
            int[] iArr5 = yVar6.f100181g;
            x.h(iArr5, yVar3.f100181g, iArr5);
        }
        return new z(i10, yVar4, yVar5, new f[]{yVar6});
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
        y yVar = (y) this.f100277b;
        y yVar2 = (y) this.f100278c;
        y yVar3 = (y) iVar.q();
        y yVar4 = (y) iVar.r();
        y yVar5 = (y) this.f100279d[0];
        y yVar6 = (y) iVar.s(0);
        int[] k10 = h.k();
        int[] j10 = h.j();
        int[] j11 = h.j();
        int[] j12 = h.j();
        boolean i11 = yVar5.i();
        if (i11) {
            iArr2 = yVar3.f100181g;
            iArr = yVar4.f100181g;
        } else {
            x.o(yVar5.f100181g, j11);
            x.h(j11, yVar3.f100181g, j10);
            x.h(j11, yVar5.f100181g, j11);
            x.h(j11, yVar4.f100181g, j11);
            iArr2 = j10;
            iArr = j11;
        }
        boolean i12 = yVar6.i();
        if (i12) {
            iArr4 = yVar.f100181g;
            iArr3 = yVar2.f100181g;
        } else {
            x.o(yVar6.f100181g, j12);
            x.h(j12, yVar.f100181g, k10);
            x.h(j12, yVar6.f100181g, j12);
            x.h(j12, yVar2.f100181g, j12);
            iArr4 = k10;
            iArr3 = j12;
        }
        int[] j13 = h.j();
        x.q(iArr4, iArr2, j13);
        x.q(iArr3, iArr, j10);
        if (h.s(j13)) {
            return h.s(j10) ? M() : i10.w();
        }
        x.o(j13, j11);
        int[] j14 = h.j();
        x.h(j11, j13, j14);
        x.h(j11, iArr4, j11);
        x.j(j14, j14);
        h.u(iArr3, j14, k10);
        x.n(h.d(j11, j11, j14), j14);
        y yVar7 = new y(j12);
        x.o(j10, yVar7.f100181g);
        int[] iArr5 = yVar7.f100181g;
        x.q(iArr5, j14, iArr5);
        y yVar8 = new y(j14);
        x.q(j11, yVar7.f100181g, yVar8.f100181g);
        x.i(yVar8.f100181g, j10, k10);
        x.m(k10, yVar8.f100181g);
        y yVar9 = new y(j13);
        if (!i11) {
            int[] iArr6 = yVar9.f100181g;
            x.h(iArr6, yVar5.f100181g, iArr6);
        }
        if (!i12) {
            int[] iArr7 = yVar9.f100181g;
            x.h(iArr7, yVar6.f100181g, iArr7);
        }
        return new z(i10, yVar7, yVar8, new f[]{yVar9});
    }

    /* access modifiers changed from: protected */
    public i d() {
        return new z((e) null, f(), g());
    }
}
