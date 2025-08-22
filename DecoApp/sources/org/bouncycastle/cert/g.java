package org.bouncycastle.cert;

import java.math.BigInteger;
import java.util.Date;
import java.util.Locale;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.x509.j1;
import org.bouncycastle.asn1.x509.l1;
import org.bouncycastle.operator.f;

public class g {

    /* renamed from: a  reason: collision with root package name */
    private l1 f97946a;

    public g(d dVar, BigInteger bigInteger, Date date, Date date2, Locale locale, d dVar2, c1 c1Var) {
        this(dVar, bigInteger, new j1(date, locale), new j1(date2, locale), dVar2, c1Var);
    }

    public g(d dVar, BigInteger bigInteger, Date date, Date date2, d dVar2, c1 c1Var) {
        this(dVar, bigInteger, new j1(date), new j1(date2), dVar2, c1Var);
    }

    public g(d dVar, BigInteger bigInteger, j1 j1Var, j1 j1Var2, d dVar2, c1 c1Var) {
        if (dVar == null) {
            throw new IllegalArgumentException("issuer must not be null");
        } else if (c1Var != null) {
            l1 l1Var = new l1();
            this.f97946a = l1Var;
            l1Var.f(new t(bigInteger));
            this.f97946a.d(dVar);
            this.f97946a.i(j1Var);
            this.f97946a.c(j1Var2);
            this.f97946a.j(dVar2);
            this.f97946a.l(c1Var);
        } else {
            throw new IllegalArgumentException("publicKeyInfo must not be null");
        }
    }

    public X509CertificateHolder a(f fVar) {
        this.f97946a.g(fVar.a());
        return c.j(fVar, this.f97946a.a());
    }
}
