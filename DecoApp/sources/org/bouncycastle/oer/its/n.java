package org.bouncycastle.oer.its;

import java.math.BigInteger;
import org.bouncycastle.asn1.t;

public class n extends g2 {
    public n(int i10) {
        super(i10);
    }

    public n(BigInteger bigInteger) {
        super(bigInteger);
    }

    public static n L(Object obj) {
        return obj instanceof n ? (n) obj : new n(t.Z(obj).c0());
    }
}
