package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.InputStream;

public class v2 implements e {

    /* renamed from: a  reason: collision with root package name */
    private final g3 f97127a;

    /* renamed from: b  reason: collision with root package name */
    private int f97128b = 0;

    v2(g3 g3Var) {
        this.f97127a = g3Var;
    }

    private InputStream a(boolean z10) throws IOException {
        int e10 = this.f97127a.e();
        if (e10 >= 1) {
            int read = this.f97127a.read();
            this.f97128b = read;
            if (read > 0) {
                if (e10 < 2) {
                    throw new IllegalStateException("zero length data with non-zero pad bits");
                } else if (read > 7) {
                    throw new IllegalStateException("pad bits cannot be greater than 7 or less than 0");
                } else if (z10) {
                    throw new IOException("expected octet-aligned bitstring, but found padBits: " + this.f97128b);
                }
            }
            return this.f97127a;
        }
        throw new IllegalStateException("content octets cannot be empty");
    }

    public InputStream b() throws IOException {
        return a(true);
    }

    public int i() {
        return this.f97128b;
    }

    public c0 k() throws IOException {
        return d.Y(this.f97127a.h());
    }

    public c0 o() {
        try {
            return k();
        } catch (IOException e10) {
            throw new ASN1ParsingException("IOException converting stream to byte array: " + e10.getMessage(), e10);
        }
    }

    public InputStream s() throws IOException {
        return a(false);
    }
}
