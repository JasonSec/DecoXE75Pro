package org.bouncycastle.cert.crmf;

import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.a0;
import org.bouncycastle.asn1.y;
import org.bouncycastle.cert.CertIOException;

class b {
    b() {
    }

    static void a(a0 a0Var, y yVar, boolean z10, h hVar) throws CertIOException {
        try {
            a0Var.a(yVar, z10, hVar);
        } catch (IOException e10) {
            throw new CertIOException("cannot encode extension: " + e10.getMessage(), e10);
        }
    }

    static void b(w wVar, OutputStream outputStream) {
        try {
            wVar.E(outputStream, j.f96487a);
            outputStream.close();
        } catch (IOException e10) {
            throw new CRMFRuntimeException("unable to DER encode object: " + e10.getMessage(), e10);
        }
    }
}
