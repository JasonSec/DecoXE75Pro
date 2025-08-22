package org.bouncycastle.pkcs;

import org.bouncycastle.asn1.cms.n;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.pkcs.b0;
import org.bouncycastle.asn1.pkcs.g;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.z;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.operator.t;

public class j {

    /* renamed from: a  reason: collision with root package name */
    private f0 f101201a;

    public j(g gVar) {
        if (!gVar.K().T(s.X5)) {
            this.f101201a = f0.a0(z.Z(gVar.J()).b0());
            return;
        }
        throw new IllegalArgumentException("encryptedData requires constructor with decryptor.");
    }

    public j(g gVar, t tVar) throws PKCSException {
        if (gVar.K().T(s.X5)) {
            try {
                this.f101201a = f0.a0(new org.bouncycastle.cms.t(n.L(gVar)).a(tVar));
            } catch (CMSException e10) {
                throw new PKCSException("unable to extract data: " + e10.getMessage(), e10);
            }
        } else {
            throw new IllegalArgumentException("encryptedData requires constructor with decryptor.");
        }
    }

    public h[] a() {
        h[] hVarArr = new h[this.f101201a.size()];
        for (int i10 = 0; i10 != this.f101201a.size(); i10++) {
            hVarArr[i10] = new h(b0.Q(this.f101201a.c0(i10)));
        }
        return hVarArr;
    }
}
