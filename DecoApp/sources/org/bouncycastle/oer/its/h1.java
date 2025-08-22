package org.bouncycastle.oer.its;

import java.math.BigInteger;
import org.bouncycastle.asn1.t;

public class h1 extends g2 {
    public h1(int i10) {
        super(i10);
    }

    public h1(BigInteger bigInteger) {
        super(bigInteger);
    }

    public static h1 L(Object obj) {
        return obj instanceof h1 ? (h1) obj : new h1(t.Z(obj).c0());
    }
}
