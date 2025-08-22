package org.bouncycastle.cms;

import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.asn1.cms.l;
import org.bouncycastle.asn1.cms.n;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.operator.v;
import org.bouncycastle.util.g;

public class m implements g {

    /* renamed from: a  reason: collision with root package name */
    n f22102a;

    /* renamed from: b  reason: collision with root package name */
    l f22103b;

    public m(InputStream inputStream) throws CMSException {
        this(t0.t(inputStream));
    }

    public m(n nVar) throws CMSException {
        this.f22102a = nVar;
        try {
            this.f22103b = l.L(nVar.J());
        } catch (ClassCastException e10) {
            throw new CMSException("Malformed content.", e10);
        } catch (IllegalArgumentException e11) {
            throw new CMSException("Malformed content.", e11);
        }
    }

    public m(byte[] bArr) throws CMSException {
        this(t0.v(bArr));
    }

    public y a() {
        return this.f22103b.K().K();
    }

    public byte[] b(v vVar) throws CMSException {
        try {
            return t0.w(vVar.a(this.f22103b.J()).b(((z) this.f22103b.K().J()).b()));
        } catch (IOException e10) {
            throw new CMSException("exception reading compressed stream.", e10);
        }
    }

    public s0 c(v vVar) {
        n K = this.f22103b.K();
        return new s0(K.K(), vVar.a(this.f22103b.J()).b(((z) K.J()).b()));
    }

    public y d() {
        return this.f22102a.K();
    }

    public n e() {
        return this.f22102a;
    }

    public byte[] getEncoded() throws IOException {
        return this.f22102a.getEncoded();
    }
}
