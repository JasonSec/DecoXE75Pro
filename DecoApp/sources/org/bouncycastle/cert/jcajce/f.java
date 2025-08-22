package org.bouncycastle.cert.jcajce;

import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.cert.CRLException;
import java.security.cert.CertStore;
import java.security.cert.CertificateException;
import java.security.cert.CollectionCertStoreParameters;
import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.cert.X509CRLHolder;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.util.q;
import org.bouncycastle.util.s;

public class f {

    /* renamed from: a  reason: collision with root package name */
    private List f97955a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private List f97956b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private Object f97957c;

    /* renamed from: d  reason: collision with root package name */
    private JcaX509CertificateConverter f97958d = new JcaX509CertificateConverter();

    /* renamed from: e  reason: collision with root package name */
    private JcaX509CRLConverter f97959e = new JcaX509CRLConverter();

    /* renamed from: f  reason: collision with root package name */
    private String f97960f = "Collection";

    private CollectionCertStoreParameters f(JcaX509CertificateConverter jcaX509CertificateConverter, JcaX509CRLConverter jcaX509CRLConverter) throws CertificateException, CRLException {
        ArrayList arrayList = new ArrayList(this.f97955a.size() + this.f97956b.size());
        for (X509CertificateHolder a10 : this.f97955a) {
            arrayList.add(jcaX509CertificateConverter.a(a10));
        }
        for (X509CRLHolder a11 : this.f97956b) {
            arrayList.add(jcaX509CRLConverter.a(a11));
        }
        return new CollectionCertStoreParameters(arrayList);
    }

    public f a(X509CRLHolder x509CRLHolder) {
        this.f97956b.add(x509CRLHolder);
        return this;
    }

    public f b(s sVar) {
        this.f97956b.addAll(sVar.b((q) null));
        return this;
    }

    public f c(X509CertificateHolder x509CertificateHolder) {
        this.f97955a.add(x509CertificateHolder);
        return this;
    }

    public f d(s sVar) {
        this.f97955a.addAll(sVar.b((q) null));
        return this;
    }

    public CertStore e() throws GeneralSecurityException {
        CollectionCertStoreParameters f10 = f(this.f97958d, this.f97959e);
        Object obj = this.f97957c;
        return obj instanceof String ? CertStore.getInstance(this.f97960f, f10, (String) obj) : obj instanceof Provider ? CertStore.getInstance(this.f97960f, f10, (Provider) obj) : CertStore.getInstance(this.f97960f, f10);
    }

    public f g(String str) {
        this.f97958d.b(str);
        this.f97959e.b(str);
        this.f97957c = str;
        return this;
    }

    public f h(Provider provider) {
        this.f97958d.c(provider);
        this.f97959e.c(provider);
        this.f97957c = provider;
        return this;
    }

    public f i(String str) {
        this.f97960f = str;
        return this;
    }
}
