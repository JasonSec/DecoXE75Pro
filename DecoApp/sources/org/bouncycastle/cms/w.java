package org.bouncycastle.cms;

import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.asn1.cms.n;
import org.bouncycastle.asn1.cms.q;
import org.bouncycastle.asn1.cms.t;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.cms.b0;
import org.bouncycastle.util.g;

public class w implements g {

    /* renamed from: a  reason: collision with root package name */
    y1 f22207a;

    /* renamed from: b  reason: collision with root package name */
    n f22208b;

    /* renamed from: c  reason: collision with root package name */
    private b f22209c;

    /* renamed from: d  reason: collision with root package name */
    private h0 f22210d;

    /* renamed from: e  reason: collision with root package name */
    private n1 f22211e;

    public w(InputStream inputStream) throws CMSException {
        this(t0.t(inputStream));
    }

    public w(n nVar) throws CMSException {
        this.f22208b = nVar;
        try {
            t L = t.L(nVar.J());
            if (L.S() != null) {
                this.f22211e = new n1(L.S());
            }
            h0 T = L.T();
            q K = L.K();
            this.f22209c = K.J();
            this.f22207a = b0.a(T, this.f22209c, new b0.c(this.f22209c, K.K(), new e0(K.L().b0())));
            this.f22210d = L.V();
        } catch (ClassCastException e10) {
            throw new CMSException("Malformed content.", e10);
        } catch (IllegalArgumentException e11) {
            throw new CMSException("Malformed content.", e11);
        }
    }

    public w(byte[] bArr) throws CMSException {
        this(t0.v(bArr));
    }

    private byte[] a(h hVar) throws IOException {
        if (hVar != null) {
            return hVar.o().getEncoded();
        }
        return null;
    }

    public b b() {
        return this.f22209c;
    }

    public String c() {
        return this.f22209c.J().d0();
    }

    public byte[] d() {
        try {
            return a(this.f22209c.Q());
        } catch (Exception e10) {
            throw new RuntimeException("exception getting encryption parameters " + e10);
        }
    }

    public n1 e() {
        return this.f22211e;
    }

    public y1 f() {
        return this.f22207a;
    }

    public org.bouncycastle.asn1.cms.b g() {
        h0 h0Var = this.f22210d;
        if (h0Var == null) {
            return null;
        }
        return new org.bouncycastle.asn1.cms.b(h0Var);
    }

    public byte[] getEncoded() throws IOException {
        return this.f22208b.getEncoded();
    }

    public n h() {
        return this.f22208b;
    }
}
