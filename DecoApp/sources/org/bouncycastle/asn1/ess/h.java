package org.bouncycastle.asn1.ess;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.s0;

public class h extends w {

    /* renamed from: a  reason: collision with root package name */
    f0 f96339a;

    /* renamed from: b  reason: collision with root package name */
    f0 f96340b;

    public h(d dVar) {
        this.f96339a = new j2((org.bouncycastle.asn1.h) dVar);
    }

    private h(f0 f0Var) {
        if (f0Var.size() < 1 || f0Var.size() > 2) {
            throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
        }
        this.f96339a = f0.a0(f0Var.c0(0));
        if (f0Var.size() > 1) {
            this.f96340b = f0.a0(f0Var.c0(1));
        }
    }

    public h(d[] dVarArr) {
        this.f96339a = new j2((org.bouncycastle.asn1.h[]) dVarArr);
    }

    public h(d[] dVarArr, s0[] s0VarArr) {
        this.f96339a = new j2((org.bouncycastle.asn1.h[]) dVarArr);
        if (s0VarArr != null) {
            this.f96340b = new j2((org.bouncycastle.asn1.h[]) s0VarArr);
        }
    }

    public static h K(Object obj) {
        if (obj == null || (obj instanceof h)) {
            return (h) obj;
        }
        if (obj instanceof f0) {
            return new h((f0) obj);
        }
        return null;
    }

    public d[] J() {
        d[] dVarArr = new d[this.f96339a.size()];
        for (int i10 = 0; i10 != this.f96339a.size(); i10++) {
            dVarArr[i10] = d.L(this.f96339a.c0(i10));
        }
        return dVarArr;
    }

    public s0[] L() {
        f0 f0Var = this.f96340b;
        if (f0Var == null) {
            return null;
        }
        s0[] s0VarArr = new s0[f0Var.size()];
        for (int i10 = 0; i10 != this.f96340b.size(); i10++) {
            s0VarArr[i10] = s0.J(this.f96340b.c0(i10));
        }
        return s0VarArr;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f96339a);
        f0 f0Var = this.f96340b;
        if (f0Var != null) {
            iVar.a(f0Var);
        }
        return new j2(iVar);
    }
}
