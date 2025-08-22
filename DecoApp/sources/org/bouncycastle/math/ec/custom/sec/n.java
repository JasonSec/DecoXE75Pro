package org.bouncycastle.math.ec.custom.sec;

import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.math.ec.i;
import vo.o;

public class n extends i.c {
    n(e eVar, f fVar, f fVar2) {
        super(eVar, fVar, fVar2);
    }

    n(e eVar, f fVar, f fVar2, f[] fVarArr) {
        super(eVar, fVar, fVar2, fVarArr);
    }

    public i A() {
        return v() ? this : new n(this.f100276a, this.f100277b, this.f100278c.n(), this.f100279d);
    }

    public i K() {
        return (v() || this.f100278c.j()) ? this : M().a(this);
    }

    public i M() {
        if (v()) {
            return this;
        }
        e i10 = i();
        m mVar = (m) this.f100278c;
        if (mVar.j()) {
            return i10.w();
        }
        m mVar2 = (m) this.f100277b;
        m mVar3 = (m) this.f100279d[0];
        int[] h10 = vo.f.h();
        int[] h11 = vo.f.h();
        int[] h12 = vo.f.h();
        l.o(mVar.f100041g, h12);
        int[] h13 = vo.f.h();
        l.o(h12, h13);
        boolean i11 = mVar3.i();
        int[] iArr = mVar3.f100041g;
        if (!i11) {
            l.o(iArr, h11);
            iArr = h11;
        }
        l.q(mVar2.f100041g, iArr, h10);
        l.a(mVar2.f100041g, iArr, h11);
        l.h(h11, h10, h11);
        l.n(vo.f.b(h11, h11, h11), h11);
        l.h(h12, mVar2.f100041g, h12);
        l.n(o.E0(5, h12, 2, 0), h12);
        l.n(o.H0(5, h13, 3, 0, h10), h10);
        m mVar4 = new m(h13);
        l.o(h11, mVar4.f100041g);
        int[] iArr2 = mVar4.f100041g;
        l.q(iArr2, h12, iArr2);
        int[] iArr3 = mVar4.f100041g;
        l.q(iArr3, h12, iArr3);
        m mVar5 = new m(h12);
        l.q(h12, mVar4.f100041g, mVar5.f100041g);
        int[] iArr4 = mVar5.f100041g;
        l.h(iArr4, h11, iArr4);
        int[] iArr5 = mVar5.f100041g;
        l.q(iArr5, h10, iArr5);
        m mVar6 = new m(h11);
        l.s(mVar.f100041g, mVar6.f100041g);
        if (!i11) {
            int[] iArr6 = mVar6.f100041g;
            l.h(iArr6, mVar3.f100041g, iArr6);
        }
        return new n(i10, mVar4, mVar5, new f[]{mVar6});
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
        m mVar = (m) this.f100277b;
        m mVar2 = (m) this.f100278c;
        m mVar3 = (m) iVar.q();
        m mVar4 = (m) iVar.r();
        m mVar5 = (m) this.f100279d[0];
        m mVar6 = (m) iVar.s(0);
        int[] i11 = vo.f.i();
        int[] h10 = vo.f.h();
        int[] h11 = vo.f.h();
        int[] h12 = vo.f.h();
        boolean i12 = mVar5.i();
        if (i12) {
            iArr2 = mVar3.f100041g;
            iArr = mVar4.f100041g;
        } else {
            l.o(mVar5.f100041g, h11);
            l.h(h11, mVar3.f100041g, h10);
            l.h(h11, mVar5.f100041g, h11);
            l.h(h11, mVar4.f100041g, h11);
            iArr2 = h10;
            iArr = h11;
        }
        boolean i13 = mVar6.i();
        if (i13) {
            iArr4 = mVar.f100041g;
            iArr3 = mVar2.f100041g;
        } else {
            l.o(mVar6.f100041g, h12);
            l.h(h12, mVar.f100041g, i11);
            l.h(h12, mVar6.f100041g, h12);
            l.h(h12, mVar2.f100041g, h12);
            iArr4 = i11;
            iArr3 = h12;
        }
        int[] h13 = vo.f.h();
        l.q(iArr4, iArr2, h13);
        l.q(iArr3, iArr, h10);
        if (vo.f.q(h13)) {
            return vo.f.q(h10) ? M() : i10.w();
        }
        l.o(h13, h11);
        int[] h14 = vo.f.h();
        l.h(h11, h13, h14);
        l.h(h11, iArr4, h11);
        l.j(h14, h14);
        vo.f.s(iArr3, h14, i11);
        l.n(vo.f.b(h11, h11, h14), h14);
        m mVar7 = new m(h12);
        l.o(h10, mVar7.f100041g);
        int[] iArr5 = mVar7.f100041g;
        l.q(iArr5, h14, iArr5);
        m mVar8 = new m(h14);
        l.q(h11, mVar7.f100041g, mVar8.f100041g);
        l.i(mVar8.f100041g, h10, i11);
        l.m(i11, mVar8.f100041g);
        m mVar9 = new m(h13);
        if (!i12) {
            int[] iArr6 = mVar9.f100041g;
            l.h(iArr6, mVar5.f100041g, iArr6);
        }
        if (!i13) {
            int[] iArr7 = mVar9.f100041g;
            l.h(iArr7, mVar6.f100041g, iArr7);
        }
        return new n(i10, mVar7, mVar8, new f[]{mVar9});
    }

    /* access modifiers changed from: protected */
    public i d() {
        return new n((e) null, f(), g());
    }
}
