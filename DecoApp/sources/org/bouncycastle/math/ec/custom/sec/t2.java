package org.bouncycastle.math.ec.custom.sec;

import org.bouncycastle.math.ec.d;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.math.ec.i;
import vo.n;

public class t2 extends i.b {
    t2(e eVar, f fVar, f fVar2) {
        super(eVar, fVar, fVar2);
    }

    t2(e eVar, f fVar, f fVar2, f[] fVarArr) {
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
        return new t2(this.f100276a, fVar, fVar2.a(fVar3), new f[]{fVar3});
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
        f p10 = i11 ? fVar3 : fVar3.p();
        f a10 = i11 ? fVar2.p().a(fVar2) : fVar2.a(fVar3).k(fVar2);
        if (a10.j()) {
            return new t2(i10, a10, i10.q());
        }
        f p11 = a10.p();
        f k10 = i11 ? a10 : a10.k(p10);
        f p12 = fVar2.a(fVar).p();
        if (!i11) {
            fVar3 = p10.p();
        }
        return new t2(i10, p11, p12.a(a10).a(p10).k(p12).a(fVar3).a(p11).a(k10), new f[]{k10});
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
        f a10 = p11.a(fVar2.k(fVar3));
        f b10 = o10.b();
        f m10 = b10.k(p12).a(p11).m(a10, p10, p12);
        f k10 = n10.k(p12);
        f p13 = k10.a(a10).p();
        if (p13.j()) {
            return m10.j() ? iVar.M() : i10.w();
        }
        if (m10.j()) {
            return new t2(i10, m10, i10.q());
        }
        f k11 = m10.p().k(k10);
        f k12 = m10.k(p13).k(p12);
        return new t2(i10, k11, m10.a(p13).p().m(a10, b10, k12), new f[]{k12});
    }

    public i a(i iVar) {
        long[] jArr;
        long[] jArr2;
        long[] jArr3;
        r2 r2Var;
        r2 r2Var2;
        r2 r2Var3;
        i iVar2 = iVar;
        if (v()) {
            return iVar2;
        }
        if (iVar.v()) {
            return this;
        }
        e i10 = i();
        r2 r2Var4 = (r2) this.f100277b;
        r2 r2Var5 = (r2) iVar.n();
        if (r2Var4.j()) {
            return r2Var5.j() ? i10.w() : iVar2.a(this);
        }
        r2 r2Var6 = (r2) this.f100278c;
        r2 r2Var7 = (r2) this.f100279d[0];
        r2 r2Var8 = (r2) iVar.o();
        r2 r2Var9 = (r2) iVar2.s(0);
        long[] c10 = n.c();
        long[] c11 = n.c();
        long[] c12 = n.c();
        long[] c13 = n.c();
        long[] s10 = r2Var7.i() ? null : q2.s(r2Var7.f100110g);
        if (s10 == null) {
            jArr = r2Var5.f100110g;
            jArr2 = r2Var8.f100110g;
        } else {
            q2.q(r2Var5.f100110g, s10, c11);
            q2.q(r2Var8.f100110g, s10, c13);
            jArr = c11;
            jArr2 = c13;
        }
        long[] s11 = r2Var9.i() ? null : q2.s(r2Var9.f100110g);
        long[] jArr4 = r2Var4.f100110g;
        if (s11 == null) {
            jArr3 = r2Var6.f100110g;
        } else {
            q2.q(jArr4, s11, c10);
            q2.q(r2Var6.f100110g, s11, c12);
            jArr4 = c10;
            jArr3 = c12;
        }
        q2.b(jArr3, jArr2, c12);
        q2.b(jArr4, jArr, c13);
        if (n.h(c13)) {
            return n.h(c12) ? M() : i10.w();
        }
        if (r2Var5.j()) {
            i B = B();
            r2 r2Var10 = (r2) B.q();
            f r10 = B.r();
            f d10 = r10.a(r2Var8).d(r2Var10);
            r2Var = (r2) d10.p().a(d10).a(r2Var10);
            if (r2Var.j()) {
                return new t2(i10, r2Var, i10.q());
            }
            r2Var3 = (r2) d10.k(r2Var10.a(r2Var)).a(r2Var).a(r10).d(r2Var).a(r2Var);
            r2Var2 = (r2) i10.n(d.f100195b);
        } else {
            q2.w(c13, c13);
            long[] s12 = q2.s(c12);
            q2.q(jArr4, s12, c10);
            q2.q(jArr, s12, c11);
            r2 r2Var11 = new r2(c10);
            q2.o(c10, c11, r2Var11.f100110g);
            if (r2Var11.j()) {
                return new t2(i10, r2Var11, i10.q());
            }
            r2 r2Var12 = new r2(c12);
            q2.q(c13, s12, r2Var12.f100110g);
            if (s11 != null) {
                long[] jArr5 = r2Var12.f100110g;
                q2.q(jArr5, s11, jArr5);
            }
            long[] d11 = n.d();
            q2.b(c11, c13, c13);
            q2.x(c13, d11);
            q2.b(r2Var6.f100110g, r2Var7.f100110g, c13);
            q2.p(c13, r2Var12.f100110g, d11);
            r2 r2Var13 = new r2(c13);
            q2.t(d11, r2Var13.f100110g);
            if (s10 != null) {
                long[] jArr6 = r2Var12.f100110g;
                q2.q(jArr6, s10, jArr6);
            }
            r2Var = r2Var11;
            r2Var3 = r2Var13;
            r2Var2 = r2Var12;
        }
        return new t2(i10, r2Var, r2Var3, new f[]{r2Var2});
    }

    /* access modifiers changed from: protected */
    public i d() {
        return new t2((e) null, f(), g());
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
