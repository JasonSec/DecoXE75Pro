package org.bouncycastle.openssl.jcajce;

import ep.f;
import java.io.IOException;
import java.io.Writer;
import org.bouncycastle.util.io.pem.PemGenerationException;

public class c extends f {
    public c(Writer writer) {
        super(writer);
    }

    public void e(ep.c cVar) throws IOException {
        super.e(cVar);
    }

    public void j(Object obj, org.bouncycastle.openssl.f fVar) throws IOException {
        try {
            super.e(new a(obj, fVar));
        } catch (PemGenerationException e10) {
            if (e10.getCause() instanceof IOException) {
                throw ((IOException) e10.getCause());
            }
            throw e10;
        }
    }

    public void writeObject(Object obj) throws IOException {
        j(obj, (org.bouncycastle.openssl.f) null);
    }
}
