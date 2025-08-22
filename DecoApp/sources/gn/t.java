package gn;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.asn1.x509.c1;

public class t extends w {

    /* renamed from: a  reason: collision with root package name */
    private b0 f87746a;

    /* renamed from: b  reason: collision with root package name */
    private q f87747b;

    /* renamed from: c  reason: collision with root package name */
    private c1 f87748c;

    public t(q qVar, c1 c1Var) {
        this.f87747b = qVar;
        this.f87748c = c1Var;
    }

    private t(f0 f0Var) {
        h c02 = f0Var.c0(0);
        if (c02 instanceof n0) {
            n0 n0Var = (n0) c02;
            if (n0Var.n() == 0) {
                this.f87746a = b0.K(n0Var.m0());
            } else {
                throw new IllegalArgumentException("Unknown authInfo tag: " + n0Var.n());
            }
        } else {
            this.f87747b = q.K(c02);
        }
        this.f87748c = c1.L(f0Var.c0(1));
    }

    public t(b0 b0Var, c1 c1Var) {
        this.f87746a = b0Var;
        this.f87748c = c1Var;
    }

    public static t J(Object obj) {
        if (obj instanceof t) {
            return (t) obj;
        }
        if (obj != null) {
            return new t(f0.a0(obj));
        }
        return null;
    }

    public c1 K() {
        return this.f87748c;
    }

    public q L() {
        return this.f87747b;
    }

    public b0 Q() {
        return this.f87746a;
    }

    public c0 o() {
        i iVar = new i(2);
        b0 b0Var = this.f87746a;
        if (b0Var != null) {
            iVar.a(new n2(false, 0, (h) b0Var));
        } else {
            iVar.a(this.f87747b);
        }
        iVar.a(this.f87748c);
        return new j2(iVar);
    }
}
