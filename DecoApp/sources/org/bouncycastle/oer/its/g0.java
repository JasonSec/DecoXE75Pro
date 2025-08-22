package org.bouncycastle.oer.its;

import java.math.BigInteger;
import org.bouncycastle.asn1.t;

public class g0 extends t {
    public g0(long j10) {
        super(j10);
    }

    public g0(BigInteger bigInteger) {
        super(bigInteger);
    }

    public g0(byte[] bArr) {
        super(bArr);
    }

    public static g0 n0(Object obj) {
        return obj instanceof g0 ? (g0) obj : new g0(t.Z(obj).c0());
    }
}
