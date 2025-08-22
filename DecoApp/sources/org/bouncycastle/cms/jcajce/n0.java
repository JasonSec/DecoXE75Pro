package org.bouncycastle.cms.jcajce;

import java.security.PrivateKey;
import java.security.Provider;
import javax.crypto.SecretKey;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.jcajce.util.i;
import org.bouncycastle.operator.h0;
import org.bouncycastle.operator.jcajce.e;
import org.bouncycastle.operator.jcajce.k;

class n0 extends i implements d {
    public n0(Provider provider) {
        super(provider);
    }

    public org.bouncycastle.operator.jcajce.i d(b bVar, PrivateKey privateKey, byte[] bArr, byte[] bArr2) {
        return new org.bouncycastle.operator.jcajce.i(bVar, a.a(privateKey), bArr, bArr2).d(this.f99524a);
    }

    public e h(b bVar, PrivateKey privateKey) {
        return new e(bVar, a.a(privateKey)).f(this.f99524a);
    }

    public h0 p(b bVar, SecretKey secretKey) {
        return new k(bVar, secretKey).d(this.f99524a);
    }
}
