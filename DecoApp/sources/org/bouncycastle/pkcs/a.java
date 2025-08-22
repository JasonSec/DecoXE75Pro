package org.bouncycastle.pkcs;

import java.io.OutputStream;
import org.bouncycastle.asn1.pkcs.n;
import org.bouncycastle.asn1.pkcs.r;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.t;
import org.bouncycastle.operator.y;

class a {

    /* renamed from: a  reason: collision with root package name */
    private d f101157a;

    a(d dVar) {
        this.f101157a = dVar;
    }

    public n a(char[] cArr, byte[] bArr) throws PKCSException {
        try {
            y a10 = this.f101157a.a(cArr);
            OutputStream outputStream = a10.getOutputStream();
            outputStream.write(bArr);
            outputStream.close();
            b a11 = a10.a();
            t tVar = new t(this.f101157a.b(), a10.getMac());
            r K = r.K(a11.Q());
            return new n(tVar, K.J(), K.L().intValue());
        } catch (Exception e10) {
            throw new PKCSException("unable to process data: " + e10.getMessage(), e10);
        }
    }
}
