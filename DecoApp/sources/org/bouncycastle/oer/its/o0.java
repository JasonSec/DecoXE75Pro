package org.bouncycastle.oer.its;

import java.math.BigInteger;
import org.bouncycastle.asn1.t;

public class o0 extends t0 {
    public o0(long j10) {
        super(j10);
    }

    public o0(BigInteger bigInteger) {
        super(bigInteger);
    }

    public o0(byte[] bArr) {
        super(bArr);
    }

    public static o0 p0(Object obj) {
        return obj instanceof o0 ? (o0) obj : obj instanceof t0 ? new o0(((t0) obj).c0()) : new o0(t.Z(obj).c0());
    }
}
