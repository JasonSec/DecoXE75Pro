package org.bouncycastle.cert.jcajce;

import java.security.NoSuchProviderException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;

class m extends a {

    /* renamed from: a  reason: collision with root package name */
    private final String f97964a;

    m(String str) {
        this.f97964a = str;
    }

    /* access modifiers changed from: protected */
    public CertificateFactory a(String str) throws CertificateException, NoSuchProviderException {
        return CertificateFactory.getInstance(str, this.f97964a);
    }
}
