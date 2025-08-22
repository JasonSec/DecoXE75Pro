package org.bouncycastle.cms;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.asn1.cms.d;
import org.bouncycastle.asn1.cms.n;
import org.bouncycastle.asn1.cms.q;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.y;
import org.bouncycastle.util.g;

public class e implements g {

    /* renamed from: a  reason: collision with root package name */
    y1 f21862a;

    /* renamed from: b  reason: collision with root package name */
    n f21863b;

    /* renamed from: c  reason: collision with root package name */
    private n1 f21864c;

    /* renamed from: d  reason: collision with root package name */
    private org.bouncycastle.asn1.x509.b f21865d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public h0 f21866e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public byte[] f21867f;

    /* renamed from: g  reason: collision with root package name */
    private h0 f21868g;

    class a implements i0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ q f21869a;

        a(q qVar) {
            this.f21869a = qVar;
        }

        public y getContentType() {
            return this.f21869a.K();
        }

        public InputStream getInputStream() throws IOException, CMSException {
            return new ByteArrayInputStream(org.bouncycastle.util.a.B(this.f21869a.L().b0(), e.this.f21867f));
        }
    }

    class b implements a {
        b() {
        }

        public h0 a() {
            return e.this.f21866e;
        }

        public boolean b() {
            return true;
        }
    }

    public e(InputStream inputStream) throws CMSException {
        this(t0.t(inputStream));
    }

    public e(n nVar) throws CMSException {
        this.f21863b = nVar;
        d L = d.L(nVar.J());
        if (L.T() != null) {
            this.f21864c = new n1(L.T());
        }
        h0 V = L.V();
        q K = L.K();
        this.f21865d = K.J();
        this.f21867f = L.S().b0();
        a aVar = new a(K);
        this.f21866e = L.J();
        this.f21868g = L.W();
        this.f21862a = this.f21866e != null ? b0.b(V, this.f21865d, aVar, new b()) : b0.a(V, this.f21865d, aVar);
    }

    public e(byte[] bArr) throws CMSException {
        this(t0.v(bArr));
    }

    public org.bouncycastle.asn1.cms.b c() {
        h0 h0Var = this.f21866e;
        if (h0Var == null) {
            return null;
        }
        return new org.bouncycastle.asn1.cms.b(h0Var);
    }

    public byte[] d() {
        return org.bouncycastle.util.a.p(this.f21867f);
    }

    public n1 e() {
        return this.f21864c;
    }

    public y1 f() {
        return this.f21862a;
    }

    public org.bouncycastle.asn1.cms.b g() {
        h0 h0Var = this.f21868g;
        if (h0Var == null) {
            return null;
        }
        return new org.bouncycastle.asn1.cms.b(h0Var);
    }

    public byte[] getEncoded() throws IOException {
        return this.f21863b.getEncoded();
    }

    public n h() {
        return this.f21863b;
    }
}
