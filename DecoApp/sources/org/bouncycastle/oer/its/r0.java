package org.bouncycastle.oer.its;

import java.math.BigInteger;
import org.bouncycastle.asn1.t;

public class r0 extends u0 {
    public r0(long j10) {
        super(j10);
    }

    public r0(BigInteger bigInteger) {
        super(bigInteger);
    }

    public r0(byte[] bArr) {
        super(bArr);
    }

    public static r0 p0(Object obj) {
        return obj instanceof r0 ? (r0) obj : obj instanceof u0 ? new r0(((u0) obj).c0()) : new r0(t.Z(obj).c0());
    }
}
