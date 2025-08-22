package xo;

import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.asn1.x509.b1;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cms.h1;
import org.bouncycastle.cms.v1;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private final u f104480a;

    /* renamed from: b  reason: collision with root package name */
    private final X509CertificateHolder[] f104481b;

    public a(u uVar, X509CertificateHolder x509CertificateHolder) {
        this(uVar, new X509CertificateHolder[]{x509CertificateHolder});
    }

    public a(u uVar, X509CertificateHolder[] x509CertificateHolderArr) {
        this.f104480a = uVar;
        X509CertificateHolder[] x509CertificateHolderArr2 = new X509CertificateHolder[x509CertificateHolderArr.length];
        this.f104481b = x509CertificateHolderArr2;
        System.arraycopy(x509CertificateHolderArr, 0, x509CertificateHolderArr2, 0, x509CertificateHolderArr.length);
    }

    private byte[] e() {
        b1 J = b1.J(this.f104481b[0].getExtensions());
        if (J == null) {
            return null;
        }
        return J.Q();
    }

    public X509CertificateHolder a() {
        return this.f104481b[0];
    }

    public X509CertificateHolder[] b() {
        X509CertificateHolder[] x509CertificateHolderArr = this.f104481b;
        int length = x509CertificateHolderArr.length;
        X509CertificateHolder[] x509CertificateHolderArr2 = new X509CertificateHolder[length];
        System.arraycopy(x509CertificateHolderArr, 0, x509CertificateHolderArr2, 0, length);
        return x509CertificateHolderArr2;
    }

    public u c() {
        return this.f104480a;
    }

    public v1 d() {
        return new h1(this.f104481b[0].getIssuer(), this.f104481b[0].getSerialNumber(), e());
    }
}
