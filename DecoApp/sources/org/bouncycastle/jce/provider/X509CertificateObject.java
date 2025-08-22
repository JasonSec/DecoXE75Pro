package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Principal;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Security;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.k0;
import org.bouncycastle.asn1.misc.c;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.x500.style.e;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.asn1.x509.j;
import org.bouncycastle.asn1.x509.o;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.jcajce.provider.asymmetric.util.m;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.a;
import to.g;

public class X509CertificateObject extends X509Certificate implements g {
    private g attrCarrier = new m();
    private j basicConstraints;

    /* renamed from: c  reason: collision with root package name */
    private o f99609c;
    private int hashValue;
    private boolean hashValueSet;
    private boolean[] keyUsage;

    public X509CertificateObject(o oVar) throws CertificateParsingException {
        this.f99609c = oVar;
        try {
            byte[] extensionBytes = getExtensionBytes("2.5.29.19");
            if (extensionBytes != null) {
                this.basicConstraints = j.K(c0.V(extensionBytes));
            }
            try {
                byte[] extensionBytes2 = getExtensionBytes("2.5.29.15");
                if (extensionBytes2 != null) {
                    u1 j02 = u1.j0(c0.V(extensionBytes2));
                    byte[] Z = j02.Z();
                    int length = (Z.length * 8) - j02.i();
                    int i10 = 9;
                    if (length >= 9) {
                        i10 = length;
                    }
                    this.keyUsage = new boolean[i10];
                    for (int i11 = 0; i11 != length; i11++) {
                        this.keyUsage[i11] = (Z[i11 / 8] & (128 >>> (i11 % 8))) != 0;
                    }
                    return;
                }
                this.keyUsage = null;
            } catch (Exception e10) {
                throw new CertificateParsingException("cannot construct KeyUsage: " + e10);
            }
        } catch (Exception e11) {
            throw new CertificateParsingException("cannot construct BasicConstraints: " + e11);
        }
    }

    private int calculateHashCode() {
        try {
            byte[] encoded = getEncoded();
            int i10 = 0;
            for (int i11 = 1; i11 < encoded.length; i11++) {
                i10 += encoded[i11] * i11;
            }
            return i10;
        } catch (CertificateEncodingException unused) {
            return 0;
        }
    }

    private void checkSignature(PublicKey publicKey, Signature signature) throws CertificateException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        if (isAlgIdEqual(this.f99609c.V(), this.f99609c.Z().W())) {
            m0.c(signature, this.f99609c.V().Q());
            signature.initVerify(publicKey);
            signature.update(getTBSCertificate());
            if (!signature.verify(getSignature())) {
                throw new SignatureException("certificate does not verify with supplied key");
            }
            return;
        }
        throw new CertificateException("signature algorithm in TBS cert not same as outer cert");
    }

    private static Collection getAlternativeNames(byte[] bArr) throws CertificateParsingException {
        String string;
        if (bArr == null) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            Enumeration d02 = f0.a0(bArr).d0();
            while (d02.hasMoreElements()) {
                b0 K = b0.K(d02.nextElement());
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(org.bouncycastle.util.j.g(K.n()));
                switch (K.n()) {
                    case 0:
                    case 3:
                    case 5:
                        arrayList2.add(K.getEncoded());
                        break;
                    case 1:
                    case 2:
                    case 6:
                        string = ((k0) K.Q()).getString();
                        break;
                    case 4:
                        string = d.S(e.V, K.Q()).toString();
                        break;
                    case 7:
                        try {
                            string = InetAddress.getByAddress(z.Z(K.Q()).b0()).getHostAddress();
                            break;
                        } catch (UnknownHostException unused) {
                            break;
                        }
                    case 8:
                        string = y.e0(K.Q()).d0();
                        break;
                    default:
                        throw new IOException("Bad tag number: " + K.n());
                }
                arrayList2.add(string);
                arrayList.add(Collections.unmodifiableList(arrayList2));
            }
            if (arrayList.size() == 0) {
                return null;
            }
            return Collections.unmodifiableCollection(arrayList);
        } catch (Exception e10) {
            throw new CertificateParsingException(e10.getMessage());
        }
    }

    private byte[] getExtensionBytes(String str) {
        org.bouncycastle.asn1.x509.y L;
        org.bouncycastle.asn1.x509.z K = this.f99609c.Z().K();
        if (K == null || (L = K.L(new y(str))) == null) {
            return null;
        }
        return L.Q().b0();
    }

    private boolean isAlgIdEqual(b bVar, b bVar2) {
        if (!bVar.J().T(bVar2.J())) {
            return false;
        }
        return bVar.Q() == null ? bVar2.Q() == null || bVar2.Q().equals(d2.f96091b) : bVar2.Q() == null ? bVar.Q() == null || bVar.Q().equals(d2.f96091b) : bVar.Q().equals(bVar2.Q());
    }

    public void checkValidity() throws CertificateExpiredException, CertificateNotYetValidException {
        checkValidity(new Date());
    }

    public void checkValidity(Date date) throws CertificateExpiredException, CertificateNotYetValidException {
        if (date.getTime() > getNotAfter().getTime()) {
            throw new CertificateExpiredException("certificate expired on " + this.f99609c.J().Q());
        } else if (date.getTime() < getNotBefore().getTime()) {
            throw new CertificateNotYetValidException("certificate not valid till " + this.f99609c.W().Q());
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Certificate)) {
            return false;
        }
        try {
            return a.g(getEncoded(), ((Certificate) obj).getEncoded());
        } catch (CertificateEncodingException unused) {
            return false;
        }
    }

    public h getBagAttribute(y yVar) {
        return this.attrCarrier.getBagAttribute(yVar);
    }

    public Enumeration getBagAttributeKeys() {
        return this.attrCarrier.getBagAttributeKeys();
    }

    public int getBasicConstraints() {
        j jVar = this.basicConstraints;
        if (jVar == null || !jVar.S()) {
            return -1;
        }
        if (this.basicConstraints.Q() == null) {
            return Integer.MAX_VALUE;
        }
        return this.basicConstraints.Q().intValue();
    }

    public Set getCriticalExtensionOIDs() {
        if (getVersion() != 3) {
            return null;
        }
        HashSet hashSet = new HashSet();
        org.bouncycastle.asn1.x509.z K = this.f99609c.Z().K();
        if (K == null) {
            return null;
        }
        Enumeration a02 = K.a0();
        while (a02.hasMoreElements()) {
            y yVar = (y) a02.nextElement();
            if (K.L(yVar).V()) {
                hashSet.add(yVar.d0());
            }
        }
        return hashSet;
    }

    public byte[] getEncoded() throws CertificateEncodingException {
        try {
            return this.f99609c.G(org.bouncycastle.asn1.j.f96487a);
        } catch (IOException e10) {
            throw new CertificateEncodingException(e10.toString());
        }
    }

    public List getExtendedKeyUsage() throws CertificateParsingException {
        byte[] extensionBytes = getExtensionBytes("2.5.29.37");
        if (extensionBytes == null) {
            return null;
        }
        try {
            f0 f0Var = (f0) new s(extensionBytes).r();
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 != f0Var.size(); i10++) {
                arrayList.add(((y) f0Var.c0(i10)).d0());
            }
            return Collections.unmodifiableList(arrayList);
        } catch (Exception unused) {
            throw new CertificateParsingException("error processing extended key usage extension");
        }
    }

    public byte[] getExtensionValue(String str) {
        org.bouncycastle.asn1.x509.y L;
        org.bouncycastle.asn1.x509.z K = this.f99609c.Z().K();
        if (K == null || (L = K.L(new y(str))) == null) {
            return null;
        }
        try {
            return L.Q().getEncoded();
        } catch (Exception e10) {
            throw new IllegalStateException("error parsing " + e10.toString());
        }
    }

    public Collection getIssuerAlternativeNames() throws CertificateParsingException {
        return getAlternativeNames(getExtensionBytes(org.bouncycastle.asn1.x509.y.f97631i.d0()));
    }

    public Principal getIssuerDN() {
        return new org.bouncycastle.jce.j(this.f99609c.Q());
    }

    public boolean[] getIssuerUniqueID() {
        org.bouncycastle.asn1.d T = this.f99609c.Z().T();
        if (T == null) {
            return null;
        }
        byte[] Z = T.Z();
        int length = (Z.length * 8) - T.i();
        boolean[] zArr = new boolean[length];
        for (int i10 = 0; i10 != length; i10++) {
            zArr[i10] = (Z[i10 / 8] & (128 >>> (i10 % 8))) != 0;
        }
        return zArr;
    }

    public X500Principal getIssuerX500Principal() {
        try {
            return new X500Principal(this.f99609c.Q().getEncoded());
        } catch (IOException unused) {
            throw new IllegalStateException("can't encode issuer DN");
        }
    }

    public boolean[] getKeyUsage() {
        return this.keyUsage;
    }

    public Set getNonCriticalExtensionOIDs() {
        if (getVersion() != 3) {
            return null;
        }
        HashSet hashSet = new HashSet();
        org.bouncycastle.asn1.x509.z K = this.f99609c.Z().K();
        if (K == null) {
            return null;
        }
        Enumeration a02 = K.a0();
        while (a02.hasMoreElements()) {
            y yVar = (y) a02.nextElement();
            if (!K.L(yVar).V()) {
                hashSet.add(yVar.d0());
            }
        }
        return hashSet;
    }

    public Date getNotAfter() {
        return this.f99609c.J().J();
    }

    public Date getNotBefore() {
        return this.f99609c.W().J();
    }

    public PublicKey getPublicKey() {
        try {
            return BouncyCastleProvider.getPublicKey(this.f99609c.Y());
        } catch (IOException unused) {
            return null;
        }
    }

    public BigInteger getSerialNumber() {
        return this.f99609c.S().c0();
    }

    public String getSigAlgName() {
        Provider provider = Security.getProvider(BouncyCastleProvider.PROVIDER_NAME);
        if (provider != null) {
            String property = provider.getProperty("Alg.Alias.Signature." + getSigAlgOID());
            if (property != null) {
                return property;
            }
        }
        Provider[] providers = Security.getProviders();
        for (int i10 = 0; i10 != providers.length; i10++) {
            Provider provider2 = providers[i10];
            String property2 = provider2.getProperty("Alg.Alias.Signature." + getSigAlgOID());
            if (property2 != null) {
                return property2;
            }
        }
        return getSigAlgOID();
    }

    public String getSigAlgOID() {
        return this.f99609c.V().J().d0();
    }

    public byte[] getSigAlgParams() {
        if (this.f99609c.V().Q() != null) {
            try {
                return this.f99609c.V().Q().o().G(org.bouncycastle.asn1.j.f96487a);
            } catch (IOException unused) {
            }
        }
        return null;
    }

    public byte[] getSignature() {
        return this.f99609c.T().d0();
    }

    public Collection getSubjectAlternativeNames() throws CertificateParsingException {
        return getAlternativeNames(getExtensionBytes(org.bouncycastle.asn1.x509.y.f97630h.d0()));
    }

    public Principal getSubjectDN() {
        return new org.bouncycastle.jce.j(this.f99609c.X());
    }

    public boolean[] getSubjectUniqueID() {
        org.bouncycastle.asn1.d a02 = this.f99609c.Z().a0();
        if (a02 == null) {
            return null;
        }
        byte[] Z = a02.Z();
        int length = (Z.length * 8) - a02.i();
        boolean[] zArr = new boolean[length];
        for (int i10 = 0; i10 != length; i10++) {
            zArr[i10] = (Z[i10 / 8] & (128 >>> (i10 % 8))) != 0;
        }
        return zArr;
    }

    public X500Principal getSubjectX500Principal() {
        try {
            return new X500Principal(this.f99609c.X().getEncoded());
        } catch (IOException unused) {
            throw new IllegalStateException("can't encode issuer DN");
        }
    }

    public byte[] getTBSCertificate() throws CertificateEncodingException {
        try {
            return this.f99609c.Z().G(org.bouncycastle.asn1.j.f96487a);
        } catch (IOException e10) {
            throw new CertificateEncodingException(e10.toString());
        }
    }

    public int getVersion() {
        return this.f99609c.b0();
    }

    public boolean hasUnsupportedCriticalExtension() {
        org.bouncycastle.asn1.x509.z K;
        if (getVersion() != 3 || (K = this.f99609c.Z().K()) == null) {
            return false;
        }
        Enumeration a02 = K.a0();
        while (a02.hasMoreElements()) {
            y yVar = (y) a02.nextElement();
            String d02 = yVar.d0();
            if (!d02.equals(b0.f99651n) && !d02.equals(b0.f99639b) && !d02.equals(b0.f99640c) && !d02.equals(b0.f99641d) && !d02.equals(b0.f99647j) && !d02.equals(b0.f99642e) && !d02.equals(b0.f99644g) && !d02.equals(b0.f99645h) && !d02.equals(b0.f99646i) && !d02.equals(b0.f99648k) && !d02.equals(b0.f99649l) && K.L(yVar).V()) {
                return true;
            }
        }
        return false;
    }

    public synchronized int hashCode() {
        if (!this.hashValueSet) {
            this.hashValue = calculateHashCode();
            this.hashValueSet = true;
        }
        return this.hashValue;
    }

    public void setBagAttribute(y yVar, h hVar) {
        this.attrCarrier.setBagAttribute(yVar, hVar);
    }

    public String toString() {
        Object gVar;
        StringBuffer stringBuffer = new StringBuffer();
        String e10 = Strings.e();
        stringBuffer.append("  [0]         Version: ");
        stringBuffer.append(getVersion());
        stringBuffer.append(e10);
        stringBuffer.append("         SerialNumber: ");
        stringBuffer.append(getSerialNumber());
        stringBuffer.append(e10);
        stringBuffer.append("             IssuerDN: ");
        stringBuffer.append(getIssuerDN());
        stringBuffer.append(e10);
        stringBuffer.append("           Start Date: ");
        stringBuffer.append(getNotBefore());
        stringBuffer.append(e10);
        stringBuffer.append("           Final Date: ");
        stringBuffer.append(getNotAfter());
        stringBuffer.append(e10);
        stringBuffer.append("            SubjectDN: ");
        stringBuffer.append(getSubjectDN());
        stringBuffer.append(e10);
        stringBuffer.append("           Public Key: ");
        stringBuffer.append(getPublicKey());
        stringBuffer.append(e10);
        stringBuffer.append("  Signature Algorithm: ");
        stringBuffer.append(getSigAlgName());
        stringBuffer.append(e10);
        byte[] signature = getSignature();
        stringBuffer.append("            Signature: ");
        stringBuffer.append(new String(org.bouncycastle.util.encoders.h.i(signature, 0, 20)));
        stringBuffer.append(e10);
        int i10 = 20;
        while (i10 < signature.length) {
            int length = signature.length - 20;
            stringBuffer.append("                       ");
            stringBuffer.append(i10 < length ? new String(org.bouncycastle.util.encoders.h.i(signature, i10, 20)) : new String(org.bouncycastle.util.encoders.h.i(signature, i10, signature.length - i10)));
            stringBuffer.append(e10);
            i10 += 20;
        }
        org.bouncycastle.asn1.x509.z K = this.f99609c.Z().K();
        if (K != null) {
            Enumeration a02 = K.a0();
            if (a02.hasMoreElements()) {
                stringBuffer.append("       Extensions: \n");
            }
            while (a02.hasMoreElements()) {
                y yVar = (y) a02.nextElement();
                org.bouncycastle.asn1.x509.y L = K.L(yVar);
                if (L.Q() != null) {
                    s sVar = new s(L.Q().b0());
                    stringBuffer.append("                       critical(");
                    stringBuffer.append(L.V());
                    stringBuffer.append(") ");
                    try {
                        if (yVar.T(org.bouncycastle.asn1.x509.y.f97632j)) {
                            gVar = j.K(sVar.r());
                        } else if (yVar.T(org.bouncycastle.asn1.x509.y.f97628f)) {
                            gVar = org.bouncycastle.asn1.x509.k0.L(sVar.r());
                        } else if (yVar.T(c.f96523b)) {
                            gVar = new org.bouncycastle.asn1.misc.d((org.bouncycastle.asn1.d) (u1) sVar.r());
                        } else if (yVar.T(c.f96525d)) {
                            gVar = new org.bouncycastle.asn1.misc.e((r) sVar.r());
                        } else if (yVar.T(c.f96532k)) {
                            gVar = new org.bouncycastle.asn1.misc.g((r) sVar.r());
                        } else {
                            stringBuffer.append(yVar.d0());
                            stringBuffer.append(" value = ");
                            stringBuffer.append(org.bouncycastle.asn1.util.a.c(sVar.r()));
                            stringBuffer.append(e10);
                        }
                        stringBuffer.append(gVar);
                        stringBuffer.append(e10);
                    } catch (Exception unused) {
                        stringBuffer.append(yVar.d0());
                        stringBuffer.append(" value = ");
                        stringBuffer.append("*****");
                    }
                }
                stringBuffer.append(e10);
            }
        }
        return stringBuffer.toString();
    }

    public final void verify(PublicKey publicKey) throws CertificateException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException {
        Signature signature;
        String b10 = m0.b(this.f99609c.V());
        try {
            signature = Signature.getInstance(b10, BouncyCastleProvider.PROVIDER_NAME);
        } catch (Exception unused) {
            signature = Signature.getInstance(b10);
        }
        checkSignature(publicKey, signature);
    }

    public final void verify(PublicKey publicKey, String str) throws CertificateException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException {
        String b10 = m0.b(this.f99609c.V());
        checkSignature(publicKey, str != null ? Signature.getInstance(b10, str) : Signature.getInstance(b10));
    }

    public final void verify(PublicKey publicKey, Provider provider) throws CertificateException, NoSuchAlgorithmException, InvalidKeyException, SignatureException {
        String b10 = m0.b(this.f99609c.V());
        checkSignature(publicKey, provider != null ? Signature.getInstance(b10, provider) : Signature.getInstance(b10));
    }
}
