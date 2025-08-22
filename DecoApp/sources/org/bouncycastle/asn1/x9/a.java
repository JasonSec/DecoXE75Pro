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

public class a extends w {

    /* renamed from: a  reason: collision with root package name */
    private t f97703a;

    /* renamed from: b  reason: collision with root package name */
    private t f97704b;

    /* renamed from: c  reason: collision with root package name */
    private t f97705c;

    /* renamed from: d  reason: collision with root package name */
    private t f97706d;

    /* renamed from: e  reason: collision with root package name */
    private c f97707e;

    public a(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, c cVar) {
        if (bigInteger == null) {
            throw new IllegalArgumentException("'p' cannot be null");
        } else if (bigInteger2 == null) {
            throw new IllegalArgumentException("'g' cannot be null");
        } else if (bigInteger3 != null) {
            this.f97703a = new t(bigInteger);
            this.f97704b = new t(bigInteger2);
            this.f97705c = new t(bigInteger3);
            this.f97706d = new t(bigInteger4);
            this.f97707e = cVar;
        } else {
            throw new IllegalArgumentException("'q' cannot be null");
        }
    }

    private a(f0 f0Var) {
        if (f0Var.size() < 3 || f0Var.size() > 5) {
            throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
        }
        Enumeration d02 = f0Var.d0();
        this.f97703a = t.Z(d02.nextElement());
        this.f97704b = t.Z(d02.nextElement());
        this.f97705c = t.Z(d02.nextElement());
        h S = S(d02);
        if (S != null && (S instanceof t)) {
            this.f97706d = t.Z(S);
            S = S(d02);
        }
        if (S != null) {
            this.f97707e = c.J(S.o());
        }
    }

    public a(t tVar, t tVar2, t tVar3, t tVar4, c cVar) {
        if (tVar == null) {
            throw new IllegalArgumentException("'p' cannot be null");
        } else if (tVar2 == null) {
            throw new IllegalArgumentException("'g' cannot be null");
        } else if (tVar3 != null) {
            this.f97703a = tVar;
            this.f97704b = tVar2;
            this.f97705c = tVar3;
            this.f97706d = tVar4;
            this.f97707e = cVar;
        } else {
            throw new IllegalArgumentException("'q' cannot be null");
        }
    }

    public static a K(Object obj) {
        if (obj == null || (obj instanceof a)) {
            return (a) obj;
        }
        if (obj instanceof f0) {
            return new a((f0) obj);
        }
        throw new IllegalArgumentException("Invalid DHDomainParameters: " + obj.getClass().getName());
    }

    public static a L(n0 n0Var, boolean z10) {
        return K(f0.b0(n0Var, z10));
    }

    private static h S(Enumeration enumeration) {
        if (enumeration.hasMoreElements()) {
            return (h) enumeration.nextElement();
        }
        return null;
    }

    public t J() {
        return this.f97704b;
    }

    public t Q() {
        return this.f97706d;
    }

    public t T() {
        return this.f97703a;
    }

    public t V() {
        return this.f97705c;
    }

    public c W() {
        return this.f97707e;
    }

    public c0 o() {
        i iVar = new i(5);
        iVar.a(this.f97703a);
        iVar.a(this.f97704b);
        iVar.a(this.f97705c);
        t tVar = this.f97706d;
        if (tVar != null) {
            iVar.a(tVar);
        }
        c cVar = this.f97707e;
        if (cVar != null) {
            iVar.a(cVar);
        }
        return new j2(iVar);
    }
}
