package org.bouncycastle.cert.cmp;

import gn.h;
import java.math.BigInteger;
import org.bouncycastle.asn1.cmp.i0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.x509.c1;

public class i {

    /* renamed from: a  reason: collision with root package name */
    private h f97825a = new h();

    public h a() {
        return new h(new i0(this.f97825a.b()));
    }

    public i b(d dVar) {
        if (dVar != null) {
            this.f97825a.e(dVar);
        }
        return this;
    }

    public i c(c1 c1Var) {
        if (c1Var != null) {
            this.f97825a.g(c1Var);
        }
        return this;
    }

    public i d(BigInteger bigInteger) {
        if (bigInteger != null) {
            this.f97825a.h(new t(bigInteger));
        }
        return this;
    }

    public i e(d dVar) {
        if (dVar != null) {
            this.f97825a.j(dVar);
        }
        return this;
    }
}
