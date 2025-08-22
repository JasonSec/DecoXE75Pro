package org.bouncycastle.pkcs;

import java.io.IOException;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.l2;
import org.bouncycastle.asn1.pkcs.a;
import org.bouncycastle.asn1.pkcs.b0;
import org.bouncycastle.asn1.pkcs.d;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.asn1.x509.o;
import org.bouncycastle.asn1.x509.p;
import org.bouncycastle.asn1.y;
import org.bouncycastle.cert.X509CRLHolder;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.operator.d0;

public class i {

    /* renamed from: a  reason: collision with root package name */
    private y f101198a;

    /* renamed from: b  reason: collision with root package name */
    private h f101199b;

    /* renamed from: c  reason: collision with root package name */
    private org.bouncycastle.asn1.i f101200c;

    public i(u uVar) {
        this.f101200c = new org.bouncycastle.asn1.i();
        this.f101198a = s.G7;
        this.f101199b = uVar;
    }

    public i(u uVar, d0 d0Var) {
        this.f101200c = new org.bouncycastle.asn1.i();
        this.f101198a = s.H7;
        this.f101199b = new l(uVar).a(d0Var).f();
    }

    public i(o oVar) throws IOException {
        this.f101200c = new org.bouncycastle.asn1.i();
        this.f101198a = s.I7;
        this.f101199b = new d(s.f96844r6, new f2(oVar.getEncoded()));
    }

    public i(p pVar) throws IOException {
        this.f101200c = new org.bouncycastle.asn1.i();
        this.f101198a = s.J7;
        this.f101199b = new d(s.f96853u6, new f2(pVar.getEncoded()));
    }

    public i(X509CRLHolder x509CRLHolder) throws IOException {
        this(x509CRLHolder.toASN1Structure());
    }

    public i(X509CertificateHolder x509CertificateHolder) throws IOException {
        this(x509CertificateHolder.toASN1Structure());
    }

    public i a(y yVar, h hVar) {
        this.f101200c.a(new a(yVar, new l2(hVar)));
        return this;
    }

    public h b() {
        return new h(new b0(this.f101198a, this.f101199b, new l2(this.f101200c)));
    }
}
