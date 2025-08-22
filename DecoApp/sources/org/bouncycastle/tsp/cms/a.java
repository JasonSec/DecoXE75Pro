package org.bouncycastle.tsp.cms;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import org.bouncycastle.asn1.c2;
import org.bouncycastle.asn1.cms.b;
import org.bouncycastle.asn1.cms.k;
import org.bouncycastle.asn1.cms.n;
import org.bouncycastle.asn1.cms.v;
import org.bouncycastle.asn1.cms.x0;
import org.bouncycastle.asn1.cms.y0;
import org.bouncycastle.asn1.cms.z0;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.y;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.o;
import org.bouncycastle.operator.p;
import org.bouncycastle.tsp.h;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private z0 f102296a;

    /* renamed from: b  reason: collision with root package name */
    private n f102297b;

    /* renamed from: c  reason: collision with root package name */
    private f f102298c;

    public a(InputStream inputStream) throws IOException {
        try {
            l(n.L(new s(inputStream).r()));
        } catch (ClassCastException e10) {
            throw new IOException("Malformed content: " + e10);
        } catch (IllegalArgumentException e11) {
            throw new IOException("Malformed content: " + e11);
        }
    }

    public a(n nVar) {
        l(nVar);
    }

    public a(byte[] bArr) throws IOException {
        this((InputStream) new ByteArrayInputStream(bArr));
    }

    private void l(n nVar) {
        this.f102297b = nVar;
        y yVar = k.C4;
        if (yVar.T(nVar.K())) {
            z0 Q = z0.Q(nVar.J());
            this.f102296a = Q;
            this.f102298c = new f(Q);
            return;
        }
        throw new IllegalArgumentException("Malformed content - type must be " + yVar.d0());
    }

    public a a(h hVar) throws CMSException {
        x0[] i10 = this.f102298c.i();
        x0[] x0VarArr = new x0[(i10.length + 1)];
        System.arraycopy(i10, 0, x0VarArr, 0, i10.length);
        x0VarArr[i10.length] = new x0(hVar.l().q());
        return new a(new n(k.C4, new z0(this.f102296a.K(), this.f102296a.S(), this.f102296a.J(), new v(new y0(x0VarArr)))));
    }

    public byte[] b(o oVar) throws CMSException {
        return this.f102298c.a(oVar);
    }

    public byte[] c() {
        if (this.f102296a.J() != null) {
            return this.f102296a.J().b0();
        }
        return null;
    }

    public URI d() throws URISyntaxException {
        c2 K = this.f102296a.K();
        if (K != null) {
            return new URI(K.getString());
        }
        return null;
    }

    public byte[] e() throws IOException {
        return this.f102297b.getEncoded();
    }

    public String f() {
        return this.f102298c.c();
    }

    public String g() {
        return this.f102298c.d();
    }

    public o h(p pVar) throws OperatorCreationException {
        return this.f102298c.e(pVar);
    }

    public b i() {
        return this.f102298c.f();
    }

    public h[] j() throws CMSException {
        return this.f102298c.h();
    }

    public void k(o oVar) throws CMSException {
        this.f102298c.j(oVar);
    }

    public void m(p pVar, byte[] bArr) throws ImprintDigestInvalidException, CMSException {
        this.f102298c.k(pVar, bArr);
    }

    public void n(p pVar, byte[] bArr, h hVar) throws ImprintDigestInvalidException, CMSException {
        this.f102298c.l(pVar, bArr, hVar);
    }
}
