package org.bouncycastle.cms;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.asn1.a0;
import org.bouncycastle.asn1.cms.g;
import org.bouncycastle.asn1.cms.o;
import org.bouncycastle.asn1.g0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.i0;
import org.bouncycastle.asn1.l2;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.z;
import org.bouncycastle.cms.b0;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.p;

public class j extends r {

    /* renamed from: c  reason: collision with root package name */
    y1 f21908c;

    /* renamed from: d  reason: collision with root package name */
    g f21909d;

    /* renamed from: e  reason: collision with root package name */
    private b f21910e;

    /* renamed from: f  reason: collision with root package name */
    private byte[] f21911f;

    /* renamed from: g  reason: collision with root package name */
    private org.bouncycastle.asn1.cms.b f21912g;

    /* renamed from: h  reason: collision with root package name */
    private h0 f21913h;

    /* renamed from: i  reason: collision with root package name */
    private org.bouncycastle.asn1.cms.b f21914i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f21915j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f21916k;

    /* renamed from: l  reason: collision with root package name */
    private n1 f21917l;

    class a implements a {
        a() {
        }

        public h0 a() {
            try {
                return j.this.d();
            } catch (IOException unused) {
                throw new IllegalStateException("can't parse authenticated attributes!");
            }
        }

        public boolean b() {
            return false;
        }
    }

    public j(InputStream inputStream) throws CMSException, IOException {
        this(inputStream, (p) null);
    }

    public j(InputStream inputStream, p pVar) throws CMSException, IOException {
        super(inputStream);
        this.f21915j = true;
        g gVar = new g((g0) this.f22172a.a(16));
        this.f21909d = gVar;
        org.bouncycastle.asn1.cms.g0 f10 = gVar.f();
        if (f10 != null) {
            this.f21917l = new n1(f10);
        }
        h0 Z = h0.Z(this.f21909d.g().o());
        this.f21910e = this.f21909d.e();
        b b10 = this.f21909d.b();
        if (b10 == null) {
            o c10 = this.f21909d.c();
            this.f21908c = b0.a(Z, this.f21910e, new b0.a(this.f21910e, c10.b(), new g0(((a0) c10.a(4)).b())));
        } else if (pVar != null) {
            o c11 = this.f21909d.c();
            try {
                this.f21908c = b0.b(Z, this.f21910e, new b0.b(pVar.a(b10), c11.b(), new g0(((a0) c11.a(4)).b())), new a());
            } catch (OperatorCreationException e10) {
                throw new CMSException("unable to create digest calculator: " + e10.getMessage(), e10);
            }
        } else {
            throw new CMSException("a digest calculator provider is required if authenticated attributes are present");
        }
    }

    public j(byte[] bArr) throws CMSException, IOException {
        this((InputStream) new ByteArrayInputStream(bArr));
    }

    public j(byte[] bArr, p pVar) throws CMSException, IOException {
        this((InputStream) new ByteArrayInputStream(bArr), pVar);
    }

    private byte[] c(h hVar) throws IOException {
        if (hVar != null) {
            return hVar.o().getEncoded();
        }
        return null;
    }

    /* access modifiers changed from: private */
    public h0 d() throws IOException {
        if (this.f21912g == null && this.f21915j) {
            i0 a10 = this.f21909d.a();
            if (a10 != null) {
                this.f21913h = (h0) a10.o();
            }
            this.f21915j = false;
        }
        return this.f21913h;
    }

    public org.bouncycastle.asn1.cms.b e() throws IOException {
        h0 d10;
        if (this.f21912g == null && this.f21915j && (d10 = d()) != null) {
            this.f21912g = new org.bouncycastle.asn1.cms.b(d10);
        }
        return this.f21912g;
    }

    public byte[] f() {
        org.bouncycastle.asn1.cms.b bVar = this.f21912g;
        if (bVar != null) {
            return z.Z(bVar.d(org.bouncycastle.asn1.cms.j.f95913b).K().b0(0)).b0();
        }
        return null;
    }

    public byte[] g() throws IOException {
        if (this.f21911f == null) {
            e();
            this.f21911f = this.f21909d.d().b0();
        }
        return org.bouncycastle.util.a.p(this.f21911f);
    }

    public String h() {
        return this.f21910e.J().toString();
    }

    public byte[] i() {
        try {
            return c(this.f21910e.Q());
        } catch (Exception e10) {
            throw new RuntimeException("exception getting encryption parameters " + e10);
        }
    }

    public b j() {
        return this.f21910e;
    }

    public n1 k() {
        return this.f21917l;
    }

    public y1 l() {
        return this.f21908c;
    }

    public org.bouncycastle.asn1.cms.b m() throws IOException {
        if (this.f21914i == null && this.f21916k) {
            i0 h10 = this.f21909d.h();
            this.f21916k = false;
            if (h10 != null) {
                i iVar = new i();
                while (true) {
                    h readObject = h10.readObject();
                    if (readObject == null) {
                        break;
                    }
                    iVar.a(((g0) readObject).o());
                }
                this.f21914i = new org.bouncycastle.asn1.cms.b((h0) new l2(iVar));
            }
        }
        return this.f21914i;
    }
}
