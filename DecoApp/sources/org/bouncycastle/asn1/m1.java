package org.bouncycastle.asn1;

import java.io.IOException;

public class m1 implements i0 {

    /* renamed from: a  reason: collision with root package name */
    private j0 f96516a;

    m1(j0 j0Var) {
        this.f96516a = j0Var;
    }

    static l1 a(j0 j0Var) throws IOException {
        return new l1(j0Var.k());
    }

    public c0 k() throws IOException {
        return a(this.f96516a);
    }

    public c0 o() {
        try {
            return k();
        } catch (IOException e10) {
            throw new ASN1ParsingException(e10.getMessage(), e10);
        }
    }

    public h readObject() throws IOException {
        return this.f96516a.j();
    }
}
