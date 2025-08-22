package org.bouncycastle.math.ec.custom.sec;

import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.math.ec.i;
import vo.o;

public class j extends i.c {
    j(e eVar, f fVar, f fVar2) {
        super(eVar, fVar, fVar2);
    }

    j(e eVar, f fVar, f fVar2, f[] fVarArr) {
        super(eVar, fVar, fVar2, fVarArr);
    }

    public i A() {
        return v() ? this : new j(this.f100276a, this.f100277b, this.f100278c.n(), this.f100279d);
    }

    public i K() {
        return (v() || this.f100278c.j()) ? this : M().a(this);
    }

    public i M() {
        if (v()) {
            return this;
        }
        e i10 = i();
        i iVar = (i) this.f100278c;
        if (iVar.j()) {
            return i10.w();
        }
        i iVar2 = (i) this.f100277b;
        i iVar3 = (i) this.f100279d[0];
        int[] h10 = vo.f.h();
        int[] h11 = vo.f.h();
        int[] h12 = vo.f.h();
        h.o(iVar.f99991g, h12);
        int[] h13 = vo.f.h();
        h.o(h12, h13);
        boolean i11 = iVar3.i();
        int[] iArr = iVar3.f99991g;
        if (!i11) {
            h.o(iArr, h11);
            iArr = h11;
        }
        h.q(iVar2.f99991g, iArr, h10);
        h.a(iVar2.f99991g, iArr, h11);
        h.h(h11, h10, h11);
        h.n(vo.f.b(h11, h11, h11), h11);
        h.h(h12, iVar2.f99991g, h12);
        h.n(o.E0(5, h12, 2, 0), h12);
        h.n(o.H0(5, h13, 3, 0, h10), h10);
        i iVar4 = new i(h13);
        h.o(h11, iVar4.f99991g);
        int[] iArr2 = iVar4.f99991g;
        h.q(iArr2, h12, iArr2);
        int[] iArr3 = iVar4.f99991g;
        h.q(iArr3, h12, iArr3);
        i iVar5 = new i(h12);
        h.q(h12, iVar4.f99991g, iVar5.f99991g);
        int[] iArr4 = iVar5.f99991g;
        h.h(iArr4, h11, iArr4);
        int[] iArr5 = iVar5.f99991g;
        h.q(iArr5, h10, iArr5);
        i iVar6 = new i(h11);
        h.s(iVar.f99991g, iVar6.f99991g);
        if (!i11) {
            int[] iArr6 = iVar6.f99991g;
            h.h(iArr6, iVar3.f99991g, iArr6);
        }
        return new j(i10, iVar4, iVar5, new f[]{iVar6});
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
        i iVar2 = (i) this.f100277b;
        i iVar3 = (i) this.f100278c;
        i iVar4 = (i) iVar.q();
        i iVar5 = (i) iVar.r();
        i iVar6 = (i) this.f100279d[0];
        i iVar7 = (i) iVar.s(0);
        int[] i11 = vo.f.i();
        int[] h10 = vo.f.h();
        int[] h11 = vo.f.h();
        int[] h12 = vo.f.h();
        boolean i12 = iVar6.i();
        if (i12) {
            iArr2 = iVar4.f99991g;
            iArr = iVar5.f99991g;
        } else {
            h.o(iVar6.f99991g, h11);
            h.h(h11, iVar4.f99991g, h10);
            h.h(h11, iVar6.f99991g, h11);
            h.h(h11, iVar5.f99991g, h11);
            iArr2 = h10;
            iArr = h11;
        }
        boolean i13 = iVar7.i();
        if (i13) {
            iArr4 = iVar2.f99991g;
            iArr3 = iVar3.f99991g;
        } else {
            h.o(iVar7.f99991g, h12);
            h.h(h12, iVar2.f99991g, i11);
            h.h(h12, iVar7.f99991g, h12);
            h.h(h12, iVar3.f99991g, h12);
            iArr4 = i11;
            iArr3 = h12;
        }
        int[] h13 = vo.f.h();
        h.q(iArr4, iArr2, h13);
        h.q(iArr3, iArr, h10);
        if (vo.f.q(h13)) {
            return vo.f.q(h10) ? M() : i10.w();
        }
        h.o(h13, h11);
        int[] h14 = vo.f.h();
        h.h(h11, h13, h14);
        h.h(h11, iArr4, h11);
        h.j(h14, h14);
        vo.f.s(iArr3, h14, i11);
        h.n(vo.f.b(h11, h11, h14), h14);
        i iVar8 = new i(h12);
        h.o(h10, iVar8.f99991g);
        int[] iArr5 = iVar8.f99991g;
        h.q(iArr5, h14, iArr5);
        i iVar9 = new i(h14);
        h.q(h11, iVar8.f99991g, iVar9.f99991g);
        h.i(iVar9.f99991g, h10, i11);
        h.m(i11, iVar9.f99991g);
        i iVar10 = new i(h13);
        if (!i12) {
            int[] iArr6 = iVar10.f99991g;
            h.h(iArr6, iVar6.f99991g, iArr6);
        }
        if (!i13) {
            int[] iArr7 = iVar10.f99991g;
            h.h(iArr7, iVar7.f99991g, iArr7);
        }
        return new j(i10, iVar8, iVar9, new f[]{iVar10});
    }

    /* access modifiers changed from: protected */
    public i d() {
        return new j((e) null, f(), g());
    }
}
