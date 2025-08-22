package org.bouncycastle.operator.jcajce;

import java.security.Key;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.operator.q;

public class g extends q {
    public g(b bVar, Key key) {
        super(bVar, c(key));
    }

    private static Object c(Key key) {
        byte[] encoded = key.getEncoded();
        return encoded != null ? encoded : key;
    }
}
