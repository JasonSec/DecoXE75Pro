package org.bouncycastle.jcajce.spec;

import java.security.spec.EncodedKeySpec;

public class r extends EncodedKeySpec {
    public r(byte[] bArr) {
        super(bArr);
    }

    public String getFormat() {
        return "RAW";
    }
}
