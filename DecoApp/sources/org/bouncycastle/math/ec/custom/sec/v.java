package org.bouncycastle.math.ec.custom.sec;

import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.math.ec.i;
import vo.g;
import vo.o;

public class v extends i.c {
    v(e eVar, f fVar, f fVar2) {
        super(eVar, fVar, fVar2);
    }

    v(e eVar, f fVar, f fVar2, f[] fVarArr) {
        super(eVar, fVar, fVar2, fVarArr);
    }

    public i A() {
        return v() ? this : new v(this.f100276a, this.f100277b, this.f100278c.n(), this.f100279d);
    }

    public i K() {
        return (v() || this.f100278c.j()) ? this : M().a(this);
    }

    public i M() {
        if (v()) {
            return this;
        }
        e i10 = i();
        u uVar = (u) this.f100278c;
        if (uVar.j()) {
            return i10.w();
        }
        u uVar2 = (u) this.f100277b;
        u uVar3 = (u) this.f100279d[0];
        int[] j10 = g.j();
        int[] j11 = g.j();
        int[] j12 = g.j();
        t.p(uVar.f100139g, j12);
        int[] j13 = g.j();
        t.p(j12, j13);
        boolean i11 = uVar3.i();
        int[] iArr = uVar3.f100139g;
        if (!i11) {
            t.p(iArr, j11);
            iArr = j11;
        }
        t.s(uVar2.f100139g, iArr, j10);
        t.a(uVar2.f100139g, iArr, j11);
        t.i(j11, j10, j11);
        t.o(g.b(j11, j11, j11), j11);
        t.i(j12, uVar2.f100139g, j12);
        t.o(o.E0(6, j12, 2, 0), j12);
        t.o(o.H0(6, j13, 3, 0, j10), j10);
        u uVar4 = new u(j13);
        t.p(j11, uVar4.f100139g);
        int[] iArr2 = uVar4.f100139g;
        t.s(iArr2, j12, iArr2);
        int[] iArr3 = uVar4.f100139g;
        t.s(iArr3, j12, iArr3);
        u uVar5 = new u(j12);
        t.s(j12, uVar4.f100139g, uVar5.f100139g);
        int[] iArr4 = uVar5.f100139g;
        t.i(iArr4, j11, iArr4);
        int[] iArr5 = uVar5.f100139g;
        t.s(iArr5, j10, iArr5);
        u uVar6 = new u(j11);
        t.u(uVar.f100139g, uVar6.f100139g);
        if (!i11) {
            int[] iArr6 = uVar6.f100139g;
            t.i(iArr6, uVar3.f100139g, iArr6);
        }
        return new v(i10, uVar4, uVar5, new f[]{uVar6});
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
        u uVar = (u) this.f100277b;
        u uVar2 = (u) this.f100278c;
        u uVar3 = (u) iVar.q();
        u uVar4 = (u) iVar.r();
        u uVar5 = (u) this.f100279d[0];
        u uVar6 = (u) iVar.s(0);
        int[] l10 = g.l();
        int[] j10 = g.j();
        int[] j11 = g.j();
        int[] j12 = g.j();
        boolean i11 = uVar5.i();
        if (i11) {
            iArr2 = uVar3.f100139g;
            iArr = uVar4.f100139g;
        } else {
            t.p(uVar5.f100139g, j11);
            t.i(j11, uVar3.f100139g, j10);
            t.i(j11, uVar5.f100139g, j11);
            t.i(j11, uVar4.f100139g, j11);
            iArr2 = j10;
            iArr = j11;
        }
        boolean i12 = uVar6.i();
        if (i12) {
            iArr4 = uVar.f100139g;
            iArr3 = uVar2.f100139g;
        } else {
            t.p(uVar6.f100139g, j12);
            t.i(j12, uVar.f100139g, l10);
            t.i(j12, uVar6.f100139g, j12);
            t.i(j12, uVar2.f100139g, j12);
            iArr4 = l10;
            iArr3 = j12;
        }
        int[] j13 = g.j();
        t.s(iArr4, iArr2, j13);
        t.s(iArr3, iArr, j10);
        if (g.x(j13)) {
            return g.x(j10) ? M() : i10.w();
        }
        t.p(j13, j11);
        int[] j14 = g.j();
        t.i(j11, j13, j14);
        t.i(j11, iArr4, j11);
        t.k(j14, j14);
        g.A(iArr3, j14, l10);
        t.o(g.b(j11, j11, j14), j14);
        u uVar7 = new u(j12);
        t.p(j10, uVar7.f100139g);
        int[] iArr5 = uVar7.f100139g;
        t.s(iArr5, j14, iArr5);
        u uVar8 = new u(j14);
        t.s(j11, uVar7.f100139g, uVar8.f100139g);
        t.j(uVar8.f100139g, j10, l10);
        t.n(l10, uVar8.f100139g);
        u uVar9 = new u(j13);
        if (!i11) {
            int[] iArr6 = uVar9.f100139g;
            t.i(iArr6, uVar5.f100139g, iArr6);
        }
        if (!i12) {
            int[] iArr7 = uVar9.f100139g;
            t.i(iArr7, uVar6.f100139g, iArr7);
        }
        return new v(i10, uVar7, uVar8, new f[]{uVar9});
    }

    /* access modifiers changed from: protected */
    public i d() {
        return new v((e) null, f(), g());
    }
}
