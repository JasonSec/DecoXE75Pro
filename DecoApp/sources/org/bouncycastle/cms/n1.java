package org.bouncycastle.cms;

import java.util.ArrayList;
import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.cms.g0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.x509.o;
import org.bouncycastle.asn1.x509.p;
import org.bouncycastle.cert.X509CRLHolder;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.util.e;
import org.bouncycastle.util.s;

public class n1 {

    /* renamed from: a  reason: collision with root package name */
    private g0 f22118a;

    n1(g0 g0Var) {
        this.f22118a = g0Var;
    }

    public s a() {
        h0 J = this.f22118a.J();
        if (J == null) {
            return new e(new ArrayList());
        }
        ArrayList arrayList = new ArrayList(J.size());
        Enumeration c02 = J.c0();
        while (c02.hasMoreElements()) {
            c0 o10 = ((h) c02.nextElement()).o();
            if (o10 instanceof f0) {
                arrayList.add(new X509CRLHolder(p.J(o10)));
            }
        }
        return new e(arrayList);
    }

    public s b() {
        h0 K = this.f22118a.K();
        if (K == null) {
            return new e(new ArrayList());
        }
        ArrayList arrayList = new ArrayList(K.size());
        Enumeration c02 = K.c0();
        while (c02.hasMoreElements()) {
            c0 o10 = ((h) c02.nextElement()).o();
            if (o10 instanceof f0) {
                arrayList.add(new X509CertificateHolder(o.K(o10)));
            }
        }
        return new e(arrayList);
    }

    public g0 c() {
        return this.f22118a;
    }
}
