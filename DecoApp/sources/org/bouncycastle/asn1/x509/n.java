package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;

public class n extends w {

    /* renamed from: a  reason: collision with root package name */
    private y f97410a;

    private n(y yVar) {
        this.f97410a = yVar;
    }

    public static n K(Object obj) {
        if (obj instanceof n) {
            return (n) obj;
        }
        if (obj != null) {
            return new n(y.e0(obj));
        }
        return null;
    }

    public String J() {
        return this.f97410a.d0();
    }

    public c0 o() {
        return this.f97410a;
    }
}
