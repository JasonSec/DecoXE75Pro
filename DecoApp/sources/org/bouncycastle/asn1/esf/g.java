package org.bouncycastle.asn1.esf;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;

public class g extends w {

    /* renamed from: a  reason: collision with root package name */
    private f f96274a;

    /* renamed from: b  reason: collision with root package name */
    private k f96275b;

    /* renamed from: c  reason: collision with root package name */
    private o f96276c;

    public g(f fVar, k kVar, o oVar) {
        this.f96274a = fVar;
        this.f96275b = kVar;
        this.f96276c = oVar;
    }

    private g(f0 f0Var) {
        Enumeration d02 = f0Var.d0();
        while (d02.hasMoreElements()) {
            n0 n0Var = (n0) d02.nextElement();
            int n10 = n0Var.n();
            if (n10 == 0) {
                this.f96274a = f.K(n0Var.m0());
            } else if (n10 == 1) {
                this.f96275b = k.J(n0Var.m0());
            } else if (n10 == 2) {
                this.f96276c = o.J(n0Var.m0());
            } else {
                throw new IllegalArgumentException("illegal tag");
            }
        }
    }

    public static g K(Object obj) {
        if (obj instanceof g) {
            return (g) obj;
        }
        if (obj != null) {
            return new g(f0.a0(obj));
        }
        return null;
    }

    public f J() {
        return this.f96274a;
    }

    public k L() {
        return this.f96275b;
    }

    public o Q() {
        return this.f96276c;
    }

    public c0 o() {
        i iVar = new i(3);
        f fVar = this.f96274a;
        if (fVar != null) {
            iVar.a(new n2(true, 0, (h) fVar.o()));
        }
        k kVar = this.f96275b;
        if (kVar != null) {
            iVar.a(new n2(true, 1, (h) kVar.o()));
        }
        o oVar = this.f96276c;
        if (oVar != null) {
            iVar.a(new n2(true, 2, (h) oVar.o()));
        }
        return new j2(iVar);
    }
}
