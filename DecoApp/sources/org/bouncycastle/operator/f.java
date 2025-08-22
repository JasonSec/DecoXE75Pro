package org.bouncycastle.operator;

import java.io.OutputStream;
import org.bouncycastle.asn1.x509.b;

public interface f {
    b a();

    OutputStream getOutputStream();

    byte[] getSignature();
}
