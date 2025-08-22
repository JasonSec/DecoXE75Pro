package org.bouncycastle.cms;

import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.asn1.cms.n;
import org.bouncycastle.asn1.cms.p;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.o;
import org.bouncycastle.util.a;
import org.bouncycastle.util.g;

public class s implements g {

    /* renamed from: a  reason: collision with root package name */
    private n f22174a;

    /* renamed from: b  reason: collision with root package name */
    private p f22175b;

    public s(InputStream inputStream) throws CMSException {
        this(t0.t(inputStream));
    }

    public s(n nVar) throws CMSException {
        this.f22174a = nVar;
        try {
            this.f22175b = p.Q(nVar.J());
        } catch (ClassCastException e10) {
            throw new CMSException("Malformed content.", e10);
        } catch (IllegalArgumentException e11) {
            throw new CMSException("Malformed content.", e11);
        }
    }

    public s(byte[] bArr) throws CMSException {
        this(t0.v(bArr));
    }

    public y a() {
        return this.f22174a.K();
    }

    public b b() {
        return this.f22175b.K();
    }

    public d0 c() throws CMSException {
        n L = this.f22175b.L();
        try {
            return new e0(L.K(), ((z) L.J()).b0());
        } catch (Exception e10) {
            throw new CMSException("exception reading digested stream.", e10);
        }
    }

    public n d() {
        return this.f22174a;
    }

    public boolean e(org.bouncycastle.operator.p pVar) throws CMSException {
        try {
            n L = this.f22175b.L();
            o a10 = pVar.a(this.f22175b.K());
            a10.getOutputStream().write(((z) L.J()).b0());
            return a.g(this.f22175b.J(), a10.c());
        } catch (OperatorCreationException e10) {
            throw new CMSException("unable to create digest calculator: " + e10.getMessage(), e10);
        } catch (IOException e11) {
            throw new CMSException("unable process content: " + e11.getMessage(), e11);
        }
    }

    public byte[] getEncoded() throws IOException {
        return this.f22174a.getEncoded();
    }
}
