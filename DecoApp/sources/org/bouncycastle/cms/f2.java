package org.bouncycastle.cms;

import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.g;
import org.bouncycastle.operator.g0;
import org.bouncycastle.operator.h;
import org.bouncycastle.operator.o;
import org.bouncycastle.operator.p;

public class f2 {

    /* renamed from: a  reason: collision with root package name */
    private h f21885a;

    /* renamed from: b  reason: collision with root package name */
    private p f21886b;

    /* renamed from: c  reason: collision with root package name */
    private g0 f21887c;

    /* renamed from: d  reason: collision with root package name */
    private j0 f21888d;

    public f2(j0 j0Var, g0 g0Var, h hVar, p pVar) {
        this.f21888d = j0Var;
        this.f21887c = g0Var;
        this.f21885a = hVar;
        this.f21886b = pVar;
    }

    public X509CertificateHolder a() {
        return this.f21885a.b();
    }

    public g b(b bVar, b bVar2) throws OperatorCreationException {
        return this.f21885a.a(new b(this.f21887c.a(this.f21888d.a(bVar2, bVar)).J(), bVar.Q()));
    }

    public o c(b bVar) throws OperatorCreationException {
        return this.f21886b.a(bVar);
    }

    public boolean d() {
        return this.f21885a.c();
    }
}
