package org.bouncycastle.math.ec.custom.sec;

import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.math.ec.i;
import vo.g;
import vo.o;

public class r extends i.c {
    r(e eVar, f fVar, f fVar2) {
        super(eVar, fVar, fVar2);
    }

    r(e eVar, f fVar, f fVar2, f[] fVarArr) {
        super(eVar, fVar, fVar2, fVarArr);
    }

    public i A() {
        return v() ? this : new r(this.f100276a, this.f100277b, this.f100278c.n(), this.f100279d);
    }

    public i K() {
        return (v() || this.f100278c.j()) ? this : M().a(this);
    }

    public i M() {
        if (v()) {
            return this;
        }
        e i10 = i();
        q qVar = (q) this.f100278c;
        if (qVar.j()) {
            return i10.w();
        }
        q qVar2 = (q) this.f100277b;
        q qVar3 = (q) this.f100279d[0];
        int[] j10 = g.j();
        p.o(qVar.f100092g, j10);
        int[] j11 = g.j();
        p.o(j10, j11);
        int[] j12 = g.j();
        p.o(qVar2.f100092g, j12);
        p.n(g.b(j12, j12, j12), j12);
        p.h(j10, qVar2.f100092g, j10);
        p.n(o.E0(6, j10, 2, 0), j10);
        int[] j13 = g.j();
        p.n(o.H0(6, j11, 3, 0, j13), j13);
        q qVar4 = new q(j11);
        p.o(j12, qVar4.f100092g);
        int[] iArr = qVar4.f100092g;
        p.q(iArr, j10, iArr);
        int[] iArr2 = qVar4.f100092g;
        p.q(iArr2, j10, iArr2);
        q qVar5 = new q(j10);
        p.q(j10, qVar4.f100092g, qVar5.f100092g);
        int[] iArr3 = qVar5.f100092g;
        p.h(iArr3, j12, iArr3);
        int[] iArr4 = qVar5.f100092g;
        p.q(iArr4, j13, iArr4);
        q qVar6 = new q(j12);
        p.s(qVar.f100092g, qVar6.f100092g);
        if (!qVar3.i()) {
            int[] iArr5 = qVar6.f100092g;
            p.h(iArr5, qVar3.f100092g, iArr5);
        }
        return new r(i10, qVar4, qVar5, new f[]{qVar6});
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
        q qVar = (q) this.f100277b;
        q qVar2 = (q) this.f100278c;
        q qVar3 = (q) iVar.q();
        q qVar4 = (q) iVar.r();
        q qVar5 = (q) this.f100279d[0];
        q qVar6 = (q) iVar.s(0);
        int[] l10 = g.l();
        int[] j10 = g.j();
        int[] j11 = g.j();
        int[] j12 = g.j();
        boolean i11 = qVar5.i();
        if (i11) {
            iArr2 = qVar3.f100092g;
            iArr = qVar4.f100092g;
        } else {
            p.o(qVar5.f100092g, j11);
            p.h(j11, qVar3.f100092g, j10);
            p.h(j11, qVar5.f100092g, j11);
            p.h(j11, qVar4.f100092g, j11);
            iArr2 = j10;
            iArr = j11;
        }
        boolean i12 = qVar6.i();
        if (i12) {
            iArr4 = qVar.f100092g;
            iArr3 = qVar2.f100092g;
        } else {
            p.o(qVar6.f100092g, j12);
            p.h(j12, qVar.f100092g, l10);
            p.h(j12, qVar6.f100092g, j12);
            p.h(j12, qVar2.f100092g, j12);
            iArr4 = l10;
            iArr3 = j12;
        }
        int[] j13 = g.j();
        p.q(iArr4, iArr2, j13);
        p.q(iArr3, iArr, j10);
        if (g.x(j13)) {
            return g.x(j10) ? M() : i10.w();
        }
        p.o(j13, j11);
        int[] j14 = g.j();
        p.h(j11, j13, j14);
        p.h(j11, iArr4, j11);
        p.j(j14, j14);
        g.A(iArr3, j14, l10);
        p.n(g.b(j11, j11, j14), j14);
        q qVar7 = new q(j12);
        p.o(j10, qVar7.f100092g);
        int[] iArr5 = qVar7.f100092g;
        p.q(iArr5, j14, iArr5);
        q qVar8 = new q(j14);
        p.q(j11, qVar7.f100092g, qVar8.f100092g);
        p.i(qVar8.f100092g, j10, l10);
        p.m(l10, qVar8.f100092g);
        q qVar9 = new q(j13);
        if (!i11) {
            int[] iArr6 = qVar9.f100092g;
            p.h(iArr6, qVar5.f100092g, iArr6);
        }
        if (!i12) {
            int[] iArr7 = qVar9.f100092g;
            p.h(iArr7, qVar6.f100092g, iArr7);
        }
        return new r(i10, qVar7, qVar8, new f[]{qVar9});
    }

    /* access modifiers changed from: protected */
    public i d() {
        return new r((e) null, f(), g());
    }
}
