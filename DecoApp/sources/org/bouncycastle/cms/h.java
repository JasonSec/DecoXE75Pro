package org.bouncycastle.cms;

import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.asn1.cms.f;
import org.bouncycastle.asn1.cms.j;
import org.bouncycastle.asn1.cms.n;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.z;
import org.bouncycastle.cms.b0;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.p;
import org.bouncycastle.util.g;

public class h implements g {

    /* renamed from: a  reason: collision with root package name */
    y1 f21893a;

    /* renamed from: b  reason: collision with root package name */
    n f21894b;

    /* renamed from: c  reason: collision with root package name */
    private b f21895c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public h0 f21896d;

    /* renamed from: e  reason: collision with root package name */
    private h0 f21897e;

    /* renamed from: f  reason: collision with root package name */
    private byte[] f21898f;

    /* renamed from: g  reason: collision with root package name */
    private n1 f21899g;

    class a implements a {
        a() {
        }

        public h0 a() {
            return h.this.f21896d;
        }

        public boolean b() {
            return false;
        }
    }

    public h(InputStream inputStream) throws CMSException {
        this(t0.t(inputStream));
    }

    public h(InputStream inputStream, p pVar) throws CMSException {
        this(t0.t(inputStream), pVar);
    }

    public h(n nVar) throws CMSException {
        this(nVar, (p) null);
    }

    public h(n nVar, p pVar) throws CMSException {
        this.f21894b = nVar;
        f S = f.S(nVar.J());
        if (S.X() != null) {
            this.f21899g = new n1(S.X());
        }
        h0 Y = S.Y();
        this.f21895c = S.W();
        this.f21896d = S.K();
        this.f21898f = S.V().b0();
        this.f21897e = S.Z();
        n Q = S.Q();
        e0 e0Var = new e0(Q.K(), z.Z(Q.J()).b0());
        h0 h0Var = this.f21896d;
        if (h0Var == null) {
            this.f21893a = b0.a(Y, this.f21895c, new b0.a(this.f21895c, Q.K(), e0Var));
        } else if (pVar != null) {
            i e10 = new org.bouncycastle.asn1.cms.b(h0Var).e(j.f95918g);
            if (e10.i() <= 1) {
                if (e10.i() > 0) {
                    org.bouncycastle.asn1.cms.a Q2 = org.bouncycastle.asn1.cms.a.Q(e10.g(0));
                    if (Q2.K().size() == 1) {
                        org.bouncycastle.asn1.cms.i K = org.bouncycastle.asn1.cms.i.K(Q2.L()[0]);
                        if (!t0.p(K.J(), S.L())) {
                            throw new CMSException("CMS Algorithm Identifier Protection check failed for digestAlgorithm");
                        } else if (!t0.p(K.L(), this.f21895c)) {
                            throw new CMSException("CMS Algorithm Identifier Protection check failed for macAlgorithm");
                        }
                    } else {
                        throw new CMSException("A cmsAlgorithmProtect attribute MUST contain exactly one value");
                    }
                }
                try {
                    this.f21893a = b0.b(Y, this.f21895c, new b0.b(pVar.a(S.L()), Q.K(), e0Var), new a());
                } catch (OperatorCreationException e11) {
                    throw new CMSException("unable to create digest calculator: " + e11.getMessage(), e11);
                }
            } else {
                throw new CMSException("Only one instance of a cmsAlgorithmProtect attribute can be present");
            }
        } else {
            throw new CMSException("a digest calculator provider is required if authenticated attributes are present");
        }
    }

    public h(byte[] bArr) throws CMSException {
        this(t0.v(bArr));
    }

    public h(byte[] bArr, p pVar) throws CMSException {
        this(t0.v(bArr), pVar);
    }

    private byte[] b(org.bouncycastle.asn1.h hVar) throws IOException {
        if (hVar != null) {
            return hVar.o().getEncoded();
        }
        return null;
    }

    public org.bouncycastle.asn1.cms.b c() {
        h0 h0Var = this.f21896d;
        if (h0Var == null) {
            return null;
        }
        return new org.bouncycastle.asn1.cms.b(h0Var);
    }

    public byte[] d() {
        if (this.f21896d != null) {
            return z.Z(c().d(j.f95913b).K().b0(0)).b0();
        }
        return null;
    }

    public n e() {
        return this.f21894b;
    }

    public byte[] f() {
        return org.bouncycastle.util.a.p(this.f21898f);
    }

    public String g() {
        return this.f21895c.J().d0();
    }

    public byte[] getEncoded() throws IOException {
        return this.f21894b.getEncoded();
    }

    public byte[] h() {
        try {
            return b(this.f21895c.Q());
        } catch (Exception e10) {
            throw new RuntimeException("exception getting encryption parameters " + e10);
        }
    }

    public b i() {
        return this.f21895c;
    }

    public n1 j() {
        return this.f21899g;
    }

    public y1 k() {
        return this.f21893a;
    }

    public org.bouncycastle.asn1.cms.b l() {
        h0 h0Var = this.f21897e;
        if (h0Var == null) {
            return null;
        }
        return new org.bouncycastle.asn1.cms.b(h0Var);
    }

    public n m() {
        return this.f21894b;
    }
}
