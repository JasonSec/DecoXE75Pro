package org.bouncycastle.asn1.pkcs;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;

public class h extends w {

    /* renamed from: a  reason: collision with root package name */
    t f96767a;

    /* renamed from: b  reason: collision with root package name */
    t f96768b;

    /* renamed from: c  reason: collision with root package name */
    t f96769c;

    public h(BigInteger bigInteger, BigInteger bigInteger2, int i10) {
        this.f96767a = new t(bigInteger);
        this.f96768b = new t(bigInteger2);
        this.f96769c = i10 != 0 ? new t((long) i10) : null;
    }

    private h(f0 f0Var) {
        Enumeration d02 = f0Var.d0();
        this.f96767a = t.Z(d02.nextElement());
        this.f96768b = t.Z(d02.nextElement());
        this.f96769c = d02.hasMoreElements() ? (t) d02.nextElement() : null;
    }

    public static h K(Object obj) {
        if (obj instanceof h) {
            return (h) obj;
        }
        if (obj != null) {
            return new h(f0.a0(obj));
        }
        return null;
    }

    public BigInteger J() {
        return this.f96768b.b0();
    }

    public BigInteger L() {
        t tVar = this.f96769c;
        if (tVar == null) {
            return null;
        }
        return tVar.b0();
    }

    public BigInteger Q() {
        return this.f96767a.b0();
    }

    public c0 o() {
        i iVar = new i(3);
        iVar.a(this.f96767a);
        iVar.a(this.f96768b);
        if (L() != null) {
            iVar.a(this.f96769c);
        }
        return new j2(iVar);
    }
}
