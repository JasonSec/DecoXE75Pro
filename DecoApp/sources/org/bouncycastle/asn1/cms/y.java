package org.bouncycastle.asn1.cms;

import java.math.BigInteger;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.x509.o;
import org.bouncycastle.asn1.x509.r1;
import org.bouncycastle.asn1.x509.w1;

public class y extends w {

    /* renamed from: a  reason: collision with root package name */
    private d f96012a;

    /* renamed from: b  reason: collision with root package name */
    private t f96013b;

    public y(f0 f0Var) {
        this.f96012a = d.L(f0Var.c0(0));
        this.f96013b = (t) f0Var.c0(1);
    }

    public y(d dVar, BigInteger bigInteger) {
        this.f96012a = dVar;
        this.f96013b = new t(bigInteger);
    }

    public y(o oVar) {
        this.f96012a = oVar.Q();
        this.f96013b = oVar.S();
    }

    public y(r1 r1Var) {
        this.f96012a = r1Var.Q();
        this.f96013b = r1Var.S();
    }

    public y(w1 w1Var, BigInteger bigInteger) {
        this.f96012a = d.L(w1Var);
        this.f96013b = new t(bigInteger);
    }

    public y(w1 w1Var, t tVar) {
        this.f96012a = d.L(w1Var);
        this.f96013b = tVar;
    }

    public static y J(Object obj) {
        if (obj instanceof y) {
            return (y) obj;
        }
        if (obj != null) {
            return new y(f0.a0(obj));
        }
        return null;
    }

    public d K() {
        return this.f96012a;
    }

    public t L() {
        return this.f96013b;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f96012a);
        iVar.a(this.f96013b);
        return new j2(iVar);
    }
}
