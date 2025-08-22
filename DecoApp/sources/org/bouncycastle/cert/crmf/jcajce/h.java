package org.bouncycastle.cert.crmf.jcajce;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.Provider;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.cert.crmf.CRMFException;
import org.bouncycastle.cert.crmf.n;
import org.bouncycastle.jcajce.util.c;
import org.bouncycastle.jcajce.util.g;
import org.bouncycastle.jcajce.util.i;

public class h implements n {

    /* renamed from: a  reason: collision with root package name */
    private MessageDigest f97895a;

    /* renamed from: b  reason: collision with root package name */
    private Mac f97896b;

    /* renamed from: c  reason: collision with root package name */
    private a f97897c = new a(new c());

    public byte[] a(byte[] bArr) {
        return this.f97895a.digest(bArr);
    }

    public byte[] b(byte[] bArr, byte[] bArr2) throws CRMFException {
        try {
            this.f97896b.init(new SecretKeySpec(bArr, this.f97896b.getAlgorithm()));
            return this.f97896b.doFinal(bArr2);
        } catch (GeneralSecurityException e10) {
            throw new CRMFException("failure in setup: " + e10.getMessage(), e10);
        }
    }

    public void c(b bVar, b bVar2) throws CRMFException {
        this.f97895a = this.f97897c.e(bVar.J());
        this.f97896b = this.f97897c.h(bVar2.J());
    }

    public h d(String str) {
        this.f97897c = new a(new g(str));
        return this;
    }

    public h e(Provider provider) {
        this.f97897c = new a(new i(provider));
        return this;
    }
}
