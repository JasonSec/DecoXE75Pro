package org.bouncycastle.asn1;

import java.io.IOException;

public class a3 implements g0 {

    /* renamed from: a  reason: collision with root package name */
    private j0 f95481a;

    a3(j0 j0Var) {
        this.f95481a = j0Var;
    }

    public c0 k() throws IOException {
        return x2.a(this.f95481a.k());
    }

    public c0 o() {
        try {
            return k();
        } catch (IOException e10) {
            throw new IllegalStateException(e10.getMessage());
        }
    }

    public h readObject() throws IOException {
        return this.f95481a.j();
    }
}
