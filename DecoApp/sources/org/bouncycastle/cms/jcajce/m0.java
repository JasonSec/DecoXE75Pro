package org.bouncycastle.cms.jcajce;

import java.security.PrivateKey;
import javax.crypto.SecretKey;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.jcajce.util.g;
import org.bouncycastle.operator.h0;
import org.bouncycastle.operator.jcajce.e;
import org.bouncycastle.operator.jcajce.i;
import org.bouncycastle.operator.jcajce.k;

class m0 extends g implements d {
    public m0(String str) {
        super(str);
    }

    public i d(b bVar, PrivateKey privateKey, byte[] bArr, byte[] bArr2) {
        return new i(bVar, a.a(privateKey), bArr, bArr2).c(this.f99523a);
    }

    public e h(b bVar, PrivateKey privateKey) {
        return new e(bVar, a.a(privateKey)).e(this.f99523a);
    }

    public h0 p(b bVar, SecretKey secretKey) {
        return new k(bVar, secretKey).c(this.f99523a);
    }
}
