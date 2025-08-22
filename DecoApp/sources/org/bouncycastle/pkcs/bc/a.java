package org.bouncycastle.pkcs.bc;

import java.io.IOException;
import org.bouncycastle.asn1.pkcs.e;
import org.bouncycastle.crypto.params.c;
import org.bouncycastle.crypto.util.n;
import org.bouncycastle.pkcs.PKCSException;
import org.bouncycastle.pkcs.b;

public class a extends b {
    public a(e eVar) {
        super(eVar);
    }

    public a(b bVar) {
        super(bVar.k());
    }

    public a(byte[] bArr) throws IOException {
        super(bArr);
    }

    public c l() throws PKCSException {
        try {
            return n.c(h());
        } catch (IOException e10) {
            throw new PKCSException("error extracting key encoding: " + e10.getMessage(), e10);
        }
    }
}
