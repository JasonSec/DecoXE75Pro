package org.bouncycastle.asn1.esf;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;

public class b extends w {

    /* renamed from: a  reason: collision with root package name */
    private y f96265a;

    /* renamed from: b  reason: collision with root package name */
    private f0 f96266b;

    private b(f0 f0Var) {
        this.f96265a = (y) f0Var.c0(0);
        if (f0Var.size() > 1) {
            this.f96266b = (f0) f0Var.c0(1);
        }
    }

    public b(y yVar) {
        this.f96265a = yVar;
    }

    public b(y yVar, f0 f0Var) {
        this.f96265a = yVar;
        this.f96266b = f0Var;
    }

    public static b L(Object obj) {
        return (obj == null || (obj instanceof b)) ? (b) obj : new b(f0.a0(obj));
    }

    public y J() {
        return this.f96265a;
    }

    public f0 K() {
        return this.f96266b;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f96265a);
        f0 f0Var = this.f96266b;
        if (f0Var != null) {
            iVar.a(f0Var);
        }
        return new j2(iVar);
    }
}
