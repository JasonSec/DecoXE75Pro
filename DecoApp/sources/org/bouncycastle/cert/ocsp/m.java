package org.bouncycastle.cert.ocsp;

import java.util.Date;
import org.bouncycastle.asn1.o;

public class m implements d {

    /* renamed from: b  reason: collision with root package name */
    org.bouncycastle.asn1.ocsp.m f98010b;

    public m(Date date, int i10) {
        this.f98010b = new org.bouncycastle.asn1.ocsp.m(new o(date), org.bouncycastle.asn1.x509.m.L(i10));
    }

    public m(org.bouncycastle.asn1.ocsp.m mVar) {
        this.f98010b = mVar;
    }

    public int a() {
        if (this.f98010b.L() != null) {
            return this.f98010b.L().K().intValue();
        }
        throw new IllegalStateException("attempt to get a reason where none is available");
    }

    public Date b() {
        return i.a(this.f98010b.Q());
    }

    public boolean c() {
        return this.f98010b.L() != null;
    }
}
