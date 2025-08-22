package org.bouncycastle.cert.cmp;

import java.io.IOException;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.cmp.s;
import org.bouncycastle.asn1.cmp.w;
import org.bouncycastle.asn1.cmp.y;
import org.bouncycastle.cert.CertIOException;

public class e {

    /* renamed from: a  reason: collision with root package name */
    private final y f97818a;

    public e(y yVar) {
        this.f97818a = yVar;
    }

    public e(byte[] bArr) throws IOException {
        this(d(bArr));
    }

    private static y d(byte[] bArr) throws IOException {
        try {
            return y.S(c0.V(bArr));
        } catch (ClassCastException e10) {
            throw new CertIOException("malformed data: " + e10.getMessage(), e10);
        } catch (IllegalArgumentException e11) {
            throw new CertIOException("malformed data: " + e11.getMessage(), e11);
        }
    }

    public s a() {
        return this.f97818a.K();
    }

    public w b() {
        return this.f97818a.Q();
    }

    public boolean c() {
        return this.f97818a.Q().T() != null;
    }

    public y e() {
        return this.f97818a;
    }
}
