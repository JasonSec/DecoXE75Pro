package org.bouncycastle.asn1.x509;

import java.io.IOException;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.o;
import org.bouncycastle.asn1.q0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.x500.d;

public class o1 {

    /* renamed from: h  reason: collision with root package name */
    private static final f0[] f97427h;

    /* renamed from: a  reason: collision with root package name */
    private t f97428a = new t(1);

    /* renamed from: b  reason: collision with root package name */
    private b f97429b;

    /* renamed from: c  reason: collision with root package name */
    private d f97430c;

    /* renamed from: d  reason: collision with root package name */
    private j1 f97431d;

    /* renamed from: e  reason: collision with root package name */
    private j1 f97432e = null;

    /* renamed from: f  reason: collision with root package name */
    private z f97433f = null;

    /* renamed from: g  reason: collision with root package name */
    private i f97434g = new i();

    static {
        f0[] f0VarArr = new f0[11];
        f97427h = f0VarArr;
        f0VarArr[0] = g(0);
        f0VarArr[1] = g(1);
        f0VarArr[2] = g(2);
        f0VarArr[3] = g(3);
        f0VarArr[4] = g(4);
        f0VarArr[5] = g(5);
        f0VarArr[6] = g(6);
        f0VarArr[7] = g(7);
        f0VarArr[8] = g(8);
        f0VarArr[9] = g(9);
        f0VarArr[10] = g(10);
    }

    private static f0 f(o oVar) {
        i iVar = new i(2);
        try {
            iVar.a(y.f97636n);
            iVar.a(new f2(oVar.getEncoded()));
            return new j2(iVar);
        } catch (IOException e10) {
            throw new IllegalArgumentException("error encoding reason: " + e10);
        }
    }

    private static f0 g(int i10) {
        i iVar = new i(2);
        m L = m.L(i10);
        try {
            iVar.a(y.f97634l);
            iVar.a(new f2(L.getEncoded()));
            return new j2(iVar);
        } catch (IOException e10) {
            throw new IllegalArgumentException("error encoding reason: " + e10);
        }
    }

    private void i(t tVar, j1 j1Var, f0 f0Var) {
        i iVar = new i(3);
        iVar.a(tVar);
        iVar.a(j1Var);
        if (f0Var != null) {
            iVar.a(f0Var);
        }
        e(new j2(iVar));
    }

    public void a(t tVar, q0 q0Var, int i10) {
        b(tVar, new j1((c0) q0Var), i10);
    }

    public void b(t tVar, j1 j1Var, int i10) {
        c(tVar, j1Var, i10, (o) null);
    }

    public void c(t tVar, j1 j1Var, int i10, o oVar) {
        j2 j2Var;
        f0 f0Var;
        if (i10 != 0) {
            i iVar = new i(2);
            f0[] f0VarArr = f97427h;
            if (i10 >= f0VarArr.length) {
                f0Var = g(i10);
            } else if (i10 >= 0) {
                f0Var = f0VarArr[i10];
            } else {
                throw new IllegalArgumentException("invalid reason value: " + i10);
            }
            iVar.a(f0Var);
            if (oVar != null) {
                iVar.a(f(oVar));
            }
            j2Var = new j2(iVar);
        } else if (oVar != null) {
            j2Var = new j2((h) f(oVar));
        } else {
            d(tVar, j1Var, (z) null);
            return;
        }
        i(tVar, j1Var, j2Var);
    }

    public void d(t tVar, j1 j1Var, z zVar) {
        i iVar = new i(3);
        iVar.a(tVar);
        iVar.a(j1Var);
        if (zVar != null) {
            iVar.a(zVar);
        }
        e(new j2(iVar));
    }

    public void e(f0 f0Var) {
        this.f97434g.a(f0Var);
    }

    public d1 h() {
        if (this.f97429b == null || this.f97430c == null || this.f97431d == null) {
            throw new IllegalStateException("Not all mandatory fields set in V2 TBSCertList generator.");
        }
        i iVar = new i(7);
        iVar.a(this.f97428a);
        iVar.a(this.f97429b);
        iVar.a(this.f97430c);
        iVar.a(this.f97431d);
        j1 j1Var = this.f97432e;
        if (j1Var != null) {
            iVar.a(j1Var);
        }
        if (this.f97434g.i() != 0) {
            iVar.a(new j2(this.f97434g));
        }
        z zVar = this.f97433f;
        if (zVar != null) {
            iVar.a(new n2(0, zVar));
        }
        return new d1(new j2(iVar));
    }

    public void j(z zVar) {
        this.f97433f = zVar;
    }

    public void k(u1 u1Var) {
        j(z.X(u1Var));
    }

    public void l(d dVar) {
        this.f97430c = dVar;
    }

    public void m(w1 w1Var) {
        this.f97430c = d.L(w1Var.o());
    }

    public void n(q0 q0Var) {
        this.f97432e = new j1((c0) q0Var);
    }

    public void o(j1 j1Var) {
        this.f97432e = j1Var;
    }

    public void p(b bVar) {
        this.f97429b = bVar;
    }

    public void q(q0 q0Var) {
        this.f97431d = new j1((c0) q0Var);
    }

    public void r(j1 j1Var) {
        this.f97431d = j1Var;
    }
}
