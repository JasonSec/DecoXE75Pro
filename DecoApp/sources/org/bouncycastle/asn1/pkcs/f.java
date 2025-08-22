package org.bouncycastle.asn1.pkcs;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.x509.w1;

public class f extends w {

    /* renamed from: a  reason: collision with root package name */
    t f96760a;

    /* renamed from: b  reason: collision with root package name */
    d f96761b;

    /* renamed from: c  reason: collision with root package name */
    c1 f96762c;

    /* renamed from: d  reason: collision with root package name */
    h0 f96763d;

    private f(f0 f0Var) {
        this.f96760a = new t(0);
        this.f96763d = null;
        this.f96760a = (t) f0Var.c0(0);
        this.f96761b = d.L(f0Var.c0(1));
        this.f96762c = c1.L(f0Var.c0(2));
        if (f0Var.size() > 3) {
            this.f96763d = h0.a0((n0) f0Var.c0(3), false);
        }
        T(this.f96763d);
        if (this.f96761b == null || this.f96760a == null || this.f96762c == null) {
            throw new IllegalArgumentException("Not all mandatory fields set in CertificationRequestInfo generator.");
        }
    }

    public f(d dVar, c1 c1Var, h0 h0Var) {
        this.f96760a = new t(0);
        this.f96763d = null;
        if (dVar == null || c1Var == null) {
            throw new IllegalArgumentException("Not all mandatory fields set in CertificationRequestInfo generator.");
        }
        T(h0Var);
        this.f96761b = dVar;
        this.f96762c = c1Var;
        this.f96763d = h0Var;
    }

    public f(w1 w1Var, c1 c1Var, h0 h0Var) {
        this(d.L(w1Var.o()), c1Var, h0Var);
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

    private static void T(h0 h0Var) {
        if (h0Var != null) {
            Enumeration c02 = h0Var.c0();
            while (c02.hasMoreElements()) {
                a Q = a.Q(c02.nextElement());
                if (Q.J().T(s.f96808f6) && Q.K().size() != 1) {
                    throw new IllegalArgumentException("challengePassword attribute must have one value");
                }
            }
        }
    }

    public h0 J() {
        return this.f96763d;
    }

    public d L() {
        return this.f96761b;
    }

    public c1 Q() {
        return this.f96762c;
    }

    public t S() {
        return this.f96760a;
    }

    public c0 o() {
        i iVar = new i(4);
        iVar.a(this.f96760a);
        iVar.a(this.f96761b);
        iVar.a(this.f96762c);
        h0 h0Var = this.f96763d;
        if (h0Var != null) {
            iVar.a(new n2(false, 0, (h) h0Var));
        }
        return new j2(iVar);
    }
}
