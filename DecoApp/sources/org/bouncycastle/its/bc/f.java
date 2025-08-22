package org.bouncycastle.its.bc;

import org.bouncycastle.asn1.sec.d;
import org.bouncycastle.asn1.teletrust.a;
import org.bouncycastle.asn1.teletrust.b;
import org.bouncycastle.asn1.x9.l;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.params.c;
import org.bouncycastle.crypto.params.k0;
import org.bouncycastle.crypto.params.m0;
import org.bouncycastle.its.e;
import org.bouncycastle.math.ec.i;
import org.bouncycastle.oer.its.e1;
import org.bouncycastle.oer.its.p;
import org.bouncycastle.oer.its.q;
import org.bouncycastle.oer.its.r;

public class f extends e {
    public f(c cVar) {
        super(b((m0) cVar));
    }

    public f(e1 e1Var) {
        super(e1Var);
    }

    static e1 b(m0 m0Var) {
        y j10 = ((k0) m0Var.f()).j();
        i g10 = m0Var.g();
        if (j10.T(d.H)) {
            return new e1(0, q.K().f(g10.f().v(), g10.g().v()));
        }
        if (j10.T(b.f97027u)) {
            return new e1(1, q.K().f(g10.f().v(), g10.g().v()));
        }
        if (j10.T(b.f97031y)) {
            return new e1(3, r.K().f(g10.f().v(), g10.g().v()));
        }
        throw new IllegalArgumentException("unknown curve in public encryption key");
    }

    public c c() {
        l lVar;
        y yVar;
        int K = this.f16387a.K();
        if (K != 0) {
            if (K == 1) {
                yVar = b.f97027u;
            } else if (K == 3) {
                yVar = b.f97031y;
            } else {
                throw new IllegalStateException("unknown key type");
            }
            lVar = a.i(yVar);
        } else {
            yVar = d.H;
            lVar = org.bouncycastle.asn1.nist.c.c(yVar);
        }
        org.bouncycastle.math.ec.e K2 = lVar.K();
        if (this.f16387a.L() instanceof p) {
            p pVar = (p) this.f16387a.L();
            if ((pVar instanceof q) || (pVar instanceof r)) {
                return new m0(K2.k(pVar.J()).B(), new k0(yVar, lVar));
            }
            throw new IllegalStateException("unknown key type");
        }
        throw new IllegalStateException("extension to public verification key not supported");
    }
}
