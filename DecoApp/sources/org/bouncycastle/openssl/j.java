package org.bouncycastle.openssl;

import ep.c;
import ep.f;
import java.io.IOException;
import java.io.Writer;
import org.bouncycastle.openssl.jcajce.a;
import org.bouncycastle.util.io.pem.PemGenerationException;

public class j extends f {
    public j(Writer writer) {
        super(writer);
    }

    public void e(c cVar) throws IOException {
        super.e(cVar);
    }

    public void j(Object obj, f fVar) throws IOException {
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
        j(obj, (f) null);
    }
}
