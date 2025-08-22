package org.bouncycastle.tsp;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.asn1.cmp.u;
import org.bouncycastle.asn1.cmp.v;
import org.bouncycastle.asn1.cms.n;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.tsp.l;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z2;
import org.bouncycastle.util.a;

public class f {

    /* renamed from: a  reason: collision with root package name */
    l f102332a;

    /* renamed from: b  reason: collision with root package name */
    h f102333b;

    public f(InputStream inputStream) throws TSPException, IOException {
        this(g(inputStream));
    }

    public f(l lVar) throws TSPException, IOException {
        this.f102332a = lVar;
        if (lVar.L() != null) {
            this.f102333b = new h(lVar.L());
        }
    }

    f(z2 z2Var) throws TSPException, IOException {
        try {
            this.f102332a = l.J(z2Var);
            this.f102333b = new h(n.L(z2Var.c0(1)));
        } catch (IllegalArgumentException e10) {
            throw new TSPException("malformed timestamp response: " + e10, e10);
        } catch (ClassCastException e11) {
            throw new TSPException("malformed timestamp response: " + e11, e11);
        }
    }

    public f(byte[] bArr) throws TSPException, IOException {
        this((InputStream) new ByteArrayInputStream(bArr));
    }

    private static l g(InputStream inputStream) throws IOException, TSPException {
        try {
            return l.J(new s(inputStream).r());
        } catch (IllegalArgumentException e10) {
            throw new TSPException("malformed timestamp response: " + e10, e10);
        } catch (ClassCastException e11) {
            throw new TSPException("malformed timestamp response: " + e11, e11);
        }
    }

    public byte[] a() throws IOException {
        return this.f102332a.getEncoded();
    }

    public byte[] b(String str) throws IOException {
        w wVar;
        if (!j.f96488b.equals(str)) {
            wVar = this.f102332a;
        } else if (this.f102333b == null) {
            wVar = new z2((h) this.f102332a.K());
        } else {
            wVar = new z2(new h[]{this.f102332a.K(), this.f102333b.l().q()});
        }
        return wVar.G(str);
    }

    public u c() {
        if (this.f102332a.K().J() != null) {
            return new u(this.f102332a.K().J());
        }
        return null;
    }

    public int d() {
        return this.f102332a.K().Q().intValue();
    }

    public String e() {
        if (this.f102332a.K().S() == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        v S = this.f102332a.K().S();
        for (int i10 = 0; i10 != S.size(); i10++) {
            stringBuffer.append(S.Q(i10).getString());
        }
        return stringBuffer.toString();
    }

    public h f() {
        return this.f102333b;
    }

    public void h(d dVar) throws TSPException {
        h f10 = f();
        if (f10 != null) {
            j i10 = f10.i();
            if (dVar.l() != null && !dVar.l().equals(i10.i())) {
                throw new TSPValidationException("response contains wrong nonce value.");
            } else if (d() != 0 && d() != 1) {
                throw new TSPValidationException("time stamp token found in failed request.");
            } else if (!a.I(dVar.j(), i10.h())) {
                throw new TSPValidationException("response for different message imprint digest.");
            } else if (i10.g().T(dVar.i())) {
                org.bouncycastle.asn1.cms.a d10 = f10.g().d(org.bouncycastle.asn1.pkcs.s.f96797b7);
                org.bouncycastle.asn1.cms.a d11 = f10.g().d(org.bouncycastle.asn1.pkcs.s.f96800c7);
                if (d10 == null && d11 == null) {
                    throw new TSPValidationException("no signing certificate attribute present.");
                } else if (dVar.m() != null && !dVar.m().T(i10.j())) {
                    throw new TSPValidationException("TSA policy wrong for request.");
                }
            } else {
                throw new TSPValidationException("response for different message imprint algorithm.");
            }
        } else if (d() == 0 || d() == 1) {
            throw new TSPValidationException("no time stamp token found and one expected.");
        }
    }
}
