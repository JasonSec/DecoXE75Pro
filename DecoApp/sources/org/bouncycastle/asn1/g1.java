package org.bouncycastle.asn1;

import dp.c;
import java.io.IOException;
import java.io.InputStream;

public class g1 implements a0 {

    /* renamed from: a  reason: collision with root package name */
    private j0 f96364a;

    g1(j0 j0Var) {
        this.f96364a = j0Var;
    }

    static e1 a(j0 j0Var) throws IOException {
        return new e1(c.e(new r1(j0Var)));
    }

    public InputStream b() {
        return new r1(this.f96364a);
    }

    public c0 k() throws IOException {
        return a(this.f96364a);
    }

    public c0 o() {
        try {
            return k();
        } catch (IOException e10) {
            throw new ASN1ParsingException("IOException converting stream to byte array: " + e10.getMessage(), e10);
        }
    }
}
