package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;

public class u0 extends w implements g {

    /* renamed from: a  reason: collision with root package name */
    private h f95994a;

    public u0(c0 c0Var) {
        this.f95994a = c0Var;
    }

    public u0(y yVar) {
        this.f95994a = yVar;
    }

    public u0(z zVar) {
        this.f95994a = new n2(false, 0, (h) zVar);
    }

    public static u0 K(Object obj) {
        if (obj == null || (obj instanceof u0)) {
            return (u0) obj;
        }
        if (obj instanceof y) {
            return new u0((y) obj);
        }
        if (obj instanceof z) {
            return new u0((z) obj);
        }
        if (obj instanceof c0) {
            return new u0((c0) obj);
        }
        throw new IllegalArgumentException("Illegal object in SignerIdentifier: " + obj.getClass().getName());
    }

    public h J() {
        h hVar = this.f95994a;
        return hVar instanceof n0 ? z.a0((n0) hVar, false) : hVar;
    }

    public boolean L() {
        return this.f95994a instanceof n0;
    }

    public c0 o() {
        return this.f95994a.o();
    }
}
