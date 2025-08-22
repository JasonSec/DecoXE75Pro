package org.bouncycastle.cms.jcajce;

import java.security.GeneralSecurityException;
import java.security.Key;
import java.security.Provider;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.s1;
import org.bouncycastle.operator.q;

public class k0 extends s1 {

    /* renamed from: k  reason: collision with root package name */
    private c f22003k = new c(new b());

    public k0(y yVar, char[] cArr) {
        super(yVar, cArr);
    }

    /* access modifiers changed from: protected */
    public byte[] b(int i10, b bVar, int i11) throws CMSException {
        return this.f22003k.a(i10, this.f22179a, bVar, i11);
    }

    public byte[] c(b bVar, byte[] bArr, q qVar) throws CMSException {
        Key w10 = this.f22003k.w(qVar);
        Cipher n10 = this.f22003k.n(bVar.J());
        try {
            n10.init(3, new SecretKeySpec(bArr, n10.getAlgorithm()), new IvParameterSpec(z.Z(bVar.Q()).b0()));
            return n10.wrap(w10);
        } catch (GeneralSecurityException e10) {
            throw new CMSException("cannot process content encryption key: " + e10.getMessage(), e10);
        }
    }

    public k0 i(String str) {
        this.f22003k = new c(new m0(str));
        return this;
    }

    public k0 j(Provider provider) {
        this.f22003k = new c(new n0(provider));
        return this;
    }
}
