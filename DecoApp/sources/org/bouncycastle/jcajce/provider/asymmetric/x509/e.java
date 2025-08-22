package org.bouncycastle.jcajce.provider.asymmetric.x509;

import java.io.BufferedOutputStream;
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
import java.util.List;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.x509.d1;
import org.bouncycastle.asn1.x509.i0;
import org.bouncycastle.asn1.x509.j1;
import org.bouncycastle.asn1.x509.k;
import org.bouncycastle.asn1.x509.l;
import org.bouncycastle.asn1.x509.o;
import org.bouncycastle.asn1.x509.p;
import org.bouncycastle.asn1.x509.z;
import org.bouncycastle.asn1.y;
import org.bouncycastle.jcajce.CompositePublicKey;
import org.bouncycastle.jcajce.io.f;
import org.bouncycastle.jcajce.util.d;
import org.bouncycastle.util.Strings;

abstract class e extends X509CRL {

    /* renamed from: a  reason: collision with root package name */
    protected d f99108a;

    /* renamed from: b  reason: collision with root package name */
    protected p f99109b;

    /* renamed from: c  reason: collision with root package name */
    protected String f99110c;

    /* renamed from: d  reason: collision with root package name */
    protected byte[] f99111d;

    /* renamed from: e  reason: collision with root package name */
    protected boolean f99112e;

    class a implements c {
        a() {
        }

        public Signature a(String str) throws NoSuchAlgorithmException, NoSuchProviderException {
            try {
                return e.this.f99108a.a(str);
            } catch (Exception unused) {
                return Signature.getInstance(str);
            }
        }
    }

    class b implements c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f99114a;

        b(String str) {
            this.f99114a = str;
        }

        public Signature a(String str) throws NoSuchAlgorithmException, NoSuchProviderException {
            String str2 = this.f99114a;
            return str2 != null ? Signature.getInstance(str, str2) : Signature.getInstance(str);
        }
    }

    class c implements c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Provider f99116a;

        c(Provider provider) {
            this.f99116a = provider;
        }

        public Signature a(String str) throws NoSuchAlgorithmException, NoSuchProviderException {
            return this.f99116a != null ? Signature.getInstance(e.this.getSigAlgName(), this.f99116a) : Signature.getInstance(e.this.getSigAlgName());
        }
    }

    e(d dVar, p pVar, String str, byte[] bArr, boolean z10) {
        this.f99108a = dVar;
        this.f99109b = pVar;
        this.f99110c = str;
        this.f99111d = bArr;
        this.f99112e = z10;
    }

    private void c(PublicKey publicKey, Signature signature, h hVar, byte[] bArr) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CRLException {
        if (hVar != null) {
            g.g(signature, hVar);
        }
        signature.initVerify(publicKey);
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(f.b(signature), 512);
            this.f99109b.X().E(bufferedOutputStream, j.f96487a);
            bufferedOutputStream.close();
            if (!signature.verify(bArr)) {
                throw new SignatureException("CRL does not verify with supplied public key.");
            }
        } catch (IOException e10) {
            throw new CRLException(e10.toString());
        }
    }

    private void e(PublicKey publicKey, c cVar) throws CRLException, NoSuchAlgorithmException, InvalidKeyException, SignatureException, NoSuchProviderException {
        SignatureException e10;
        if (this.f99109b.W().equals(this.f99109b.X().W())) {
            int i10 = 0;
            if ((publicKey instanceof CompositePublicKey) && g.d(this.f99109b.W())) {
                List<PublicKey> publicKeys = ((CompositePublicKey) publicKey).getPublicKeys();
                f0 a02 = f0.a0(this.f99109b.W().Q());
                f0 a03 = f0.a0(u1.j0(this.f99109b.V()).Z());
                boolean z10 = false;
                while (i10 != publicKeys.size()) {
                    if (publicKeys.get(i10) != null) {
                        org.bouncycastle.asn1.x509.b K = org.bouncycastle.asn1.x509.b.K(a02.c0(i10));
                        try {
                            c(publicKeys.get(i10), cVar.a(g.c(K)), K.Q(), u1.j0(a03.c0(i10)).Z());
                            e = null;
                            z10 = true;
                        } catch (SignatureException e11) {
                            e = e11;
                        }
                        if (e != null) {
                            throw e;
                        }
                    }
                    i10++;
                }
                if (!z10) {
                    throw new InvalidKeyException("no matching key found");
                }
            } else if (g.d(this.f99109b.W())) {
                f0 a04 = f0.a0(this.f99109b.W().Q());
                f0 a05 = f0.a0(u1.j0(this.f99109b.V()).Z());
                boolean z11 = false;
                while (i10 != a05.size()) {
                    org.bouncycastle.asn1.x509.b K2 = org.bouncycastle.asn1.x509.b.K(a04.c0(i10));
                    try {
                        c(publicKey, cVar.a(g.c(K2)), K2.Q(), u1.j0(a05.c0(i10)).Z());
                        e10 = null;
                        z11 = true;
                    } catch (InvalidKeyException | NoSuchAlgorithmException unused) {
                        e10 = null;
                    } catch (SignatureException e12) {
                        e10 = e12;
                    }
                    if (e10 == null) {
                        i10++;
                    } else {
                        throw e10;
                    }
                }
                if (!z11) {
                    throw new InvalidKeyException("no matching key found");
                }
            } else {
                Signature a10 = cVar.a(getSigAlgName());
                byte[] bArr = this.f99111d;
                if (bArr == null) {
                    c(publicKey, a10, (h) null, getSignature());
                    return;
                }
                try {
                    c(publicKey, a10, c0.V(bArr), getSignature());
                } catch (IOException e13) {
                    throw new SignatureException("cannot decode signature parameters: " + e13.getMessage());
                }
            }
        } else {
            throw new CRLException("Signature algorithm on CertificateList does not match TBSCertList.");
        }
    }

    private Set f(boolean z10) {
        z J;
        if (getVersion() != 2 || (J = this.f99109b.X().J()) == null) {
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

    protected static byte[] h(p pVar, String str) {
        org.bouncycastle.asn1.z i10 = i(pVar, str);
        if (i10 != null) {
            return i10.b0();
        }
        return null;
    }

    protected static org.bouncycastle.asn1.z i(p pVar, String str) {
        org.bouncycastle.asn1.x509.y L;
        z J = pVar.X().J();
        if (J == null || (L = J.L(new y(str))) == null) {
            return null;
        }
        return L.Q();
    }

    private Set j() {
        org.bouncycastle.asn1.x509.y L;
        HashSet hashSet = new HashSet();
        Enumeration S = this.f99109b.S();
        org.bouncycastle.asn1.x500.d dVar = null;
        while (S.hasMoreElements()) {
            d1.b bVar = (d1.b) S.nextElement();
            hashSet.add(new d(bVar, this.f99112e, dVar));
            if (this.f99112e && bVar.S() && (L = bVar.J().L(org.bouncycastle.asn1.x509.y.f97639q)) != null) {
                dVar = org.bouncycastle.asn1.x500.d.L(org.bouncycastle.asn1.x509.c0.L(L.T()).S()[0].Q());
            }
        }
        return hashSet;
    }

    public Set getCriticalExtensionOIDs() {
        return f(true);
    }

    public byte[] getExtensionValue(String str) {
        org.bouncycastle.asn1.z i10 = i(this.f99109b, str);
        if (i10 == null) {
            return null;
        }
        try {
            return i10.getEncoded();
        } catch (Exception e10) {
            throw new IllegalStateException("error parsing " + e10.toString());
        }
    }

    public Principal getIssuerDN() {
        return new org.bouncycastle.jce.j(org.bouncycastle.asn1.x500.d.L(this.f99109b.L().o()));
    }

    public X500Principal getIssuerX500Principal() {
        try {
            return new X500Principal(this.f99109b.L().getEncoded());
        } catch (IOException unused) {
            throw new IllegalStateException("can't encode issuer DN");
        }
    }

    public Date getNextUpdate() {
        j1 Q = this.f99109b.Q();
        if (Q == null) {
            return null;
        }
        return Q.J();
    }

    public Set getNonCriticalExtensionOIDs() {
        return f(false);
    }

    public X509CRLEntry getRevokedCertificate(BigInteger bigInteger) {
        org.bouncycastle.asn1.x509.y L;
        Enumeration S = this.f99109b.S();
        org.bouncycastle.asn1.x500.d dVar = null;
        while (S.hasMoreElements()) {
            d1.b bVar = (d1.b) S.nextElement();
            if (bVar.Q().f0(bigInteger)) {
                return new d(bVar, this.f99112e, dVar);
            }
            if (this.f99112e && bVar.S() && (L = bVar.J().L(org.bouncycastle.asn1.x509.y.f97639q)) != null) {
                dVar = org.bouncycastle.asn1.x500.d.L(org.bouncycastle.asn1.x509.c0.L(L.T()).S()[0].Q());
            }
        }
        return null;
    }

    public Set getRevokedCertificates() {
        Set j10 = j();
        if (!j10.isEmpty()) {
            return Collections.unmodifiableSet(j10);
        }
        return null;
    }

    public String getSigAlgName() {
        return this.f99110c;
    }

    public String getSigAlgOID() {
        return this.f99109b.W().J().d0();
    }

    public byte[] getSigAlgParams() {
        return org.bouncycastle.util.a.p(this.f99111d);
    }

    public byte[] getSignature() {
        return this.f99109b.V().d0();
    }

    public byte[] getTBSCertList() throws CRLException {
        try {
            return this.f99109b.X().G(j.f96487a);
        } catch (IOException e10) {
            throw new CRLException(e10.toString());
        }
    }

    public Date getThisUpdate() {
        return this.f99109b.Y().J();
    }

    public int getVersion() {
        return this.f99109b.Z();
    }

    public boolean hasUnsupportedCriticalExtension() {
        Set criticalExtensionOIDs = getCriticalExtensionOIDs();
        if (criticalExtensionOIDs == null) {
            return false;
        }
        criticalExtensionOIDs.remove(org.bouncycastle.asn1.x509.y.f97638p.d0());
        criticalExtensionOIDs.remove(org.bouncycastle.asn1.x509.y.f97637o.d0());
        return !criticalExtensionOIDs.isEmpty();
    }

    public boolean isRevoked(Certificate certificate) {
        org.bouncycastle.asn1.x500.d dVar;
        org.bouncycastle.asn1.x509.y L;
        if (certificate.getType().equals("X.509")) {
            Enumeration S = this.f99109b.S();
            org.bouncycastle.asn1.x500.d L2 = this.f99109b.L();
            if (S.hasMoreElements()) {
                X509Certificate x509Certificate = (X509Certificate) certificate;
                BigInteger serialNumber = x509Certificate.getSerialNumber();
                while (S.hasMoreElements()) {
                    d1.b K = d1.b.K(S.nextElement());
                    if (this.f99112e && K.S() && (L = K.J().L(org.bouncycastle.asn1.x509.y.f97639q)) != null) {
                        L2 = org.bouncycastle.asn1.x500.d.L(org.bouncycastle.asn1.x509.c0.L(L.T()).S()[0].Q());
                    }
                    if (K.Q().f0(serialNumber)) {
                        if (certificate instanceof X509Certificate) {
                            dVar = org.bouncycastle.asn1.x500.d.L(x509Certificate.getIssuerX500Principal().getEncoded());
                        } else {
                            try {
                                dVar = o.K(certificate.getEncoded()).Q();
                            } catch (CertificateEncodingException e10) {
                                throw new IllegalArgumentException("Cannot process certificate: " + e10.getMessage());
                            }
                        }
                        return L2.equals(dVar);
                    }
                }
            }
            return false;
        }
        throw new IllegalArgumentException("X.509 CRL used with non X.509 Cert");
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
        g.f(getSignature(), stringBuffer, e10);
        z J = this.f99109b.X().J();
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
                            c10 = org.bouncycastle.asn1.util.a.c(sVar2.r());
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
        e(publicKey, new a());
    }

    public void verify(PublicKey publicKey, String str) throws CRLException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException {
        e(publicKey, new b(str));
    }

    public void verify(PublicKey publicKey, Provider provider) throws CRLException, NoSuchAlgorithmException, InvalidKeyException, SignatureException {
        try {
            e(publicKey, new c(provider));
        } catch (NoSuchProviderException e10) {
            throw new NoSuchAlgorithmException("provider issue: " + e10.getMessage());
        }
    }
}
