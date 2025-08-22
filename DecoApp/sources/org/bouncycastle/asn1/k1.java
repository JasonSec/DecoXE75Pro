package org.bouncycastle.asn1;

import java.io.IOException;

public class k1 implements g0 {

    /* renamed from: a  reason: collision with root package name */
    private j0 f96500a;

    k1(j0 j0Var) {
        this.f96500a = j0Var;
    }

    static i1 a(j0 j0Var) throws IOException {
        return new i1(j0Var.k());
    }

    public c0 k() throws IOException {
        return a(this.f96500a);
    }

    public c0 o() {
        try {
            return k();
        } catch (IOException e10) {
            throw new IllegalStateException(e10.getMessage());
        }
    }

    public h readObject() throws IOException {
        return this.f96500a.j();
    }
}
