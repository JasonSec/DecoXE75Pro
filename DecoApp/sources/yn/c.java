package yn;

import java.security.PublicKey;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.cert.ocsp.OCSPException;
import org.bouncycastle.cert.ocsp.l;
import org.bouncycastle.operator.o;

public class c extends l {
    public c(PublicKey publicKey, o oVar) throws OCSPException {
        super(c1.L(publicKey.getEncoded()), oVar);
    }

    public c(X500Principal x500Principal) {
        super(d.L(x500Principal.getEncoded()));
    }
}
