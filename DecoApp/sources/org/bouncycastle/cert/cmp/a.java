package org.bouncycastle.cert.cmp;

import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.w;

class a {
    a() {
    }

    static void a(w wVar, OutputStream outputStream) {
        try {
            wVar.E(outputStream, j.f96487a);
            outputStream.close();
        } catch (IOException e10) {
            throw new CMPRuntimeException("unable to DER encode object: " + e10.getMessage(), e10);
        }
    }
}
