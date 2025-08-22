package org.bouncycastle.oer.its;

import java.math.BigInteger;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;

public class g2 extends w {

    /* renamed from: a  reason: collision with root package name */
    private final int f100683a;

    public g2(int i10) {
        this.f100683a = K(i10);
    }

    public g2(BigInteger bigInteger) {
        this.f100683a = bigInteger.intValue();
    }

    public static g2 J(Object obj) {
        return obj instanceof g2 ? (g2) obj : new g2(t.Z(obj).c0());
    }

    /* access modifiers changed from: protected */
    public int K(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("Uint16 must be >= 0");
        } else if (i10 <= 65535) {
            return i10;
        } else {
            throw new IllegalArgumentException("Uint16 must be <= 0xFFFF");
        }
    }

    public c0 o() {
        return new t((long) this.f100683a);
    }
}
