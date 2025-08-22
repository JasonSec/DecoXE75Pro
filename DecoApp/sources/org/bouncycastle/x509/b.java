package org.bouncycastle.x509;

import java.io.IOException;
import java.security.Principal;
import java.security.cert.CertSelector;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.asn1.x509.c;
import org.bouncycastle.asn1.x509.c0;
import org.bouncycastle.asn1.x509.n1;
import org.bouncycastle.asn1.x509.w1;
import org.bouncycastle.jce.j;
import org.bouncycastle.util.q;

public class b implements CertSelector, q {

    /* renamed from: a  reason: collision with root package name */
    final h f102469a;

    public b(X500Principal x500Principal) throws IOException {
        this(new j(x500Principal.getEncoded()));
    }

    public b(c cVar) {
        this.f102469a = cVar.L();
    }

    public b(j jVar) {
        this.f102469a = new n1(c0.L(new j2((h) new b0((w1) jVar))));
    }

    private Object[] a() {
        h hVar = this.f102469a;
        b0[] S = (hVar instanceof n1 ? ((n1) hVar).Q() : (c0) hVar).S();
        ArrayList arrayList = new ArrayList(S.length);
        for (int i10 = 0; i10 != S.length; i10++) {
            if (S[i10].n() == 4) {
                try {
                    arrayList.add(new X500Principal(S[i10].Q().o().getEncoded()));
                } catch (IOException unused) {
                    throw new RuntimeException("badly formed Name object");
                }
            }
        }
        return arrayList.toArray(new Object[arrayList.size()]);
    }

    private boolean d(X500Principal x500Principal, c0 c0Var) {
        b0[] S = c0Var.S();
        for (int i10 = 0; i10 != S.length; i10++) {
            b0 b0Var = S[i10];
            if (b0Var.n() == 4) {
                try {
                    if (new X500Principal(b0Var.Q().o().getEncoded()).equals(x500Principal)) {
                        return true;
                    }
                } catch (IOException unused) {
                    continue;
                }
            }
        }
        return false;
    }

    public Principal[] b() {
        Object[] a10 = a();
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 != a10.length; i10++) {
            Object obj = a10[i10];
            if (obj instanceof Principal) {
                arrayList.add(obj);
            }
        }
        return (Principal[]) arrayList.toArray(new Principal[arrayList.size()]);
    }

    public Object clone() {
        return new b(c.J(this.f102469a));
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        return this.f102469a.equals(((b) obj).f102469a);
    }

    public boolean h8(Object obj) {
        if (!(obj instanceof X509Certificate)) {
            return false;
        }
        return match((Certificate) obj);
    }

    public int hashCode() {
        return this.f102469a.hashCode();
    }

    public boolean match(Certificate certificate) {
        if (!(certificate instanceof X509Certificate)) {
            return false;
        }
        X509Certificate x509Certificate = (X509Certificate) certificate;
        h hVar = this.f102469a;
        if (hVar instanceof n1) {
            n1 n1Var = (n1) hVar;
            if (n1Var.J() != null) {
                return n1Var.J().S().f0(x509Certificate.getSerialNumber()) && d(x509Certificate.getIssuerX500Principal(), n1Var.J().L());
            }
            if (d(x509Certificate.getSubjectX500Principal(), n1Var.Q())) {
                return true;
            }
        } else {
            if (d(x509Certificate.getSubjectX500Principal(), (c0) hVar)) {
                return true;
            }
        }
        return false;
    }
}
