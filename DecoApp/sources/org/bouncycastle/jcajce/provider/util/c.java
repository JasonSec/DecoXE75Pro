package org.bouncycastle.jcajce.provider.util;

import java.io.IOException;
import java.security.PrivateKey;
import java.security.PublicKey;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.asn1.x509.c1;

public interface c {
    PrivateKey a(u uVar) throws IOException;

    PublicKey b(c1 c1Var) throws IOException;
}
