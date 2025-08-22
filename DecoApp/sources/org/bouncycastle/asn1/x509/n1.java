package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;

public class n1 extends w {

    /* renamed from: a  reason: collision with root package name */
    c0 f97413a;

    /* renamed from: b  reason: collision with root package name */
    h0 f97414b;

    /* renamed from: c  reason: collision with root package name */
    o0 f97415c;

    private n1(f0 f0Var) {
        int i10;
        if (f0Var.size() <= 3) {
            if (!(f0Var.c0(0) instanceof n0)) {
                this.f97413a = c0.L(f0Var.c0(0));
                i10 = 1;
            } else {
                i10 = 0;
            }
            while (i10 != f0Var.size()) {
                n0 k02 = n0.k0(f0Var.c0(i10));
                if (k02.n() == 0) {
                    this.f97414b = h0.K(k02, false);
                } else if (k02.n() == 1) {
                    this.f97415c = o0.Q(k02, false);
                } else {
                    throw new IllegalArgumentException("Bad tag number: " + k02.n());
                }
                i10++;
            }
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
    }

    public n1(c0 c0Var) {
        this(c0Var, (h0) null, (o0) null);
    }

    public n1(c0 c0Var, h0 h0Var) {
        this(c0Var, h0Var, (o0) null);
    }

    public n1(c0 c0Var, h0 h0Var, o0 o0Var) {
        this.f97413a = c0Var;
        this.f97414b = h0Var;
        this.f97415c = o0Var;
    }

    public n1(c0 c0Var, o0 o0Var) {
        this(c0Var, (h0) null, o0Var);
    }

    public static n1 K(Object obj) {
        if (obj instanceof n1) {
            return (n1) obj;
        }
        if (obj != null) {
            return new n1(f0.a0(obj));
        }
        return null;
    }

    public static n1 L(n0 n0Var, boolean z10) {
        return K(f0.b0(n0Var, z10));
    }

    public h0 J() {
        return this.f97414b;
    }

    public c0 Q() {
        return this.f97413a;
    }

    public o0 S() {
        return this.f97415c;
    }

    public c0 o() {
        i iVar = new i(3);
        c0 c0Var = this.f97413a;
        if (c0Var != null) {
            iVar.a(c0Var);
        }
        h0 h0Var = this.f97414b;
        if (h0Var != null) {
            iVar.a(new n2(false, 0, (h) h0Var));
        }
        o0 o0Var = this.f97415c;
        if (o0Var != null) {
            iVar.a(new n2(false, 1, (h) o0Var));
        }
        return new j2(iVar);
    }
}
