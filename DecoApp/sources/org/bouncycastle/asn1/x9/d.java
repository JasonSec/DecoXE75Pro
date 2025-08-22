package org.bouncycastle.asn1.x9;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;

public class d extends w {

    /* renamed from: a  reason: collision with root package name */
    private final t f97711a;

    /* renamed from: b  reason: collision with root package name */
    private final t f97712b;

    /* renamed from: c  reason: collision with root package name */
    private final t f97713c;

    /* renamed from: d  reason: collision with root package name */
    private final t f97714d;

    /* renamed from: e  reason: collision with root package name */
    private final h f97715e;

    public d(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, h hVar) {
        if (bigInteger == null) {
            throw new IllegalArgumentException("'p' cannot be null");
        } else if (bigInteger2 == null) {
            throw new IllegalArgumentException("'g' cannot be null");
        } else if (bigInteger3 != null) {
            this.f97711a = new t(bigInteger);
            this.f97712b = new t(bigInteger2);
            this.f97713c = new t(bigInteger3);
            this.f97714d = bigInteger4 != null ? new t(bigInteger4) : null;
            this.f97715e = hVar;
        } else {
            throw new IllegalArgumentException("'q' cannot be null");
        }
    }

    private d(f0 f0Var) {
        if (f0Var.size() < 3 || f0Var.size() > 5) {
            throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
        }
        Enumeration d02 = f0Var.d0();
        this.f97711a = t.Z(d02.nextElement());
        this.f97712b = t.Z(d02.nextElement());
        this.f97713c = t.Z(d02.nextElement());
        h S = S(d02);
        if (S == null || !(S instanceof t)) {
            this.f97714d = null;
        } else {
            this.f97714d = t.Z(S);
            S = S(d02);
        }
        if (S != null) {
            this.f97715e = h.J(S.o());
        } else {
            this.f97715e = null;
        }
    }

    public static d K(Object obj) {
        if (obj instanceof d) {
            return (d) obj;
        }
        if (obj != null) {
            return new d(f0.a0(obj));
        }
        return null;
    }

    public static d L(n0 n0Var, boolean z10) {
        return K(f0.b0(n0Var, z10));
    }

    private static h S(Enumeration enumeration) {
        if (enumeration.hasMoreElements()) {
            return (h) enumeration.nextElement();
        }
        return null;
    }

    public BigInteger J() {
        return this.f97712b.b0();
    }

    public BigInteger Q() {
        t tVar = this.f97714d;
        if (tVar == null) {
            return null;
        }
        return tVar.b0();
    }

    public BigInteger T() {
        return this.f97711a.b0();
    }

    public BigInteger V() {
        return this.f97713c.b0();
    }

    public h W() {
        return this.f97715e;
    }

    public c0 o() {
        i iVar = new i(5);
        iVar.a(this.f97711a);
        iVar.a(this.f97712b);
        iVar.a(this.f97713c);
        t tVar = this.f97714d;
        if (tVar != null) {
            iVar.a(tVar);
        }
        h hVar = this.f97715e;
        if (hVar != null) {
            iVar.a(hVar);
        }
        return new j2(iVar);
    }
}
