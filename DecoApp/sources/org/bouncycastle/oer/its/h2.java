package org.bouncycastle.oer.its;

import java.math.BigInteger;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;

public class h2 extends w {

    /* renamed from: a  reason: collision with root package name */
    private final int f100687a;

    public h2(int i10) {
        this.f100687a = K(i10);
    }

    public h2(BigInteger bigInteger) {
        this.f100687a = bigInteger.intValue();
    }

    public static h2 J(Object obj) {
        return obj instanceof h2 ? (h2) obj : new h2(t.Z(obj).c0());
    }

    /* access modifiers changed from: protected */
    public int K(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("Uint16 must be >= 0");
        } else if (i10 <= 255) {
            return i10;
        } else {
            throw new IllegalArgumentException("Uint16 must be <= 0xFF");
        }
    }

    public c0 o() {
        return new t((long) this.f100687a);
    }
}
