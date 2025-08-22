package org.bouncycastle.its.bc;

import org.bouncycastle.asn1.sec.d;
import org.bouncycastle.asn1.teletrust.a;
import org.bouncycastle.asn1.x9.l;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.params.c;
import org.bouncycastle.crypto.params.k0;
import org.bouncycastle.crypto.params.m0;
import org.bouncycastle.its.ITSPublicEncryptionKey;
import org.bouncycastle.math.ec.i;
import org.bouncycastle.oer.its.a2;
import org.bouncycastle.oer.its.b;
import org.bouncycastle.oer.its.d1;
import org.bouncycastle.oer.its.p;
import org.bouncycastle.oer.its.q;
import org.bouncycastle.oer.its.r;

public class e extends ITSPublicEncryptionKey {
    public e(c cVar) {
        super(b((m0) cVar));
    }

    public e(d1 d1Var) {
        super(d1Var);
    }

    static d1 b(m0 m0Var) {
        y j10 = ((k0) m0Var.f()).j();
        i g10 = m0Var.g();
        if (j10.T(d.H)) {
            return new d1(a2.f100578e, new b.a().b(0).c(q.K().f(g10.f().v(), g10.g().v())).a());
        }
        if (j10.T(org.bouncycastle.asn1.teletrust.b.f97027u)) {
            return new d1(a2.f100578e, new b.a().b(1).c(q.K().f(g10.f().v(), g10.g().v())).a());
        }
        throw new IllegalArgumentException("unknown curve in public encryption key");
    }

    public c c() {
        l lVar;
        y yVar;
        b J = this.f16354a.J();
        int J2 = J.J();
        if (J2 == 0) {
            yVar = d.H;
            lVar = org.bouncycastle.asn1.nist.c.c(yVar);
        } else if (J2 == 1) {
            yVar = org.bouncycastle.asn1.teletrust.b.f97027u;
            lVar = a.i(yVar);
        } else {
            throw new IllegalStateException("unknown key type");
        }
        org.bouncycastle.math.ec.e K = lVar.K();
        if (this.f16354a.J().L() instanceof p) {
            p pVar = (p) J.L();
            if ((pVar instanceof q) || (pVar instanceof r)) {
                return new m0(K.k(pVar.J()).B(), new k0(yVar, lVar));
            }
            throw new IllegalStateException("unknown key type");
        }
        throw new IllegalStateException("extension to public verification key not supported");
    }
}
