package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;

public class k1 extends w {

    /* renamed from: a  reason: collision with root package name */
    private final n0 f97364a;

    /* renamed from: b  reason: collision with root package name */
    private final u f97365b;

    private k1(f0 f0Var) {
        if (f0Var.size() == 2) {
            this.f97364a = n0.K(f0Var.c0(0));
            this.f97365b = u.J(f0Var.c0(1));
            return;
        }
        if (f0Var.size() == 1) {
            boolean z10 = f0Var.c0(0).o() instanceof f0;
            h c02 = f0Var.c0(0);
            if (z10) {
                this.f97364a = n0.K(c02);
            } else {
                this.f97365b = u.J(c02);
                this.f97364a = null;
                return;
            }
        } else if (f0Var.size() == 0) {
            this.f97364a = null;
        } else {
            throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
        }
        this.f97365b = null;
    }

    public k1(n0 n0Var, String str) {
        this(n0Var, new u(str));
    }

    public k1(n0 n0Var, u uVar) {
        this.f97364a = n0Var;
        this.f97365b = uVar;
    }

    public static k1 K(Object obj) {
        if (obj instanceof k1) {
            return (k1) obj;
        }
        if (obj != null) {
            return new k1(f0.a0(obj));
        }
        return null;
    }

    public u J() {
        return this.f97365b;
    }

    public n0 L() {
        return this.f97364a;
    }

    public c0 o() {
        i iVar = new i(2);
        n0 n0Var = this.f97364a;
        if (n0Var != null) {
            iVar.a(n0Var);
        }
        u uVar = this.f97365b;
        if (uVar != null) {
            iVar.a(uVar);
        }
        return new j2(iVar);
    }
}
