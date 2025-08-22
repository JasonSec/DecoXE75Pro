package org.bouncycastle.cert.jcajce;

import java.io.IOException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import org.bouncycastle.cert.X509CertificateHolder;

public class e extends org.bouncycastle.util.e {
    public e(Collection collection) throws CertificateEncodingException {
        super(c(collection));
    }

    private static Collection c(Collection collection) throws CertificateEncodingException {
        ArrayList arrayList = new ArrayList(collection.size());
        for (Object next : collection) {
            if (next instanceof X509Certificate) {
                try {
                    arrayList.add(new X509CertificateHolder(((X509Certificate) next).getEncoded()));
                } catch (IOException e10) {
                    throw new CertificateEncodingException("unable to read encoding: " + e10.getMessage());
                }
            } else {
                arrayList.add((X509CertificateHolder) next);
            }
        }
        return arrayList;
    }
}
