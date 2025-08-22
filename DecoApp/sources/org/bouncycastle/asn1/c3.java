package org.bouncycastle.asn1;

import java.io.IOException;

public class c3 implements i0 {

    /* renamed from: a  reason: collision with root package name */
    private j0 f95495a;

    c3(j0 j0Var) {
        this.f95495a = j0Var;
    }

    public c0 k() throws IOException {
        return x2.b(this.f95495a.k());
    }

    public c0 o() {
        try {
            return k();
        } catch (IOException e10) {
            throw new ASN1ParsingException(e10.getMessage(), e10);
        }
    }

    public h readObject() throws IOException {
        return this.f95495a.j();
    }
}
