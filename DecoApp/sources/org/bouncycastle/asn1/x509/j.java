package org.bouncycastle.asn1.x509;

import java.math.BigInteger;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;

public class j extends w {

    /* renamed from: a  reason: collision with root package name */
    f f97324a;

    /* renamed from: b  reason: collision with root package name */
    t f97325b;

    public j(int i10) {
        this.f97324a = f.c0(false);
        this.f97325b = null;
        this.f97324a = f.c0(true);
        this.f97325b = new t((long) i10);
    }

    private j(f0 f0Var) {
        this.f97324a = f.c0(false);
        this.f97325b = null;
        if (f0Var.size() == 0) {
            this.f97324a = null;
            this.f97325b = null;
            return;
        }
        if (f0Var.c0(0) instanceof f) {
            this.f97324a = f.a0(f0Var.c0(0));
        } else {
            this.f97324a = null;
            this.f97325b = t.Z(f0Var.c0(0));
        }
        if (f0Var.size() <= 1) {
            return;
        }
        if (this.f97324a != null) {
            this.f97325b = t.Z(f0Var.c0(1));
            return;
        }
        throw new IllegalArgumentException("wrong sequence in constructor");
    }

    public j(boolean z10) {
        this.f97324a = f.c0(false);
        this.f97325b = null;
        if (z10) {
            this.f97324a = f.c0(true);
        } else {
            this.f97324a = null;
        }
        this.f97325b = null;
    }

    public static j J(z zVar) {
        return K(z.W(zVar, y.f97632j));
    }

    public static j K(Object obj) {
        if (obj instanceof j) {
            return (j) obj;
        }
        if (obj instanceof t1) {
            return K(t1.a((t1) obj));
        }
        if (obj != null) {
            return new j(f0.a0(obj));
        }
        return null;
    }

    public static j L(n0 n0Var, boolean z10) {
        return K(f0.b0(n0Var, z10));
    }

    public BigInteger Q() {
        t tVar = this.f97325b;
        if (tVar != null) {
            return tVar.c0();
        }
        return null;
    }

    public boolean S() {
        f fVar = this.f97324a;
        return fVar != null && fVar.d0();
    }

    public c0 o() {
        i iVar = new i(2);
        f fVar = this.f97324a;
        if (fVar != null) {
            iVar.a(fVar);
        }
        t tVar = this.f97325b;
        if (tVar != null) {
            iVar.a(tVar);
        }
        return new j2(iVar);
    }

    public String toString() {
        StringBuilder sb2;
        if (this.f97325b == null) {
            sb2 = new StringBuilder();
            sb2.append("BasicConstraints: isCa(");
            sb2.append(S());
            sb2.append(")");
        } else {
            sb2 = new StringBuilder();
            sb2.append("BasicConstraints: isCa(");
            sb2.append(S());
            sb2.append("), pathLenConstraint = ");
            sb2.append(this.f97325b.c0());
        }
        return sb2.toString();
    }
}
