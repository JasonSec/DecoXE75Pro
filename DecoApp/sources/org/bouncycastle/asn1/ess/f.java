package org.bouncycastle.asn1.ess;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.s0;

public class f extends w {

    /* renamed from: a  reason: collision with root package name */
    f0 f96335a;

    /* renamed from: b  reason: collision with root package name */
    f0 f96336b;

    public f(e eVar) {
        this.f96335a = new j2((h) eVar);
    }

    private f(f0 f0Var) {
        if (f0Var.size() < 1 || f0Var.size() > 2) {
            throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
        }
        this.f96335a = f0.a0(f0Var.c0(0));
        if (f0Var.size() > 1) {
            this.f96336b = f0.a0(f0Var.c0(1));
        }
    }

    public static f K(Object obj) {
        if (obj instanceof f) {
            return (f) obj;
        }
        if (obj != null) {
            return new f(f0.a0(obj));
        }
        return null;
    }

    public e[] J() {
        e[] eVarArr = new e[this.f96335a.size()];
        for (int i10 = 0; i10 != this.f96335a.size(); i10++) {
            eVarArr[i10] = e.L(this.f96335a.c0(i10));
        }
        return eVarArr;
    }

    public s0[] L() {
        f0 f0Var = this.f96336b;
        if (f0Var == null) {
            return null;
        }
        s0[] s0VarArr = new s0[f0Var.size()];
        for (int i10 = 0; i10 != this.f96336b.size(); i10++) {
            s0VarArr[i10] = s0.J(this.f96336b.c0(i10));
        }
        return s0VarArr;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f96335a);
        f0 f0Var = this.f96336b;
        if (f0Var != null) {
            iVar.a(f0Var);
        }
        return new j2(iVar);
    }
}
