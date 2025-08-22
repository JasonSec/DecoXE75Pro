package org.bouncycastle.asn1.eac;

import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;

public abstract class l extends w {
    public static l J(Object obj) {
        if (obj instanceof l) {
            return (l) obj;
        }
        if (obj == null) {
            return null;
        }
        f0 a02 = f0.a0(obj);
        return y.e0(a02.c0(0)).i0(g.f96167r) ? new i(a02) : new m(a02);
    }

    public abstract y K();
}
