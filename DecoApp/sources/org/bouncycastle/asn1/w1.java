package org.bouncycastle.asn1;

import java.io.IOException;

public class w1 implements m {

    /* renamed from: a  reason: collision with root package name */
    private j0 f97131a;

    public w1(j0 j0Var) {
        this.f97131a = j0Var;
    }

    static w2 a(j0 j0Var) throws IOException {
        try {
            return new w2(j0Var.k());
        } catch (IllegalArgumentException e10) {
            throw new ASN1Exception(e10.getMessage(), e10);
        }
    }

    public c0 k() throws IOException {
        return a(this.f97131a);
    }

    public c0 o() {
        try {
            return k();
        } catch (IOException e10) {
            throw new ASN1ParsingException("unable to get DER object", e10);
        } catch (IllegalArgumentException e11) {
            throw new ASN1ParsingException("unable to get DER object", e11);
        }
    }

    public h readObject() throws IOException {
        return this.f97131a.j();
    }
}
