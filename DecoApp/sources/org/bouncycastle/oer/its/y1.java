package org.bouncycastle.oer.its;

import java.io.IOException;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.z;

public class y1 extends f2 {
    public y1(h hVar) throws IOException {
        super(hVar);
    }

    public y1(byte[] bArr) {
        super(bArr);
    }

    public static y1 f0(Object obj) {
        return obj instanceof y1 ? (y1) obj : new y1(z.Z(obj).b0());
    }
}
