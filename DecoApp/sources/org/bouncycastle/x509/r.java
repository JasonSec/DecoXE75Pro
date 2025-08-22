package org.bouncycastle.x509;

import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.util.Collection;
import org.bouncycastle.util.q;
import org.bouncycastle.util.s;
import org.bouncycastle.x509.w;

public class r implements s {

    /* renamed from: a  reason: collision with root package name */
    private Provider f102535a;

    /* renamed from: b  reason: collision with root package name */
    private t f102536b;

    private r(Provider provider, t tVar) {
        this.f102535a = provider;
        this.f102536b = tVar;
    }

    private static r a(w.a aVar, s sVar) {
        t tVar = (t) aVar.a();
        tVar.b(sVar);
        return new r(aVar.b(), tVar);
    }

    public static r c(String str, s sVar) throws NoSuchStoreException {
        try {
            return a(w.g("X509Store", str), sVar);
        } catch (NoSuchAlgorithmException e10) {
            throw new NoSuchStoreException(e10.getMessage());
        }
    }

    public static r d(String str, s sVar, String str2) throws NoSuchStoreException, NoSuchProviderException {
        return e(str, sVar, w.i(str2));
    }

    public static r e(String str, s sVar, Provider provider) throws NoSuchStoreException {
        try {
            return a(w.h("X509Store", str, provider), sVar);
        } catch (NoSuchAlgorithmException e10) {
            throw new NoSuchStoreException(e10.getMessage());
        }
    }

    public Collection b(q qVar) {
        return this.f102536b.a(qVar);
    }

    public Provider f() {
        return this.f102535a;
    }
}
