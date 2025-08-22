package org.bouncycastle.cert.cmp;

import java.math.BigInteger;
import org.bouncycastle.asn1.cmp.b0;
import org.bouncycastle.asn1.cmp.i;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.n;
import org.bouncycastle.operator.o;
import org.bouncycastle.operator.p;
import org.bouncycastle.util.a;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private n f97816a;

    /* renamed from: b  reason: collision with root package name */
    private i f97817b;

    d(n nVar, i iVar) {
        this.f97816a = nVar;
        this.f97817b = iVar;
    }

    public BigInteger a() {
        return this.f97817b.K().c0();
    }

    public b0 b() {
        return this.f97817b.Q();
    }

    public boolean c(X509CertificateHolder x509CertificateHolder, p pVar) throws CMPException {
        b c10 = this.f97816a.c(x509CertificateHolder.toASN1Structure().V());
        if (c10 != null) {
            try {
                o a10 = pVar.a(c10);
                a.a(x509CertificateHolder.toASN1Structure(), a10.getOutputStream());
                return a.g(this.f97817b.J().b0(), a10.c());
            } catch (OperatorCreationException e10) {
                throw new CMPException("unable to create digester: " + e10.getMessage(), e10);
            }
        } else {
            throw new CMPException("cannot find algorithm for digest from signature");
        }
    }
}
