package org.bouncycastle.dvcs;

import in.e;
import in.f;
import in.h;
import in.k;
import java.io.IOException;
import java.math.BigInteger;
import org.bouncycastle.asn1.cms.n;
import org.bouncycastle.asn1.x509.a0;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.asn1.x509.c0;
import org.bouncycastle.asn1.y;
import org.bouncycastle.cms.m0;

public abstract class g {

    /* renamed from: a  reason: collision with root package name */
    private final a0 f67749a = new a0();

    /* renamed from: b  reason: collision with root package name */
    private final m0 f67750b = new m0();

    /* renamed from: c  reason: collision with root package name */
    protected final h f67751c;

    protected g(h hVar) {
        this.f67751c = hVar;
    }

    public void a(y yVar, boolean z10, org.bouncycastle.asn1.h hVar) throws DVCSException {
        try {
            this.f67749a.a(yVar, z10, hVar);
        } catch (IOException e10) {
            throw new DVCSException("cannot encode extension: " + e10.getMessage(), e10);
        }
    }

    /* access modifiers changed from: protected */
    public f b(k kVar) throws DVCSException {
        if (!this.f67749a.h()) {
            this.f67751c.f(this.f67749a.e());
        }
        return new f(new n(e.f87815e, new f(this.f67751c.a(), kVar)));
    }

    public void c(b0 b0Var) {
        this.f67751c.b(b0Var);
    }

    public void d(c0 c0Var) {
        this.f67751c.c(c0Var);
    }

    public void e(b0 b0Var) {
        this.f67751c.d(b0Var);
    }

    public void f(c0 c0Var) {
        this.f67751c.e(c0Var);
    }

    public void g(BigInteger bigInteger) {
        this.f67751c.g(bigInteger);
    }

    public void h(b0 b0Var) {
        this.f67751c.j(b0Var);
    }
}
