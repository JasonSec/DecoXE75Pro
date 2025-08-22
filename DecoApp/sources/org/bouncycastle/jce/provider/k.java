package org.bouncycastle.jce.provider;

import java.security.InvalidAlgorithmParameterException;
import java.security.cert.CRL;
import java.security.cert.CRLSelector;
import java.security.cert.CertSelector;
import java.security.cert.CertStore;
import java.security.cert.CertStoreException;
import java.security.cert.CertStoreParameters;
import java.security.cert.CertStoreSpi;
import java.security.cert.Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import org.bouncycastle.jce.d;

public class k extends CertStoreSpi {

    /* renamed from: a  reason: collision with root package name */
    private d f99722a;

    public k(CertStoreParameters certStoreParameters) throws InvalidAlgorithmParameterException {
        super(certStoreParameters);
        if (certStoreParameters instanceof d) {
            this.f99722a = (d) certStoreParameters;
            return;
        }
        throw new InvalidAlgorithmParameterException("org.bouncycastle.jce.provider.MultiCertStoreSpi: parameter must be a MultiCertStoreParameters object\n" + certStoreParameters.toString());
    }

    public Collection engineGetCRLs(CRLSelector cRLSelector) throws CertStoreException {
        boolean b10 = this.f99722a.b();
        List arrayList = b10 ? new ArrayList() : Collections.EMPTY_LIST;
        for (CertStore cRLs : this.f99722a.a()) {
            Collection<? extends CRL> cRLs2 = cRLs.getCRLs(cRLSelector);
            if (b10) {
                arrayList.addAll(cRLs2);
            } else if (!cRLs2.isEmpty()) {
                return cRLs2;
            }
        }
        return arrayList;
    }

    public Collection engineGetCertificates(CertSelector certSelector) throws CertStoreException {
        boolean b10 = this.f99722a.b();
        List arrayList = b10 ? new ArrayList() : Collections.EMPTY_LIST;
        for (CertStore certificates : this.f99722a.a()) {
            Collection<? extends Certificate> certificates2 = certificates.getCertificates(certSelector);
            if (b10) {
                arrayList.addAll(certificates2);
            } else if (!certificates2.isEmpty()) {
                return certificates2;
            }
        }
        return arrayList;
    }
}
