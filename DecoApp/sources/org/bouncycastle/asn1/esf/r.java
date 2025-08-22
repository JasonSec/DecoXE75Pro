package org.bouncycastle.asn1.esf;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.k0;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.n0;
import org.bouncycastle.asn1.x509.u;

public class r extends w {

    /* renamed from: a  reason: collision with root package name */
    private n0 f96309a;

    /* renamed from: b  reason: collision with root package name */
    private u f96310b;

    private r(f0 f0Var) {
        Enumeration d02 = f0Var.d0();
        while (d02.hasMoreElements()) {
            h hVar = (h) d02.nextElement();
            if ((hVar instanceof u) || (hVar instanceof k0)) {
                this.f96310b = u.J(hVar);
            } else if ((hVar instanceof n0) || (hVar instanceof f0)) {
                this.f96309a = n0.K(hVar);
            } else {
                throw new IllegalArgumentException("Invalid element in 'SPUserNotice': " + hVar.getClass().getName());
            }
        }
    }

    public r(n0 n0Var, u uVar) {
        this.f96309a = n0Var;
        this.f96310b = uVar;
    }

    public static r K(Object obj) {
        if (obj instanceof r) {
            return (r) obj;
        }
        if (obj != null) {
            return new r(f0.a0(obj));
        }
        return null;
    }

    public u J() {
        return this.f96310b;
    }

    public n0 L() {
        return this.f96309a;
    }

    public c0 o() {
        i iVar = new i(2);
        n0 n0Var = this.f96309a;
        if (n0Var != null) {
            iVar.a(n0Var);
        }
        u uVar = this.f96310b;
        if (uVar != null) {
            iVar.a(uVar);
        }
        return new j2(iVar);
    }
}
