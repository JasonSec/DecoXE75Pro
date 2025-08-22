package org.bouncycastle.crypto.util;

import java.io.IOException;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.z;
import org.bouncycastle.util.a;

class DerUtil {
    DerUtil() {
    }

    static z a(byte[] bArr) {
        return bArr == null ? new f2(new byte[0]) : new f2(a.p(bArr));
    }

    static byte[] b(c0 c0Var) {
        try {
            return c0Var.getEncoded();
        } catch (IOException e10) {
            throw new IllegalStateException("Cannot get encoding: " + e10.getMessage()) {
                public Throwable getCause() {
                    return e10;
                }
            };
        }
    }
}
