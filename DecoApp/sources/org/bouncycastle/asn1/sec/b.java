package org.bouncycastle.asn1.sec;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;

public class b extends w {

    /* renamed from: a  reason: collision with root package name */
    private f0 f96931a;

    public b(BigInteger bigInteger) {
        byte[] c10 = org.bouncycastle.util.b.c(bigInteger);
        i iVar = new i(2);
        iVar.a(new t(1));
        iVar.a(new f2(c10));
        this.f96931a = new j2(iVar);
    }

    public b(BigInteger bigInteger, d dVar, h hVar) {
        byte[] c10 = org.bouncycastle.util.b.c(bigInteger);
        i iVar = new i(4);
        iVar.a(new t(1));
        iVar.a(new f2(c10));
        if (hVar != null) {
            iVar.a(new n2(true, 0, hVar));
        }
        if (dVar != null) {
            iVar.a(new n2(true, 1, (h) dVar));
            iVar.a(new n2(true, 1, (h) dVar));
        }
        this.f96931a = new j2(iVar);
    }

    public b(BigInteger bigInteger, h hVar) {
        this(bigInteger, (d) null, hVar);
    }

    public b(f0 f0Var) {
        this.f96931a = f0Var;
    }

    private c0 K(int i10) {
        Enumeration d02 = this.f96931a.d0();
        while (d02.hasMoreElements()) {
            h hVar = (h) d02.nextElement();
            if (hVar instanceof n0) {
                n0 n0Var = (n0) hVar;
                if (n0Var.n() == i10) {
                    return n0Var.m0().o();
                }
            }
        }
        return null;
    }

    public BigInteger J() {
        return new BigInteger(1, ((z) this.f96931a.c0(1)).b0());
    }

    public c0 L() {
        return K(0);
    }

    public d Q() {
        return (d) K(1);
    }

    public c0 o() {
        return this.f96931a;
    }
}
