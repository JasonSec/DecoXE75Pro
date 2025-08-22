package org.bouncycastle.oer.its;

import java.io.IOException;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.z;

public class q0 extends f2 {
    public q0(h hVar) throws IOException {
        super(hVar);
    }

    public q0(byte[] bArr) {
        super(bArr);
    }

    public static q0 f0(Object obj) {
        if (obj instanceof q0) {
            return (q0) obj;
        }
        if (obj != null) {
            return new q0(z.Z(obj).b0());
        }
        return null;
    }
}
