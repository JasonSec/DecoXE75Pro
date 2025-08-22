package zn;

import java.io.IOException;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.cms.n;
import org.bouncycastle.cert.X509CRLHolder;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cmc.CMCException;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.l0;
import org.bouncycastle.util.g;
import org.bouncycastle.util.s;

public class a implements g {

    /* renamed from: a  reason: collision with root package name */
    private final l0 f98622a;

    public a(n nVar) throws CMCException {
        try {
            l0 l0Var = new l0(nVar);
            this.f98622a = l0Var;
            if (l0Var.k().size() != 0) {
                throw new CMCException("malformed response: SignerInfo structures found");
            } else if (l0Var.h() != null) {
                throw new CMCException("malformed response: Signed Content found");
            }
        } catch (CMSException e10) {
            throw new CMCException("malformed response: " + e10.getMessage(), e10);
        }
    }

    public a(byte[] bArr) throws CMCException {
        this(c(bArr));
    }

    private static n c(byte[] bArr) throws CMCException {
        try {
            return n.L(c0.V(bArr));
        } catch (Exception e10) {
            throw new CMCException("malformed data: " + e10.getMessage(), e10);
        }
    }

    public s<X509CRLHolder> a() {
        return this.f98622a.c();
    }

    public s<X509CertificateHolder> b() {
        return this.f98622a.d();
    }

    public byte[] getEncoded() throws IOException {
        return this.f98622a.getEncoded();
    }
}
