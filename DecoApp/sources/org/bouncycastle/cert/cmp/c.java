package org.bouncycastle.cert.cmp;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.asn1.cmp.e;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.j;
import org.bouncycastle.operator.n;
import org.bouncycastle.operator.o;
import org.bouncycastle.operator.p;

public class c {

    /* renamed from: a  reason: collision with root package name */
    private n f97813a;

    /* renamed from: b  reason: collision with root package name */
    private List f97814b;

    /* renamed from: c  reason: collision with root package name */
    private List f97815c;

    public c() {
        this(new j());
    }

    public c(n nVar) {
        this.f97814b = new ArrayList();
        this.f97815c = new ArrayList();
        this.f97813a = nVar;
    }

    public c a(X509CertificateHolder x509CertificateHolder, BigInteger bigInteger) {
        this.f97814b.add(x509CertificateHolder);
        this.f97815c.add(bigInteger);
        return this;
    }

    public b b(p pVar) throws CMPException {
        i iVar = new i();
        int i10 = 0;
        while (i10 != this.f97814b.size()) {
            X509CertificateHolder x509CertificateHolder = (X509CertificateHolder) this.f97814b.get(i10);
            BigInteger bigInteger = (BigInteger) this.f97815c.get(i10);
            b c10 = this.f97813a.c(x509CertificateHolder.toASN1Structure().V());
            if (c10 != null) {
                try {
                    o a10 = pVar.a(c10);
                    a.a(x509CertificateHolder.toASN1Structure(), a10.getOutputStream());
                    iVar.a(new org.bouncycastle.asn1.cmp.i(a10.c(), bigInteger));
                    i10++;
                } catch (OperatorCreationException e10) {
                    throw new CMPException("unable to create digest: " + e10.getMessage(), e10);
                }
            } else {
                throw new CMPException("cannot find algorithm for digest from signature");
            }
        }
        return new b(e.J(new j2(iVar)), this.f97813a);
    }
}
