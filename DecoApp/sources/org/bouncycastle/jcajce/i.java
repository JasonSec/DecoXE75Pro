package org.bouncycastle.jcajce;

import java.io.IOException;
import java.security.cert.CertSelector;
import java.security.cert.CertStore;
import java.security.cert.CertStoreException;
import java.security.cert.Certificate;
import java.security.cert.X509CertSelector;
import java.util.Collection;
import org.bouncycastle.util.q;

public class i<T extends Certificate> implements q<T> {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final CertSelector f22286a;

    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final CertSelector f22287a;

        public b(CertSelector certSelector) {
            this.f22287a = (CertSelector) certSelector.clone();
        }

        public i<? extends Certificate> a() {
            return new i<>(this.f22287a);
        }
    }

    private static class c extends X509CertSelector {

        /* renamed from: a  reason: collision with root package name */
        private final i f22288a;

        c(i iVar) {
            this.f22288a = iVar;
            if (iVar.f22286a instanceof X509CertSelector) {
                X509CertSelector x509CertSelector = (X509CertSelector) iVar.f22286a;
                setAuthorityKeyIdentifier(x509CertSelector.getAuthorityKeyIdentifier());
                setBasicConstraints(x509CertSelector.getBasicConstraints());
                setCertificate(x509CertSelector.getCertificate());
                setCertificateValid(x509CertSelector.getCertificateValid());
                setKeyUsage(x509CertSelector.getKeyUsage());
                setMatchAllSubjectAltNames(x509CertSelector.getMatchAllSubjectAltNames());
                setPrivateKeyValid(x509CertSelector.getPrivateKeyValid());
                setSerialNumber(x509CertSelector.getSerialNumber());
                setSubjectKeyIdentifier(x509CertSelector.getSubjectKeyIdentifier());
                setSubjectPublicKey(x509CertSelector.getSubjectPublicKey());
                try {
                    setExtendedKeyUsage(x509CertSelector.getExtendedKeyUsage());
                    setIssuer(x509CertSelector.getIssuerAsBytes());
                    setNameConstraints(x509CertSelector.getNameConstraints());
                    setPathToNames(x509CertSelector.getPathToNames());
                    setPolicy(x509CertSelector.getPolicy());
                    setSubject(x509CertSelector.getSubjectAsBytes());
                    setSubjectAlternativeNames(x509CertSelector.getSubjectAlternativeNames());
                    setSubjectPublicKeyAlgID(x509CertSelector.getSubjectPublicKeyAlgID());
                } catch (IOException e10) {
                    throw new IllegalStateException("base selector invalid: " + e10.getMessage(), e10);
                }
            }
        }

        public boolean match(Certificate certificate) {
            i iVar = this.f22288a;
            return iVar == null ? certificate != null : iVar.h8(certificate);
        }
    }

    private i(CertSelector certSelector) {
        this.f22286a = certSelector;
    }

    public static Collection<? extends Certificate> d(i iVar, CertStore certStore) throws CertStoreException {
        return certStore.getCertificates(new c(iVar));
    }

    public Certificate b() {
        CertSelector certSelector = this.f22286a;
        if (certSelector instanceof X509CertSelector) {
            return ((X509CertSelector) certSelector).getCertificate();
        }
        return null;
    }

    public Object clone() {
        return new i(this.f22286a);
    }

    /* renamed from: match */
    public boolean h8(Certificate certificate) {
        return this.f22286a.match(certificate);
    }
}
