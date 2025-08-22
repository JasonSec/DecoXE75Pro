package org.bouncycastle.dvcs;

import java.io.OutputStream;
import org.bouncycastle.asn1.x509.t;
import org.bouncycastle.operator.o;

public class l {

    /* renamed from: a  reason: collision with root package name */
    private final o f67756a;

    public l(o oVar) {
        this.f67756a = oVar;
    }

    public k a(byte[] bArr) throws DVCSException {
        try {
            OutputStream outputStream = this.f67756a.getOutputStream();
            outputStream.write(bArr);
            outputStream.close();
            return new k(new t(this.f67756a.a(), this.f67756a.c()));
        } catch (Exception e10) {
            throw new DVCSException("unable to build MessageImprint: " + e10.getMessage(), e10);
        }
    }
}
