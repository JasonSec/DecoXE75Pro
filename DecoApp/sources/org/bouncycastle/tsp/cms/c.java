package org.bouncycastle.tsp.cms;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import org.bouncycastle.asn1.c2;
import org.bouncycastle.asn1.cms.a1;
import org.bouncycastle.asn1.cms.b;
import org.bouncycastle.asn1.cms.k;
import org.bouncycastle.asn1.cms.o;
import org.bouncycastle.asn1.y;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.r;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.p;
import org.bouncycastle.tsp.h;

public class c extends r {

    /* renamed from: c  reason: collision with root package name */
    private a1 f102299c;

    /* renamed from: d  reason: collision with root package name */
    private f f102300d;

    public c(InputStream inputStream) throws CMSException {
        super(inputStream);
        k(this.f22172a);
    }

    public c(byte[] bArr) throws CMSException {
        this((InputStream) new ByteArrayInputStream(bArr));
    }

    private void k(o oVar) throws CMSException {
        try {
            y yVar = k.C4;
            if (yVar.T(oVar.b())) {
                this.f102299c = a1.d(oVar.a(16));
                return;
            }
            throw new IllegalArgumentException("Malformed content - type must be " + yVar.d0());
        } catch (IOException e10) {
            throw new CMSException("parsing exception: " + e10.getMessage(), e10);
        }
    }

    private void l() throws CMSException {
        try {
            if (this.f102300d == null) {
                InputStream c10 = c();
                if (c10 != null) {
                    dp.c.a(c10);
                }
                this.f102300d = new f(this.f102299c);
            }
        } catch (IOException e10) {
            throw new CMSException("unable to parse evidence block: " + e10.getMessage(), e10);
        }
    }

    public byte[] b(org.bouncycastle.operator.o oVar) throws CMSException {
        return this.f102300d.a(oVar);
    }

    public InputStream c() {
        if (this.f102299c.a() != null) {
            return this.f102299c.a().b();
        }
        return null;
    }

    public URI d() throws URISyntaxException {
        c2 b10 = this.f102299c.b();
        if (b10 != null) {
            return new URI(b10.getString());
        }
        return null;
    }

    public String e() {
        return this.f102300d.c();
    }

    public String f() {
        return this.f102300d.d();
    }

    public org.bouncycastle.operator.o g(p pVar) throws OperatorCreationException {
        try {
            l();
            return this.f102300d.e(pVar);
        } catch (CMSException e10) {
            throw new OperatorCreationException("unable to extract algorithm ID: " + e10.getMessage(), e10);
        }
    }

    public b h() {
        return this.f102300d.f();
    }

    public h[] i() throws CMSException {
        l();
        return this.f102300d.h();
    }

    public void j(org.bouncycastle.operator.o oVar) throws CMSException {
        this.f102300d.j(oVar);
    }

    public void m(p pVar, byte[] bArr) throws ImprintDigestInvalidException, CMSException {
        l();
        this.f102300d.k(pVar, bArr);
    }

    public void n(p pVar, byte[] bArr, h hVar) throws ImprintDigestInvalidException, CMSException {
        l();
        this.f102300d.l(pVar, bArr, hVar);
    }
}
