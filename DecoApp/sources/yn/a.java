package yn;

import java.security.PublicKey;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.cert.ocsp.OCSPException;
import org.bouncycastle.cert.ocsp.b;
import org.bouncycastle.operator.o;

public class a extends b {
    public a(PublicKey publicKey, o oVar) throws OCSPException {
        super(c1.L(publicKey.getEncoded()), oVar);
    }

    public a(X500Principal x500Principal) {
        super(new c(x500Principal));
    }
}
