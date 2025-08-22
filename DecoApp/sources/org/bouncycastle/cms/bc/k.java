package org.bouncycastle.cms.bc;

import org.bouncycastle.asn1.pkcs.q;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.s1;
import org.bouncycastle.crypto.c0;
import org.bouncycastle.crypto.generators.j0;
import org.bouncycastle.crypto.l0;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.v1;

public class k extends s1 {
    public k(y yVar, char[] cArr) {
        super(yVar, cArr);
    }

    /* access modifiers changed from: protected */
    public byte[] b(int i10, b bVar, int i11) throws CMSException {
        q J = q.J(bVar.Q());
        byte[] b10 = i10 == 0 ? c0.b(this.f22179a) : c0.c(this.f22179a);
        try {
            j0 j0Var = new j0(p.f(J.Q()));
            j0Var.j(b10, J.S(), J.K().intValue());
            return ((n1) j0Var.e(i11)).a();
        } catch (Exception e10) {
            throw new CMSException("exception creating derived key: " + e10.getMessage(), e10);
        }
    }

    public byte[] c(b bVar, byte[] bArr, org.bouncycastle.operator.q qVar) throws CMSException {
        byte[] a10 = ((n1) o.a(qVar)).a();
        l0 c10 = p.c(bVar.J());
        c10.a(true, new v1(new n1(bArr), z.Z(bVar.Q()).b0()));
        return c10.c(a10, 0, a10.length);
    }
}
