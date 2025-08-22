package org.bouncycastle.cert.ocsp;

import java.util.Date;
import java.util.List;
import java.util.Set;
import org.bouncycastle.asn1.ocsp.c;
import org.bouncycastle.asn1.ocsp.m;
import org.bouncycastle.asn1.ocsp.p;
import org.bouncycastle.asn1.x509.y;
import org.bouncycastle.asn1.x509.z;

public class n {

    /* renamed from: a  reason: collision with root package name */
    private p f98011a;

    /* renamed from: b  reason: collision with root package name */
    private z f98012b;

    public n(p pVar) {
        this.f98011a = pVar;
        this.f98012b = pVar.T();
    }

    public c a() {
        return new c(this.f98011a.J());
    }

    public d b() {
        c K = this.f98011a.K();
        if (K.n() == 0) {
            return null;
        }
        return K.n() == 1 ? new m(m.J(K.L())) : new o();
    }

    public Set c() {
        return i.b(this.f98012b);
    }

    public y d(org.bouncycastle.asn1.y yVar) {
        z zVar = this.f98012b;
        if (zVar != null) {
            return zVar.L(yVar);
        }
        return null;
    }

    public List e() {
        return i.c(this.f98012b);
    }

    public Date f() {
        if (this.f98011a.S() == null) {
            return null;
        }
        return i.a(this.f98011a.S());
    }

    public Set g() {
        return i.d(this.f98012b);
    }

    public Date h() {
        return i.a(this.f98011a.V());
    }

    public boolean i() {
        return this.f98012b != null;
    }
}
