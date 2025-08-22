package org.bouncycastle.cms.jcajce;

import java.security.PrivateKey;
import javax.crypto.SecretKey;
import org.bouncycastle.jcajce.util.c;
import org.bouncycastle.operator.h0;
import org.bouncycastle.operator.jcajce.e;
import org.bouncycastle.operator.jcajce.i;
import org.bouncycastle.operator.jcajce.k;

class b extends c implements d {
    b() {
    }

    public i d(org.bouncycastle.asn1.x509.b bVar, PrivateKey privateKey, byte[] bArr, byte[] bArr2) {
        return new i(bVar, a.a(privateKey), bArr, bArr2);
    }

    public e h(org.bouncycastle.asn1.x509.b bVar, PrivateKey privateKey) {
        return new e(bVar, a.a(privateKey));
    }

    public h0 p(org.bouncycastle.asn1.x509.b bVar, SecretKey secretKey) {
        return new k(bVar, secretKey);
    }
}
