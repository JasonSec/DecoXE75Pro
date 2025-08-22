package org.bouncycastle.math.ec.custom.sec;

import org.bouncycastle.math.ec.d;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.math.ec.i;
import vo.n;
import vo.o;

public class v2 extends i.b {
    v2(e eVar, f fVar, f fVar2) {
        super(eVar, fVar, fVar2);
    }

    v2(e eVar, f fVar, f fVar2, f[] fVarArr) {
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
        return new v2(this.f100276a, fVar, fVar2.a(fVar3), new f[]{fVar3});
    }

    public i M() {
        long[] jArr;
        if (v()) {
            return this;
        }
        e i10 = i();
        r2 r2Var = (r2) this.f100277b;
        if (r2Var.j()) {
            return i10.w();
        }
        r2 r2Var2 = (r2) this.f100278c;
        r2 r2Var3 = (r2) this.f100279d[0];
        long[] c10 = n.c();
        long[] c11 = n.c();
        long[] s10 = r2Var3.i() ? null : q2.s(r2Var3.f100110g);
        long[] jArr2 = r2Var2.f100110g;
        if (s10 == null) {
            jArr = r2Var3.f100110g;
        } else {
            q2.q(jArr2, s10, c10);
            q2.w(r2Var3.f100110g, c11);
            jArr2 = c10;
            jArr = c11;
        }
        long[] c12 = n.c();
        q2.w(r2Var2.f100110g, c12);
        q2.d(jArr2, jArr, c12);
        if (n.h(c12)) {
            return new v2(i10, new r2(c12), u2.f100147v);
        }
        long[] d10 = n.d();
        q2.p(c12, jArr2, d10);
        r2 r2Var4 = new r2(c10);
        q2.w(c12, r2Var4.f100110g);
        r2 r2Var5 = new r2(c12);
        if (s10 != null) {
            long[] jArr3 = r2Var5.f100110g;
            q2.o(jArr3, jArr, jArr3);
        }
        long[] jArr4 = r2Var.f100110g;
        if (s10 != null) {
            q2.q(jArr4, s10, c11);
            jArr4 = c11;
        }
        q2.x(jArr4, d10);
        q2.t(d10, c11);
        q2.d(r2Var4.f100110g, r2Var5.f100110g, c11);
        return new v2(i10, r2Var4, new r2(c11), new f[]{r2Var5});
    }

    public i N(i iVar) {
        if (v()) {
            return iVar;
        }
        if (iVar.v()) {
            return M();
        }
        e i10 = i();
        r2 r2Var = (r2) this.f100277b;
        if (r2Var.j()) {
            return iVar;
        }
        r2 r2Var2 = (r2) iVar.n();
        r2 r2Var3 = (r2) iVar.s(0);
        if (r2Var2.j() || !r2Var3.i()) {
            return M().a(iVar);
        }
        r2 r2Var4 = (r2) this.f100278c;
        r2 r2Var5 = (r2) this.f100279d[0];
        r2 r2Var6 = (r2) iVar.o();
        long[] c10 = n.c();
        long[] c11 = n.c();
        long[] c12 = n.c();
        long[] c13 = n.c();
        q2.w(r2Var.f100110g, c10);
        q2.w(r2Var4.f100110g, c11);
        q2.w(r2Var5.f100110g, c12);
        q2.o(r2Var4.f100110g, r2Var5.f100110g, c13);
        q2.d(c12, c11, c13);
        long[] s10 = q2.s(c12);
        q2.q(r2Var6.f100110g, s10, c12);
        q2.b(c12, c11, c12);
        long[] d10 = n.d();
        q2.p(c12, c13, d10);
        q2.r(c10, s10, d10);
        q2.t(d10, c12);
        q2.q(r2Var2.f100110g, s10, c10);
        q2.b(c10, c13, c11);
        q2.w(c11, c11);
        if (n.h(c11)) {
            return n.h(c12) ? iVar.M() : i10.w();
        }
        if (n.h(c12)) {
            return new v2(i10, new r2(c12), u2.f100147v);
        }
        r2 r2Var7 = new r2();
        q2.w(c12, r2Var7.f100110g);
        long[] jArr = r2Var7.f100110g;
        q2.o(jArr, c10, jArr);
        r2 r2Var8 = new r2(c10);
        q2.o(c12, c11, r2Var8.f100110g);
        long[] jArr2 = r2Var8.f100110g;
        q2.q(jArr2, s10, jArr2);
        r2 r2Var9 = new r2(c11);
        q2.b(c12, c11, r2Var9.f100110g);
        long[] jArr3 = r2Var9.f100110g;
        q2.w(jArr3, jArr3);
        o.j1(18, d10);
        q2.p(r2Var9.f100110g, c13, d10);
        q2.f(r2Var6.f100110g, c13);
        q2.p(c13, r2Var8.f100110g, d10);
        q2.t(d10, r2Var9.f100110g);
        return new v2(i10, r2Var7, r2Var9, new f[]{r2Var8});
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
            r2Var = (r2) d10.p().a(d10).a(r2Var10).b();
            if (r2Var.j()) {
                return new v2(i10, r2Var, u2.f100147v);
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
                return new v2(i10, r2Var11, u2.f100147v);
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
        return new v2(i10, r2Var, r2Var3, new f[]{r2Var2});
    }

    /* access modifiers changed from: protected */
    public i d() {
        return new v2((e) null, f(), g());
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
