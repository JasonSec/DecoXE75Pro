package org.bouncycastle.cert.crmf;

import gn.f;
import gn.q;
import gn.s;
import gn.t;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.asn1.x509.c1;

public class o {

    /* renamed from: a  reason: collision with root package name */
    private f f97912a;

    /* renamed from: b  reason: collision with root package name */
    private c1 f97913b;

    /* renamed from: c  reason: collision with root package name */
    private b0 f97914c;

    /* renamed from: d  reason: collision with root package name */
    private q f97915d;

    public o(f fVar) {
        this.f97912a = fVar;
    }

    public o(c1 c1Var) {
        this.f97913b = c1Var;
    }

    public s a(org.bouncycastle.operator.f fVar) {
        t tVar;
        b0 b0Var = this.f97914c;
        if (b0Var == null || this.f97915d == null) {
            f fVar2 = this.f97912a;
            if (fVar2 != null) {
                b.b(fVar2, fVar.getOutputStream());
                tVar = null;
            } else if (b0Var != null) {
                t tVar2 = new t(b0Var, this.f97913b);
                b.b(tVar2, fVar.getOutputStream());
                tVar = tVar2;
            } else {
                tVar = new t(this.f97915d, this.f97913b);
                b.b(tVar, fVar.getOutputStream());
            }
            return new s(tVar, fVar.a(), new u1(fVar.getSignature()));
        }
        throw new IllegalStateException("name and publicKeyMAC cannot both be set.");
    }

    public o b(l lVar, char[] cArr) throws CRMFException {
        this.f97915d = lVar.a(cArr, this.f97913b);
        return this;
    }

    public o c(b0 b0Var) {
        this.f97914c = b0Var;
        return this;
    }
}
