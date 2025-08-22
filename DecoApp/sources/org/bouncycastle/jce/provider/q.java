package org.bouncycastle.jce.provider;

import java.security.cert.CertStore;
import java.security.cert.CertStoreException;
import java.security.cert.X509CRL;
import java.security.cert.X509Certificate;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.bouncycastle.jcajce.e;
import org.bouncycastle.util.StoreException;
import org.bouncycastle.util.s;

abstract class q {
    q() {
    }

    static Set a(e eVar, Date date, List list, List list2) throws AnnotatedException {
        X509Certificate d10;
        HashSet hashSet = new HashSet();
        try {
            b(hashSet, eVar, list2);
            b(hashSet, eVar, list);
            HashSet hashSet2 = new HashSet();
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                X509CRL x509crl = (X509CRL) it2.next();
                Date nextUpdate = x509crl.getNextUpdate();
                if ((nextUpdate == null || nextUpdate.after(date)) && ((d10 = eVar.d()) == null || x509crl.getThisUpdate().before(d10.getNotAfter()))) {
                    hashSet2.add(x509crl);
                }
            }
            return hashSet2;
        } catch (AnnotatedException e10) {
            throw new AnnotatedException("Exception obtaining complete CRLs.", e10);
        }
    }

    private static void b(HashSet hashSet, e eVar, List list) throws AnnotatedException {
        AnnotatedException annotatedException;
        AnnotatedException annotatedException2 = null;
        boolean z10 = false;
        for (Object next : list) {
            if (next instanceof s) {
                try {
                    hashSet.addAll(((s) next).b(eVar));
                } catch (StoreException e10) {
                    annotatedException = new AnnotatedException("Exception searching in X.509 CRL store.", e10);
                    annotatedException2 = annotatedException;
                }
            } else {
                try {
                    hashSet.addAll(e.b(eVar, (CertStore) next));
                } catch (CertStoreException e11) {
                    annotatedException = new AnnotatedException("Exception searching in X.509 CRL store.", e11);
                }
            }
            z10 = true;
        }
        if (!z10 && annotatedException2 != null) {
            throw annotatedException2;
        }
    }
}
