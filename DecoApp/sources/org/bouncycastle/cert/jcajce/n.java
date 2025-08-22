package org.bouncycastle.cert.jcajce;

import java.security.Provider;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;

class n extends a {

    /* renamed from: a  reason: collision with root package name */
    private final Provider f97965a;

    n(Provider provider) {
        this.f97965a = provider;
    }

    /* access modifiers changed from: protected */
    public CertificateFactory a(String str) throws CertificateException {
        return CertificateFactory.getInstance(str, this.f97965a);
    }
}
