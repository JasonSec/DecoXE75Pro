package org.bouncycastle.cms;

import org.bouncycastle.asn1.cms.u0;
import org.bouncycastle.asn1.cms.y;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.z;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.f;
import org.bouncycastle.operator.j;
import org.bouncycastle.operator.n;
import org.bouncycastle.operator.o;
import org.bouncycastle.operator.p;

public class c2 {

    /* renamed from: a  reason: collision with root package name */
    private final n f21835a;

    /* renamed from: b  reason: collision with root package name */
    private p f21836b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f21837c;

    /* renamed from: d  reason: collision with root package name */
    private d f21838d;

    /* renamed from: e  reason: collision with root package name */
    private d f21839e;

    /* renamed from: f  reason: collision with root package name */
    private k0 f21840f;

    /* renamed from: g  reason: collision with root package name */
    private b f21841g;

    public c2(p pVar) {
        this(pVar, new w0());
    }

    public c2(p pVar, k0 k0Var) {
        this.f21835a = new j();
        this.f21836b = pVar;
        this.f21840f = k0Var;
    }

    private b2 c(f fVar, u0 u0Var) throws OperatorCreationException {
        b bVar = this.f21841g;
        o a10 = bVar != null ? this.f21836b.a(bVar) : this.f21836b.a(this.f21835a.c(fVar.a()));
        if (this.f21837c) {
            return new b2(u0Var, fVar, a10.a(), this.f21840f);
        }
        d dVar = this.f21838d;
        if (dVar == null && this.f21839e == null) {
            return new b2(u0Var, fVar, a10, this.f21840f, new x0(), (d) null);
        }
        if (dVar == null) {
            this.f21838d = new x0();
        }
        return new b2(u0Var, fVar, a10, this.f21840f, this.f21838d, this.f21839e);
    }

    public b2 a(f fVar, X509CertificateHolder x509CertificateHolder) throws OperatorCreationException {
        b2 c10 = c(fVar, new u0(new y(x509CertificateHolder.toASN1Structure())));
        c10.m(x509CertificateHolder);
        return c10;
    }

    public b2 b(f fVar, byte[] bArr) throws OperatorCreationException {
        return c(fVar, new u0((z) new f2(bArr)));
    }

    public c2 d(b bVar) {
        this.f21841g = bVar;
        return this;
    }

    public c2 e(boolean z10) {
        this.f21837c = z10;
        return this;
    }

    public c2 f(d dVar) {
        this.f21838d = dVar;
        return this;
    }

    public c2 g(d dVar) {
        this.f21839e = dVar;
        return this;
    }
}
