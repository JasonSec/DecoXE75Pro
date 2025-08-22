package org.bouncycastle.asn1.ocsp;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.o;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.u1;
import org.bouncycastle.asn1.x509.z;

public class l extends w {

    /* renamed from: g  reason: collision with root package name */
    private static final t f96665g = new t(0);

    /* renamed from: a  reason: collision with root package name */
    private boolean f96666a;

    /* renamed from: b  reason: collision with root package name */
    private t f96667b;

    /* renamed from: c  reason: collision with root package name */
    private j f96668c;

    /* renamed from: d  reason: collision with root package name */
    private o f96669d;

    /* renamed from: e  reason: collision with root package name */
    private f0 f96670e;

    /* renamed from: f  reason: collision with root package name */
    private z f96671f;

    private l(f0 f0Var) {
        int i10 = 0;
        if (!(f0Var.c0(0) instanceof n0) || ((n0) f0Var.c0(0)).n() != 0) {
            this.f96667b = f96665g;
        } else {
            this.f96666a = true;
            this.f96667b = t.a0((n0) f0Var.c0(0), true);
            i10 = 1;
        }
        int i11 = i10 + 1;
        this.f96668c = j.J(f0Var.c0(i10));
        int i12 = i11 + 1;
        this.f96669d = o.d0(f0Var.c0(i11));
        int i13 = i12 + 1;
        this.f96670e = (f0) f0Var.c0(i12);
        if (f0Var.size() > i13) {
            this.f96671f = z.Y((n0) f0Var.c0(i13), true);
        }
    }

    public l(j jVar, o oVar, f0 f0Var, u1 u1Var) {
        this(f96665g, jVar, o.d0(oVar), f0Var, z.X(u1Var));
    }

    public l(j jVar, o oVar, f0 f0Var, z zVar) {
        this(f96665g, jVar, oVar, f0Var, zVar);
    }

    public l(t tVar, j jVar, o oVar, f0 f0Var, z zVar) {
        this.f96667b = tVar;
        this.f96668c = jVar;
        this.f96669d = oVar;
        this.f96670e = f0Var;
        this.f96671f = zVar;
    }

    public static l J(Object obj) {
        if (obj instanceof l) {
            return (l) obj;
        }
        if (obj != null) {
            return new l(f0.a0(obj));
        }
        return null;
    }

    public static l K(n0 n0Var, boolean z10) {
        return J(f0.b0(n0Var, z10));
    }

    public o L() {
        return this.f96669d;
    }

    public j Q() {
        return this.f96668c;
    }

    public z S() {
        return this.f96671f;
    }

    public f0 T() {
        return this.f96670e;
    }

    public t V() {
        return this.f96667b;
    }

    public c0 o() {
        i iVar = new i(5);
        if (this.f96666a || !this.f96667b.T(f96665g)) {
            iVar.a(new n2(true, 0, (h) this.f96667b));
        }
        iVar.a(this.f96668c);
        iVar.a(this.f96669d);
        iVar.a(this.f96670e);
        z zVar = this.f96671f;
        if (zVar != null) {
            iVar.a(new n2(true, 1, (h) zVar));
        }
        return new j2(iVar);
    }
}
