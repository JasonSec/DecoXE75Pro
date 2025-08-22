package org.bouncycastle.oer.its;

import java.math.BigInteger;
import org.bouncycastle.asn1.t;

public class z0 extends t {
    public z0(long j10) {
        super(j10);
        o0();
    }

    public z0(BigInteger bigInteger) {
        super(bigInteger);
        o0();
    }

    public z0(byte[] bArr) {
        super(bArr);
        o0();
    }

    public static z0 n0(Object obj) {
        return obj instanceof z0 ? (z0) obj : new z0(t.Z(obj).c0());
    }

    private void o0() {
        if (BigInteger.ZERO.compareTo(c0()) >= 0) {
            throw new IllegalStateException("psid must be greater than zero");
        }
    }
}
