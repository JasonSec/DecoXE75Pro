package org.bouncycastle.operator;

import java.io.OutputStream;
import org.bouncycastle.asn1.x509.b;

public interface g {
    b a();

    OutputStream getOutputStream();

    boolean verify(byte[] bArr);
}
