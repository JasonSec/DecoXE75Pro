package org.bouncycastle.cms;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import org.bouncycastle.asn1.cms.n;
import org.bouncycastle.asn1.cms.q;
import org.bouncycastle.asn1.cms.s;

public class t {

    /* renamed from: a  reason: collision with root package name */
    private n f22189a;

    /* renamed from: b  reason: collision with root package name */
    private s f22190b;

    public t(n nVar) {
        this.f22189a = nVar;
        this.f22190b = s.K(nVar.J());
    }

    public byte[] a(org.bouncycastle.operator.t tVar) throws CMSException {
        try {
            return t0.w(b(tVar).b());
        } catch (IOException e10) {
            throw new CMSException("unable to parse internal stream: " + e10.getMessage(), e10);
        }
    }

    public s0 b(org.bouncycastle.operator.t tVar) throws CMSException {
        try {
            q J = this.f22190b.J();
            return new s0(J.K(), tVar.a(J.J()).b(new ByteArrayInputStream(J.L().b0())));
        } catch (Exception e10) {
            throw new CMSException("unable to create stream: " + e10.getMessage(), e10);
        }
    }

    public n c() {
        return this.f22189a;
    }
}
