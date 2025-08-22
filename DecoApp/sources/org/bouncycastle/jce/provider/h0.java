package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Principal;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CRLException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509CRL;
import java.security.cert.X509CRLEntry;
import java.security.cert.X509Certificate;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.util.a;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.x509.c0;
import org.bouncycastle.asn1.x509.d1;
import org.bouncycastle.asn1.x509.i0;
import org.bouncycastle.asn1.x509.k;
import org.bouncycastle.asn1.x509.l;
import org.bouncycastle.asn1.x509.o;
import org.bouncycastle.asn1.x509.p;
import org.bouncycastle.asn1.x509.z;
import org.bouncycastle.asn1.y;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.encoders.h;

public class h0 extends X509CRL {

    /* renamed from: a  reason: collision with root package name */
    private p f99708a;

    /* renamed from: b  reason: collision with root package name */
    private String f99709b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f99710c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f99711d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f99712e = false;

    /* renamed from: f  reason: collision with root package name */
    private int f99713f;

    public h0(p pVar) throws CRLException {
        this.f99708a = pVar;
        try {
            this.f99709b = m0.b(pVar.W());
            if (pVar.W().Q() != null) {
                this.f99710c = pVar.W().Q().o().G(j.f96487a);
            } else {
                this.f99710c = null;
            }
            this.f99711d = f(this);
        } catch (Exception e10) {
            throw new CRLException("CRL contents invalid: " + e10);
        }
    }

    private void c(PublicKey publicKey, Signature signature) throws CRLException, NoSuchAlgorithmException, InvalidKeyException, SignatureException {
        if (this.f99708a.W().equals(this.f99708a.X().W())) {
            signature.initVerify(publicKey);
            signature.update(getTBSCertList());
            if (!signature.verify(getSignature())) {
                throw new SignatureException("CRL does not verify with supplied public key.");
            }
            return;
        }
        throw new CRLException("Signature algorithm on CertificateList does not match TBSCertList.");
    }

    private Set e(boolean z10) {
        z J;
        if (getVersion() != 2 || (J = this.f99708a.X().J()) == null) {
            return null;
        }
        HashSet hashSet = new HashSet();
        Enumeration a02 = J.a0();
        while (a02.hasMoreElements()) {
            y yVar = (y) a02.nextElement();
            if (z10 == J.L(yVar).V()) {
                hashSet.add(yVar.d0());
            }
        }
        return hashSet;
    }

    public static boolean f(X509CRL x509crl) throws CRLException {
        try {
            byte[] extensionValue = x509crl.getExtensionValue(org.bouncycastle.asn1.x509.y.f97638p.d0());
            return extensionValue != null && i0.Q(org.bouncycastle.asn1.z.Z(extensionValue).b0()).V();
        } catch (Exception e10) {
            throw new ExtCRLException("Exception reading IssuingDistributionPoint", e10);
        }
    }

    private Set h() {
        org.bouncycastle.asn1.x509.y L;
        HashSet hashSet = new HashSet();
        Enumeration S = this.f99708a.S();
        d dVar = null;
        while (S.hasMoreElements()) {
            d1.b bVar = (d1.b) S.nextElement();
            hashSet.add(new g0(bVar, this.f99711d, dVar));
            if (this.f99711d && bVar.S() && (L = bVar.J().L(org.bouncycastle.asn1.x509.y.f97639q)) != null) {
                dVar = d.L(c0.L(L.T()).S()[0].Q());
            }
        }
        return hashSet;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof X509CRL)) {
            return false;
        }
        if (!(obj instanceof h0)) {
            return super.equals(obj);
        }
        h0 h0Var = (h0) obj;
        if (!this.f99712e || !h0Var.f99712e || h0Var.f99713f == this.f99713f) {
            return this.f99708a.equals(h0Var.f99708a);
        }
        return false;
    }

    public Set getCriticalExtensionOIDs() {
        return e(true);
    }

    public byte[] getEncoded() throws CRLException {
        try {
            return this.f99708a.G(j.f96487a);
        } catch (IOException e10) {
            throw new CRLException(e10.toString());
        }
    }

    public byte[] getExtensionValue(String str) {
        org.bouncycastle.asn1.x509.y L;
        z J = this.f99708a.X().J();
        if (J == null || (L = J.L(new y(str))) == null) {
            return null;
        }
        try {
            return L.Q().getEncoded();
        } catch (Exception e10) {
            throw new IllegalStateException("error parsing " + e10.toString());
        }
    }

    public Principal getIssuerDN() {
        return new org.bouncycastle.jce.j(d.L(this.f99708a.L().o()));
    }

    public X500Principal getIssuerX500Principal() {
        try {
            return new X500Principal(this.f99708a.L().getEncoded());
        } catch (IOException unused) {
            throw new IllegalStateException("can't encode issuer DN");
        }
    }

    public Date getNextUpdate() {
        if (this.f99708a.Q() != null) {
            return this.f99708a.Q().J();
        }
        return null;
    }

    public Set getNonCriticalExtensionOIDs() {
        return e(false);
    }

    public X509CRLEntry getRevokedCertificate(BigInteger bigInteger) {
        org.bouncycastle.asn1.x509.y L;
        Enumeration S = this.f99708a.S();
        d dVar = null;
        while (S.hasMoreElements()) {
            d1.b bVar = (d1.b) S.nextElement();
            if (bVar.Q().f0(bigInteger)) {
                return new g0(bVar, this.f99711d, dVar);
            }
            if (this.f99711d && bVar.S() && (L = bVar.J().L(org.bouncycastle.asn1.x509.y.f97639q)) != null) {
                dVar = d.L(c0.L(L.T()).S()[0].Q());
            }
        }
        return null;
    }

    public Set getRevokedCertificates() {
        Set h10 = h();
        if (!h10.isEmpty()) {
            return Collections.unmodifiableSet(h10);
        }
        return null;
    }

    public String getSigAlgName() {
        return this.f99709b;
    }

    public String getSigAlgOID() {
        return this.f99708a.W().J().d0();
    }

    public byte[] getSigAlgParams() {
        byte[] bArr = this.f99710c;
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    public byte[] getSignature() {
        return this.f99708a.V().d0();
    }

    public byte[] getTBSCertList() throws CRLException {
        try {
            return this.f99708a.X().G(j.f96487a);
        } catch (IOException e10) {
            throw new CRLException(e10.toString());
        }
    }

    public Date getThisUpdate() {
        return this.f99708a.Y().J();
    }

    public int getVersion() {
        return this.f99708a.Z();
    }

    public boolean hasUnsupportedCriticalExtension() {
        Set criticalExtensionOIDs = getCriticalExtensionOIDs();
        if (criticalExtensionOIDs == null) {
            return false;
        }
        criticalExtensionOIDs.remove(b0.f99642e);
        criticalExtensionOIDs.remove(b0.f99644g);
        return !criticalExtensionOIDs.isEmpty();
    }

    public int hashCode() {
        if (!this.f99712e) {
            this.f99712e = true;
            this.f99713f = super.hashCode();
        }
        return this.f99713f;
    }

    public boolean isRevoked(Certificate certificate) {
        d dVar;
        org.bouncycastle.asn1.x509.y L;
        if (certificate.getType().equals("X.509")) {
            Enumeration S = this.f99708a.S();
            d L2 = this.f99708a.L();
            if (S != null) {
                X509Certificate x509Certificate = (X509Certificate) certificate;
                BigInteger serialNumber = x509Certificate.getSerialNumber();
                while (S.hasMoreElements()) {
                    d1.b K = d1.b.K(S.nextElement());
                    if (this.f99711d && K.S() && (L = K.J().L(org.bouncycastle.asn1.x509.y.f97639q)) != null) {
                        L2 = d.L(c0.L(L.T()).S()[0].Q());
                    }
                    if (K.Q().f0(serialNumber)) {
                        if (certificate instanceof X509Certificate) {
                            dVar = d.L(x509Certificate.getIssuerX500Principal().getEncoded());
                        } else {
                            try {
                                dVar = o.K(certificate.getEncoded()).Q();
                            } catch (CertificateEncodingException unused) {
                                throw new RuntimeException("Cannot process certificate");
                            }
                        }
                        return L2.equals(dVar);
                    }
                }
            }
            return false;
        }
        throw new RuntimeException("X.509 CRL used with non X.509 Cert");
    }

    public String toString() {
        String str;
        String c10;
        Object L;
        StringBuffer stringBuffer = new StringBuffer();
        String e10 = Strings.e();
        stringBuffer.append("              Version: ");
        stringBuffer.append(getVersion());
        stringBuffer.append(e10);
        stringBuffer.append("             IssuerDN: ");
        stringBuffer.append(getIssuerDN());
        stringBuffer.append(e10);
        stringBuffer.append("          This update: ");
        stringBuffer.append(getThisUpdate());
        stringBuffer.append(e10);
        stringBuffer.append("          Next update: ");
        stringBuffer.append(getNextUpdate());
        stringBuffer.append(e10);
        stringBuffer.append("  Signature Algorithm: ");
        stringBuffer.append(getSigAlgName());
        stringBuffer.append(e10);
        byte[] signature = getSignature();
        stringBuffer.append("            Signature: ");
        stringBuffer.append(new String(h.i(signature, 0, 20)));
        stringBuffer.append(e10);
        int i10 = 20;
        while (i10 < signature.length) {
            int length = signature.length - 20;
            stringBuffer.append("                       ");
            stringBuffer.append(i10 < length ? new String(h.i(signature, i10, 20)) : new String(h.i(signature, i10, signature.length - i10)));
            stringBuffer.append(e10);
            i10 += 20;
        }
        z J = this.f99708a.X().J();
        if (J != null) {
            Enumeration a02 = J.a0();
            if (a02.hasMoreElements()) {
                str = "           Extensions: ";
                stringBuffer.append(str);
                stringBuffer.append(e10);
            }
            while (true) {
                if (a02.hasMoreElements()) {
                    y yVar = (y) a02.nextElement();
                    org.bouncycastle.asn1.x509.y L2 = J.L(yVar);
                    if (L2.Q() == null) {
                        break;
                    }
                    s sVar = new s(L2.Q().b0());
                    stringBuffer.append("                       critical(");
                    stringBuffer.append(L2.V());
                    stringBuffer.append(") ");
                    s sVar2 = new s(L2.Q().b0());
                    stringBuffer.append("                       critical(");
                    stringBuffer.append(L2.V());
                    stringBuffer.append(") ");
                    try {
                    } catch (Exception unused) {
                        stringBuffer.append(yVar.d0());
                        stringBuffer.append(" value = ");
                        str = "*****";
                    }
                    if (yVar.T(org.bouncycastle.asn1.x509.y.f97633k)) {
                        L = new l(t.Z(sVar2.r()).b0());
                    } else {
                        if (yVar.T(org.bouncycastle.asn1.x509.y.f97637o)) {
                            c10 = "Base CRL: " + new l(t.Z(sVar2.r()).b0());
                        } else if (yVar.T(org.bouncycastle.asn1.x509.y.f97638p)) {
                            L = i0.Q(sVar2.r());
                        } else if (yVar.T(org.bouncycastle.asn1.x509.y.f97641s)) {
                            L = k.L(sVar2.r());
                        } else if (yVar.T(org.bouncycastle.asn1.x509.y.f97647y)) {
                            L = k.L(sVar2.r());
                        } else {
                            stringBuffer.append(yVar.d0());
                            stringBuffer.append(" value = ");
                            c10 = a.c(sVar2.r());
                        }
                        stringBuffer.append(c10);
                        stringBuffer.append(e10);
                    }
                    stringBuffer.append(L);
                    stringBuffer.append(e10);
                }
                break;
            }
        }
        Set<Object> revokedCertificates = getRevokedCertificates();
        if (revokedCertificates != null) {
            for (Object append : revokedCertificates) {
                stringBuffer.append(append);
                stringBuffer.append(e10);
            }
        }
        return stringBuffer.toString();
    }

    public void verify(PublicKey publicKey) throws CRLException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException {
        Signature signature;
        try {
            signature = Signature.getInstance(getSigAlgName(), BouncyCastleProvider.PROVIDER_NAME);
        } catch (Exception unused) {
            signature = Signature.getInstance(getSigAlgName());
        }
        c(publicKey, signature);
    }

    public void verify(PublicKey publicKey, String str) throws CRLException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException {
        c(publicKey, str != null ? Signature.getInstance(getSigAlgName(), str) : Signature.getInstance(getSigAlgName()));
    }

    public void verify(PublicKey publicKey, Provider provider) throws CRLException, NoSuchAlgorithmException, InvalidKeyException, SignatureException {
        c(publicKey, provider != null ? Signature.getInstance(getSigAlgName(), provider) : Signature.getInstance(getSigAlgName()));
    }
}
