package org.bouncycastle.pkcs;

import dp.c;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.pkcs.j;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.operator.t;

public class k {

    /* renamed from: a  reason: collision with root package name */
    private j f101243a;

    public k(j jVar) {
        this.f101243a = jVar;
    }

    public k(byte[] bArr) throws IOException {
        this(e(bArr));
    }

    private static j e(byte[] bArr) throws IOException {
        try {
            return j.L(c0.V(bArr));
        } catch (ClassCastException e10) {
            throw new PKCSIOException("malformed data: " + e10.getMessage(), e10);
        } catch (IllegalArgumentException e11) {
            throw new PKCSIOException("malformed data: " + e11.getMessage(), e11);
        }
    }

    public u a(t tVar) throws PKCSException {
        try {
            return u.K(c.e(tVar.a(this.f101243a.K()).b(new ByteArrayInputStream(this.f101243a.J()))));
        } catch (Exception e10) {
            throw new PKCSException("unable to read encrypted data: " + e10.getMessage(), e10);
        }
    }

    public byte[] b() throws IOException {
        return this.f101243a.getEncoded();
    }

    public byte[] c() {
        return this.f101243a.J();
    }

    public b d() {
        return this.f101243a.K();
    }

    public j f() {
        return this.f101243a;
    }
}
