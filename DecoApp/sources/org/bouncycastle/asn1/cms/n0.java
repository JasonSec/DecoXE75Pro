package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;

public class n0 extends w implements g {

    /* renamed from: a  reason: collision with root package name */
    private h f95944a;

    public n0(c0 c0Var) {
        this.f95944a = c0Var;
    }

    public n0(y yVar) {
        this.f95944a = yVar;
    }

    public n0(z zVar) {
        this.f95944a = new n2(false, 0, (h) zVar);
    }

    public static n0 K(Object obj) {
        if (obj == null || (obj instanceof n0)) {
            return (n0) obj;
        }
        if (obj instanceof y) {
            return new n0((y) obj);
        }
        if (obj instanceof z) {
            return new n0((z) obj);
        }
        if (obj instanceof c0) {
            return new n0((c0) obj);
        }
        throw new IllegalArgumentException("Illegal object in RecipientIdentifier: " + obj.getClass().getName());
    }

    public h J() {
        h hVar = this.f95944a;
        return hVar instanceof org.bouncycastle.asn1.n0 ? z.a0((org.bouncycastle.asn1.n0) hVar, false) : y.J(hVar);
    }

    public boolean L() {
        return this.f95944a instanceof org.bouncycastle.asn1.n0;
    }

    public c0 o() {
        return this.f95944a.o();
    }
}
