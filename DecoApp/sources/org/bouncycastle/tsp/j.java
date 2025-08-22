package org.bouncycastle.tsp;

import java.io.IOException;
import java.math.BigInteger;
import java.text.ParseException;
import java.util.Date;
import org.bouncycastle.asn1.tsp.a;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.asn1.x509.z;
import org.bouncycastle.asn1.y;

public class j {

    /* renamed from: a  reason: collision with root package name */
    org.bouncycastle.asn1.tsp.j f102373a;

    /* renamed from: b  reason: collision with root package name */
    Date f102374b;

    j(org.bouncycastle.asn1.tsp.j jVar) throws TSPException, IOException {
        this.f102373a = jVar;
        try {
            this.f102374b = jVar.L().c0();
        } catch (ParseException unused) {
            throw new TSPException("unable to parse genTime field");
        }
    }

    public a a() {
        return this.f102373a.J();
    }

    public byte[] b() throws IOException {
        return this.f102373a.getEncoded();
    }

    public z c() {
        return this.f102373a.K();
    }

    public Date d() {
        return this.f102374b;
    }

    public a e() {
        if (a() != null) {
            return new a(a());
        }
        return null;
    }

    public b f() {
        return this.f102373a.S().J();
    }

    public y g() {
        return this.f102373a.S().J().J();
    }

    public byte[] h() {
        return this.f102373a.S().K();
    }

    public BigInteger i() {
        if (this.f102373a.T() != null) {
            return this.f102373a.T().c0();
        }
        return null;
    }

    public y j() {
        return this.f102373a.W();
    }

    public BigInteger k() {
        return this.f102373a.X().c0();
    }

    public b0 l() {
        return this.f102373a.Y();
    }

    public boolean m() {
        return this.f102373a.V().d0();
    }

    public org.bouncycastle.asn1.tsp.j n() {
        return this.f102373a;
    }

    public org.bouncycastle.asn1.tsp.j o() {
        return this.f102373a;
    }
}
