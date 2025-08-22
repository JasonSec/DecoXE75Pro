package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;

public class b extends w {

    /* renamed from: a  reason: collision with root package name */
    private y f97216a;

    /* renamed from: b  reason: collision with root package name */
    private h f97217b;

    private b(f0 f0Var) {
        if (f0Var.size() < 1 || f0Var.size() > 2) {
            throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
        }
        this.f97216a = y.e0(f0Var.c0(0));
        this.f97217b = f0Var.size() == 2 ? f0Var.c0(1) : null;
    }

    public b(y yVar) {
        this.f97216a = yVar;
    }

    public b(y yVar, h hVar) {
        this.f97216a = yVar;
        this.f97217b = hVar;
    }

    public static b K(Object obj) {
        if (obj instanceof b) {
            return (b) obj;
        }
        if (obj != null) {
            return new b(f0.a0(obj));
        }
        return null;
    }

    public static b L(n0 n0Var, boolean z10) {
        return K(f0.b0(n0Var, z10));
    }

    public y J() {
        return this.f97216a;
    }

    public h Q() {
        return this.f97217b;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f97216a);
        h hVar = this.f97217b;
        if (hVar != null) {
            iVar.a(hVar);
        }
        return new j2(iVar);
    }
}
