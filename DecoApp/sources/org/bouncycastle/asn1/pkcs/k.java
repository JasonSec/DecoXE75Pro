package org.bouncycastle.asn1.pkcs;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.y;

public class k extends w {

    /* renamed from: a  reason: collision with root package name */
    private b f96773a;

    private k(f0 f0Var) {
        this.f96773a = b.K(f0Var);
    }

    public k(y yVar) {
        this.f96773a = new b(yVar);
    }

    public k(y yVar, h hVar) {
        this.f96773a = new b(yVar, hVar);
    }

    public static k K(Object obj) {
        if (obj instanceof k) {
            return (k) obj;
        }
        if (obj != null) {
            return new k(f0.a0(obj));
        }
        return null;
    }

    public y J() {
        return this.f96773a.J();
    }

    public h L() {
        return this.f96773a.Q();
    }

    public c0 o() {
        return this.f96773a.o();
    }
}
