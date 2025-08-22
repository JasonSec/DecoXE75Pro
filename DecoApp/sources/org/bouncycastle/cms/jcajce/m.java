package org.bouncycastle.cms.jcajce;

import java.security.AlgorithmParameters;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.SecureRandom;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.cms.CMSException;

public class m {

    /* renamed from: a  reason: collision with root package name */
    private c f22006a = new c(new b());

    /* renamed from: b  reason: collision with root package name */
    private SecureRandom f22007b;

    public AlgorithmParameters a(b bVar) throws CMSException {
        if (bVar.Q() == null) {
            return null;
        }
        try {
            AlgorithmParameters c10 = this.f22006a.c(bVar.J());
            a.k(c10, bVar.Q());
            return c10;
        } catch (NoSuchAlgorithmException e10) {
            throw new CMSException("can't find parameters for algorithm", e10);
        } catch (NoSuchProviderException e11) {
            throw new CMSException("can't find provider for algorithm", e11);
        }
    }

    public m b(String str) {
        this.f22006a = new c(new m0(str));
        return this;
    }

    public m c(Provider provider) {
        this.f22006a = new c(new n0(provider));
        return this;
    }
}
