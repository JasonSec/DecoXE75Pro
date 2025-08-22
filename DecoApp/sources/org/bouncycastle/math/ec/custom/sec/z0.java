package org.bouncycastle.math.ec.custom.sec;

import org.bouncycastle.math.ec.d;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.math.ec.i;

public class z0 extends i.b {
    z0(e eVar, f fVar, f fVar2) {
        super(eVar, fVar, fVar2);
    }

    z0(e eVar, f fVar, f fVar2, f[] fVarArr) {
        super(eVar, fVar, fVar2, fVarArr);
    }

    public i A() {
        if (v()) {
            return this;
        }
        f fVar = this.f100277b;
        if (fVar.j()) {
            return this;
        }
        f fVar2 = this.f100278c;
        f fVar3 = this.f100279d[0];
        return new z0(this.f100276a, fVar, fVar2.a(fVar3), new f[]{fVar3});
    }

    public i M() {
        if (v()) {
            return this;
        }
        e i10 = i();
        f fVar = this.f100277b;
        if (fVar.j()) {
            return i10.w();
        }
        f fVar2 = this.f100278c;
        f fVar3 = this.f100279d[0];
        boolean i11 = fVar3.i();
        f k10 = i11 ? fVar2 : fVar2.k(fVar3);
        f p10 = i11 ? fVar3 : fVar3.p();
        f o10 = i10.o();
        if (!i11) {
            o10 = o10.k(p10);
        }
        f a10 = fVar2.p().a(k10).a(o10);
        if (a10.j()) {
            return new z0(i10, a10, i10.q().o());
        }
        f p11 = a10.p();
        f k11 = i11 ? a10 : a10.k(p10);
        if (!i11) {
            fVar = fVar.k(fVar3);
        }
        return new z0(i10, p11, fVar.r(a10, k10).a(p11).a(k11), new f[]{k11});
    }

    public i N(i iVar) {
        if (v()) {
            return iVar;
        }
        if (iVar.v()) {
            return M();
        }
        e i10 = i();
        f fVar = this.f100277b;
        if (fVar.j()) {
            return iVar;
        }
        f n10 = iVar.n();
        f s10 = iVar.s(0);
        if (n10.j() || !s10.i()) {
            return M().a(iVar);
        }
        f fVar2 = this.f100278c;
        f fVar3 = this.f100279d[0];
        f o10 = iVar.o();
        f p10 = fVar.p();
        f p11 = fVar2.p();
        f p12 = fVar3.p();
        f a10 = i10.o().k(p12).a(p11).a(fVar2.k(fVar3));
        f b10 = o10.b();
        f m10 = i10.o().a(b10).k(p12).a(p11).m(a10, p10, p12);
        f k10 = n10.k(p12);
        f p13 = k10.a(a10).p();
        if (p13.j()) {
            return m10.j() ? iVar.M() : i10.w();
        }
        if (m10.j()) {
            return new z0(i10, m10, i10.q().o());
        }
        f k11 = m10.p().k(k10);
        f k12 = m10.k(p13).k(p12);
        return new z0(i10, k11, m10.a(p13).p().m(a10, b10, k12), new f[]{k12});
    }

    public i a(i iVar) {
        f fVar;
        f fVar2;
        f fVar3;
        f fVar4;
        f fVar5;
        f fVar6;
        if (v()) {
            return iVar;
        }
        if (iVar.v()) {
            return this;
        }
        e i10 = i();
        f fVar7 = this.f100277b;
        f n10 = iVar.n();
        if (fVar7.j()) {
            return n10.j() ? i10.w() : iVar.a(this);
        }
        f fVar8 = this.f100278c;
        f fVar9 = this.f100279d[0];
        f o10 = iVar.o();
        f s10 = iVar.s(0);
        boolean i11 = fVar9.i();
        if (!i11) {
            fVar2 = n10.k(fVar9);
            fVar = o10.k(fVar9);
        } else {
            fVar2 = n10;
            fVar = o10;
        }
        boolean i12 = s10.i();
        if (!i12) {
            fVar7 = fVar7.k(s10);
            fVar3 = fVar8.k(s10);
        } else {
            fVar3 = fVar8;
        }
        f a10 = fVar3.a(fVar);
        f a11 = fVar7.a(fVar2);
        if (a11.j()) {
            return a10.j() ? M() : i10.w();
        }
        if (n10.j()) {
            i B = B();
            f q10 = B.q();
            f r10 = B.r();
            f d10 = r10.a(o10).d(q10);
            fVar5 = d10.p().a(d10).a(q10).a(i10.o());
            if (fVar5.j()) {
                return new z0(i10, fVar5, i10.q().o());
            }
            fVar4 = d10.k(q10.a(fVar5)).a(fVar5).a(r10).d(fVar5).a(fVar5);
            fVar6 = i10.n(d.f100195b);
        } else {
            f p10 = a11.p();
            f k10 = a10.k(fVar7);
            f k11 = a10.k(fVar2);
            f k12 = k10.k(k11);
            if (k12.j()) {
                return new z0(i10, k12, i10.q().o());
            }
            f k13 = a10.k(p10);
            f k14 = !i12 ? k13.k(s10) : k13;
            f r11 = k11.a(p10).r(k14, fVar8.a(fVar9));
            if (!i11) {
                k14 = k14.k(fVar9);
            }
            fVar5 = k12;
            fVar6 = k14;
            fVar4 = r11;
        }
        return new z0(i10, fVar5, fVar4, new f[]{fVar6});
    }

    /* access modifiers changed from: protected */
    public i d() {
        return new z0((e) null, f(), g());
    }

    /* access modifiers changed from: protected */
    public boolean h() {
        f n10 = n();
        return !n10.j() && o().u() != n10.u();
    }

    public f r() {
        f fVar = this.f100277b;
        f fVar2 = this.f100278c;
        if (v() || fVar.j()) {
            return fVar2;
        }
        f k10 = fVar2.a(fVar).k(fVar);
        f fVar3 = this.f100279d[0];
        return !fVar3.i() ? k10.d(fVar3) : k10;
    }
}
