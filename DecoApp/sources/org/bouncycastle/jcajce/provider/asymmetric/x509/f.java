package org.bouncycastle.jcajce.provider.asymmetric.x509;

import java.security.cert.CRLException;
import org.bouncycastle.asn1.x509.p;
import org.bouncycastle.jcajce.util.d;

class f extends e {

    /* renamed from: f  reason: collision with root package name */
    private final byte[] f99118f;

    /* renamed from: g  reason: collision with root package name */
    private final CRLException f99119g;

    f(d dVar, p pVar, String str, byte[] bArr, boolean z10, byte[] bArr2, CRLException cRLException) {
        super(dVar, pVar, str, bArr, z10);
        this.f99118f = bArr2;
        this.f99119g = cRLException;
    }

    public byte[] getEncoded() throws CRLException {
        CRLException cRLException = this.f99119g;
        if (cRLException == null) {
            byte[] bArr = this.f99118f;
            if (bArr != null) {
                return bArr;
            }
            throw new CRLException();
        }
        throw cRLException;
    }
}
