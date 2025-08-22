package org.bouncycastle.asn1;

import dp.c;
import java.io.IOException;
import java.io.InputStream;

public class b1 implements e {

    /* renamed from: a  reason: collision with root package name */
    private j0 f95488a;

    /* renamed from: b  reason: collision with root package name */
    private q1 f95489b;

    b1(j0 j0Var) {
        this.f95488a = j0Var;
    }

    static a1 a(j0 j0Var) throws IOException {
        q1 q1Var = new q1(j0Var, false);
        return new a1(c.e(q1Var), q1Var.c());
    }

    public InputStream b() throws IOException {
        q1 q1Var = new q1(this.f95488a, true);
        this.f95489b = q1Var;
        return q1Var;
    }

    public int i() {
        return this.f95489b.c();
    }

    public c0 k() throws IOException {
        return a(this.f95488a);
    }

    public c0 o() {
        try {
            return k();
        } catch (IOException e10) {
            throw new ASN1ParsingException("IOException converting stream to byte array: " + e10.getMessage(), e10);
        }
    }

    public InputStream s() throws IOException {
        q1 q1Var = new q1(this.f95488a, false);
        this.f95489b = q1Var;
        return q1Var;
    }
}
