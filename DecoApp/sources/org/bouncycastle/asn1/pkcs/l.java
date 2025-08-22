package org.bouncycastle.asn1.pkcs;

import java.math.BigInteger;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.x509.w1;

public class l extends w {

    /* renamed from: a  reason: collision with root package name */
    d f96774a;

    /* renamed from: b  reason: collision with root package name */
    t f96775b;

    private l(f0 f0Var) {
        this.f96774a = d.L(f0Var.c0(0));
        this.f96775b = (t) f0Var.c0(1);
    }

    public l(d dVar, BigInteger bigInteger) {
        this.f96774a = dVar;
        this.f96775b = new t(bigInteger);
    }

    public l(w1 w1Var, BigInteger bigInteger) {
        this.f96774a = d.L(w1Var.o());
        this.f96775b = new t(bigInteger);
    }

    public l(w1 w1Var, t tVar) {
        this.f96774a = d.L(w1Var.o());
        this.f96775b = tVar;
    }

    public static l K(Object obj) {
        if (obj instanceof l) {
            return (l) obj;
        }
        if (obj != null) {
            return new l(f0.a0(obj));
        }
        return null;
    }

    public t J() {
        return this.f96775b;
    }

    public d L() {
        return this.f96774a;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f96774a);
        iVar.a(this.f96775b);
        return new j2(iVar);
    }
}
