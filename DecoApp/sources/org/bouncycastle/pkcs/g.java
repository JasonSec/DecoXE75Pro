package org.bouncycastle.pkcs;

import java.io.IOException;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.pkcs.b;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.pkcs.t;
import org.bouncycastle.asn1.z2;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.e0;
import org.bouncycastle.cms.u;
import org.bouncycastle.operator.d0;

public class g {

    /* renamed from: a  reason: collision with root package name */
    private i f101194a = new i();

    private g b(d0 d0Var, f0 f0Var) throws IOException {
        try {
            this.f101194a.a(new u().c(new e0(f0Var.getEncoded()), d0Var).c());
            return this;
        } catch (CMSException e10) {
            throw new PKCSIOException(e10.getMessage(), e10.getCause());
        }
    }

    public g a(h hVar) throws IOException {
        this.f101194a.a(new org.bouncycastle.asn1.pkcs.g(s.S5, new f2(new z2((h) hVar.d()).getEncoded())));
        return this;
    }

    public g c(d0 d0Var, h hVar) throws IOException {
        return b(d0Var, new j2((h) hVar.d()));
    }

    public g d(d0 d0Var, h[] hVarArr) throws IOException {
        i iVar = new i();
        for (int i10 = 0; i10 != hVarArr.length; i10++) {
            iVar.a(hVarArr[i10].d());
        }
        return b(d0Var, new z2(iVar));
    }

    public f e(d dVar, char[] cArr) throws PKCSException {
        try {
            byte[] encoded = b.L(new z2(this.f101194a)).getEncoded();
            return new f(new t(new org.bouncycastle.asn1.pkcs.g(s.S5, new f2(encoded)), dVar != null ? new a(dVar).a(cArr, encoded) : null));
        } catch (IOException e10) {
            throw new PKCSException("unable to encode AuthenticatedSafe: " + e10.getMessage(), e10);
        }
    }
}
