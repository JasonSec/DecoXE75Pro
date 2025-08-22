package org.bouncycastle.oer.its;

import java.math.BigInteger;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.util.b;

public class i0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private final BigInteger f100692a;

    private i0(t tVar) {
        int l10 = b.l(tVar.c0());
        if (l10 < 0 || l10 > 65535) {
            throw new IllegalArgumentException("value out of range");
        }
        this.f100692a = tVar.c0();
    }

    public static i0 J(Object obj) {
        if (obj instanceof i0) {
            return (i0) obj;
        }
        if (obj != null) {
            return new i0(t.Z(obj));
        }
        return null;
    }

    public c0 o() {
        return new t(this.f100692a);
    }
}
