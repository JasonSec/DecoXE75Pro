package org.bouncycastle.cert.jcajce;

import java.io.IOException;
import java.security.cert.CRLException;
import java.security.cert.X509CRL;
import java.util.ArrayList;
import java.util.Collection;
import org.bouncycastle.cert.X509CRLHolder;
import org.bouncycastle.util.e;

public class d extends e {
    public d(Collection collection) throws CRLException {
        super(c(collection));
    }

    private static Collection c(Collection collection) throws CRLException {
        ArrayList arrayList = new ArrayList(collection.size());
        for (Object next : collection) {
            if (next instanceof X509CRL) {
                try {
                    arrayList.add(new X509CRLHolder(((X509CRL) next).getEncoded()));
                } catch (IOException e10) {
                    throw new CRLException("cannot read encoding: " + e10.getMessage());
                }
            } else {
                arrayList.add((X509CRLHolder) next);
            }
        }
        return arrayList;
    }
}
