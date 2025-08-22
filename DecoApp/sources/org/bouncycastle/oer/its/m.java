package org.bouncycastle.oer.its;

import java.math.BigInteger;
import org.bouncycastle.asn1.t;

public class m extends g2 implements j1 {
    public m(int i10) {
        super(i10);
    }

    public m(BigInteger bigInteger) {
        super(bigInteger);
    }

    public static m L(Object obj) {
        return obj instanceof m ? (m) obj : new m(t.Z(obj).c0());
    }
}
