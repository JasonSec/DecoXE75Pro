package fp;

import java.io.IOException;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.k0;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.util.j;

public class b {
    public static c0 a(byte[] bArr) throws IOException {
        return c0.V(((z) c0.V(bArr)).b0());
    }

    private static Collection b(byte[] bArr) throws CertificateParsingException {
        Object o10;
        if (bArr == null) {
            return Collections.EMPTY_LIST;
        }
        try {
            ArrayList arrayList = new ArrayList();
            Enumeration d02 = f0.a0(a(bArr)).d0();
            while (d02.hasMoreElements()) {
                b0 K = b0.K(d02.nextElement());
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(j.g(K.n()));
                switch (K.n()) {
                    case 0:
                    case 3:
                    case 5:
                        o10 = K.Q().o();
                        break;
                    case 1:
                    case 2:
                    case 6:
                        o10 = ((k0) K.Q()).getString();
                        break;
                    case 4:
                        o10 = d.L(K.Q()).toString();
                        break;
                    case 7:
                        arrayList2.add(z.Z(K.Q()).b0());
                        continue;
                    case 8:
                        o10 = y.e0(K.Q()).d0();
                        break;
                    default:
                        throw new IOException("Bad tag number: " + K.n());
                }
                arrayList2.add(o10);
                arrayList.add(arrayList2);
            }
            return Collections.unmodifiableCollection(arrayList);
        } catch (Exception e10) {
            throw new CertificateParsingException(e10.getMessage());
        }
    }

    public static Collection c(X509Certificate x509Certificate) throws CertificateParsingException {
        return b(x509Certificate.getExtensionValue(org.bouncycastle.asn1.x509.y.f97631i.d0()));
    }

    public static Collection d(X509Certificate x509Certificate) throws CertificateParsingException {
        return b(x509Certificate.getExtensionValue(org.bouncycastle.asn1.x509.y.f97630h.d0()));
    }
}
