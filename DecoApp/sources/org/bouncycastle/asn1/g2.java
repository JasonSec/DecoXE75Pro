package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.InputStream;

public class g2 implements a0 {

    /* renamed from: a  reason: collision with root package name */
    private g3 f96365a;

    g2(g3 g3Var) {
        this.f96365a = g3Var;
    }

    public InputStream b() {
        return this.f96365a;
    }

    public c0 k() throws IOException {
        return new f2(this.f96365a.h());
    }

    public c0 o() {
        try {
            return k();
        } catch (IOException e10) {
            throw new ASN1ParsingException("IOException converting stream to byte array: " + e10.getMessage(), e10);
        }
    }
}
