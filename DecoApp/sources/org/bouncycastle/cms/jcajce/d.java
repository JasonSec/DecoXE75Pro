package org.bouncycastle.cms.jcajce;

import java.security.PrivateKey;
import javax.crypto.SecretKey;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.operator.h0;
import org.bouncycastle.operator.jcajce.e;
import org.bouncycastle.operator.jcajce.i;

interface d extends org.bouncycastle.jcajce.util.d {
    i d(b bVar, PrivateKey privateKey, byte[] bArr, byte[] bArr2);

    e h(b bVar, PrivateKey privateKey);

    h0 p(b bVar, SecretKey secretKey);
}
