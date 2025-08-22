package org.bouncycastle.openssl;

import java.io.IOException;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.s;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.util.a;

public class m {

    /* renamed from: a  reason: collision with root package name */
    private final X509CertificateHolder f101009a;

    /* renamed from: b  reason: collision with root package name */
    private final a f101010b;

    public m(X509CertificateHolder x509CertificateHolder, a aVar) {
        this.f101009a = x509CertificateHolder;
        this.f101010b = aVar;
    }

    public m(byte[] bArr) throws IOException {
        s sVar = new s(bArr);
        this.f101009a = new X509CertificateHolder(sVar.r().getEncoded());
        c0 r10 = sVar.r();
        if (r10 != null) {
            this.f101010b = new a(r10.getEncoded());
        } else {
            this.f101010b = null;
        }
    }

    public X509CertificateHolder a() {
        return this.f101009a;
    }

    public byte[] b() throws IOException {
        return a.B(this.f101009a.getEncoded(), this.f101010b.d().getEncoded());
    }

    public a c() {
        return this.f101010b;
    }
}
