package org.bouncycastle.asn1.pkcs;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.y;

public class m extends w {

    /* renamed from: a  reason: collision with root package name */
    private b f96776a;

    private m(f0 f0Var) {
        this.f96776a = b.K(f0Var);
    }

    public m(y yVar, h hVar) {
        this.f96776a = new b(yVar, hVar);
    }

    public static m K(Object obj) {
        if (obj instanceof m) {
            return (m) obj;
        }
        if (obj != null) {
            return new m(f0.a0(obj));
        }
        return null;
    }

    public y J() {
        return this.f96776a.J();
    }

    public h L() {
        return this.f96776a.Q();
    }

    public c0 o() {
        return this.f96776a.o();
    }
}
