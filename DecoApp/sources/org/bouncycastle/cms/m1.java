package org.bouncycastle.cms;

import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.asn1.cms.g0;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.util.s;

public class m1 {

    /* renamed from: a  reason: collision with root package name */
    private final List f22104a;

    /* renamed from: b  reason: collision with root package name */
    private final List f22105b;

    public m1(X509CertificateHolder x509CertificateHolder) {
        ArrayList arrayList = new ArrayList(1);
        this.f22104a = arrayList;
        this.f22105b = null;
        arrayList.add(x509CertificateHolder.toASN1Structure());
    }

    public m1(s sVar) throws CMSException {
        this(sVar, (s) null);
    }

    public m1(s sVar, s sVar2) throws CMSException {
        this.f22104a = t0.j(sVar);
        this.f22105b = sVar2 != null ? t0.i(sVar2) : null;
    }

    public n1 a() {
        return this.f22105b != null ? new n1(new g0(t0.g(this.f22104a), t0.g(this.f22105b))) : new n1(new g0(t0.g(this.f22104a), (h0) null));
    }
}
