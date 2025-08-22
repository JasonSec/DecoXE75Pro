package org.bouncycastle.jcajce.provider.asymmetric.x509;

import java.io.BufferedOutputStream;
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
import java.security.Signature;
import java.security.SignatureException;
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
import org.bouncycastle.asn1.misc.g;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.x500.style.e;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.asn1.x509.e1;
import org.bouncycastle.asn1.x509.j;
import org.bouncycastle.asn1.x509.o;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.jcajce.CompositePublicKey;
import org.bouncycastle.jcajce.io.f;
import org.bouncycastle.jcajce.util.d;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.p;

abstract class X509CertificateImpl extends X509Certificate implements po.a {
    protected j basicConstraints;
    protected d bcHelper;

    /* renamed from: c  reason: collision with root package name */
    protected o f99094c;
    protected boolean[] keyUsage;
    protected String sigAlgName;
    protected byte[] sigAlgParams;

    class a implements c {
        a() {
        }

        public Signature a(String str) throws NoSuchAlgorithmException {
            try {
                return X509CertificateImpl.this.bcHelper.a(str);
            } catch (Exception unused) {
                return Signature.getInstance(str);
            }
        }
    }

    class b implements c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f99096a;

        b(String str) {
            this.f99096a = str;
        }

        public Signature a(String str) throws NoSuchAlgorithmException, NoSuchProviderException {
            String str2 = this.f99096a;
            return str2 != null ? Signature.getInstance(str, str2) : Signature.getInstance(str);
        }
    }

    class c implements c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Provider f99098a;

        c(Provider provider) {
            this.f99098a = provider;
        }

        public Signature a(String str) throws NoSuchAlgorithmException {
            Provider provider = this.f99098a;
            return provider != null ? Signature.getInstance(str, provider) : Signature.getInstance(str);
        }
    }

    X509CertificateImpl(d dVar, o oVar, j jVar, boolean[] zArr, String str, byte[] bArr) {
        this.bcHelper = dVar;
        this.f99094c = oVar;
        this.basicConstraints = jVar;
        this.keyUsage = zArr;
        this.sigAlgName = str;
        this.sigAlgParams = bArr;
    }

    private void h(PublicKey publicKey, Signature signature, h hVar, byte[] bArr) throws CertificateException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        if (m(this.f99094c.V(), this.f99094c.Z().W())) {
            g.g(signature, hVar);
            signature.initVerify(publicKey);
            try {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(f.b(signature), 512);
                this.f99094c.Z().E(bufferedOutputStream, org.bouncycastle.asn1.j.f96487a);
                bufferedOutputStream.close();
                if (!signature.verify(bArr)) {
                    throw new SignatureException("certificate does not verify with supplied key");
                }
            } catch (IOException e10) {
                throw new CertificateEncodingException(e10.toString());
            }
        } else {
            throw new CertificateException("signature algorithm in TBS cert not same as outer cert");
        }
    }

    private void i(PublicKey publicKey, c cVar) throws CertificateException, NoSuchAlgorithmException, InvalidKeyException, SignatureException, NoSuchProviderException {
        SignatureException e10;
        boolean z10 = publicKey instanceof CompositePublicKey;
        int i10 = 0;
        if (z10 && g.d(this.f99094c.V())) {
            List<PublicKey> publicKeys = ((CompositePublicKey) publicKey).getPublicKeys();
            f0 a02 = f0.a0(this.f99094c.V().Q());
            f0 a03 = f0.a0(u1.j0(this.f99094c.T()).Z());
            boolean z11 = false;
            while (i10 != publicKeys.size()) {
                if (publicKeys.get(i10) != null) {
                    org.bouncycastle.asn1.x509.b K = org.bouncycastle.asn1.x509.b.K(a02.c0(i10));
                    try {
                        h(publicKeys.get(i10), cVar.a(g.c(K)), K.Q(), u1.j0(a03.c0(i10)).Z());
                        e = null;
                        z11 = true;
                    } catch (SignatureException e11) {
                        e = e11;
                    }
                    if (e != null) {
                        throw e;
                    }
                }
                i10++;
            }
            if (!z11) {
                throw new InvalidKeyException("no matching key found");
            }
        } else if (g.d(this.f99094c.V())) {
            f0 a04 = f0.a0(this.f99094c.V().Q());
            f0 a05 = f0.a0(u1.j0(this.f99094c.T()).Z());
            boolean z12 = false;
            while (i10 != a05.size()) {
                org.bouncycastle.asn1.x509.b K2 = org.bouncycastle.asn1.x509.b.K(a04.c0(i10));
                try {
                    h(publicKey, cVar.a(g.c(K2)), K2.Q(), u1.j0(a05.c0(i10)).Z());
                    e10 = null;
                    z12 = true;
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
            if (!z12) {
                throw new InvalidKeyException("no matching key found");
            }
        } else {
            Signature a10 = cVar.a(g.c(this.f99094c.V()));
            if (z10) {
                List<PublicKey> publicKeys2 = ((CompositePublicKey) publicKey).getPublicKeys();
                while (i10 != publicKeys2.size()) {
                    try {
                        h(publicKeys2.get(i10), a10, this.f99094c.V().Q(), getSignature());
                        return;
                    } catch (InvalidKeyException unused2) {
                        i10++;
                    }
                }
                throw new InvalidKeyException("no matching signature found");
            }
            h(publicKey, a10, this.f99094c.V().Q(), getSignature());
        }
    }

    private static Collection j(o oVar, String str) throws CertificateParsingException {
        String string;
        byte[] k10 = k(oVar, str);
        if (k10 == null) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            Enumeration d02 = f0.a0(k10).d0();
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
                        string = org.bouncycastle.asn1.x500.d.S(e.V, K.Q()).toString();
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

    protected static byte[] k(o oVar, String str) {
        z l10 = l(oVar, str);
        if (l10 != null) {
            return l10.b0();
        }
        return null;
    }

    protected static z l(o oVar, String str) {
        org.bouncycastle.asn1.x509.y L;
        org.bouncycastle.asn1.x509.z K = oVar.Z().K();
        if (K == null || (L = K.L(new y(str))) == null) {
            return null;
        }
        return L.Q();
    }

    private boolean m(org.bouncycastle.asn1.x509.b bVar, org.bouncycastle.asn1.x509.b bVar2) {
        if (!bVar.J().T(bVar2.J())) {
            return false;
        }
        if (p.d("org.bouncycastle.x509.allow_absent_equiv_NULL")) {
            if (bVar.Q() == null) {
                return bVar2.Q() == null || bVar2.Q().equals(d2.f96091b);
            }
            if (bVar2.Q() == null) {
                return bVar.Q() == null || bVar.Q().equals(d2.f96091b);
            }
        }
        if (bVar.Q() != null) {
            return bVar.Q().equals(bVar2.Q());
        }
        if (bVar2.Q() != null) {
            return bVar2.Q().equals(bVar.Q());
        }
        return true;
    }

    public org.bouncycastle.asn1.x500.d c() {
        return this.f99094c.Q();
    }

    public void checkValidity() throws CertificateExpiredException, CertificateNotYetValidException {
        checkValidity(new Date());
    }

    public void checkValidity(Date date) throws CertificateExpiredException, CertificateNotYetValidException {
        if (date.getTime() > getNotAfter().getTime()) {
            throw new CertificateExpiredException("certificate expired on " + this.f99094c.J().Q());
        } else if (date.getTime() < getNotBefore().getTime()) {
            throw new CertificateNotYetValidException("certificate not valid till " + this.f99094c.W().Q());
        }
    }

    public org.bouncycastle.asn1.x500.d e() {
        return this.f99094c.X();
    }

    public e1 f() {
        return this.f99094c.Z();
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
        org.bouncycastle.asn1.x509.z K = this.f99094c.Z().K();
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

    public List getExtendedKeyUsage() throws CertificateParsingException {
        byte[] k10 = k(this.f99094c, "2.5.29.37");
        if (k10 == null) {
            return null;
        }
        try {
            f0 a02 = f0.a0(c0.V(k10));
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 != a02.size(); i10++) {
                arrayList.add(((y) a02.c0(i10)).d0());
            }
            return Collections.unmodifiableList(arrayList);
        } catch (Exception unused) {
            throw new CertificateParsingException("error processing extended key usage extension");
        }
    }

    public byte[] getExtensionValue(String str) {
        z l10 = l(this.f99094c, str);
        if (l10 == null) {
            return null;
        }
        try {
            return l10.getEncoded();
        } catch (Exception e10) {
            throw new IllegalStateException("error parsing " + e10.toString());
        }
    }

    public Collection getIssuerAlternativeNames() throws CertificateParsingException {
        return j(this.f99094c, org.bouncycastle.asn1.x509.y.f97631i.d0());
    }

    public Principal getIssuerDN() {
        return new org.bouncycastle.jce.j(this.f99094c.Q());
    }

    public boolean[] getIssuerUniqueID() {
        org.bouncycastle.asn1.d T = this.f99094c.Z().T();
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
            return new X500Principal(this.f99094c.Q().G(org.bouncycastle.asn1.j.f96487a));
        } catch (IOException unused) {
            throw new IllegalStateException("can't encode issuer DN");
        }
    }

    public boolean[] getKeyUsage() {
        return org.bouncycastle.util.a.x(this.keyUsage);
    }

    public Set getNonCriticalExtensionOIDs() {
        if (getVersion() != 3) {
            return null;
        }
        HashSet hashSet = new HashSet();
        org.bouncycastle.asn1.x509.z K = this.f99094c.Z().K();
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
        return this.f99094c.J().J();
    }

    public Date getNotBefore() {
        return this.f99094c.W().J();
    }

    public PublicKey getPublicKey() {
        try {
            return BouncyCastleProvider.getPublicKey(this.f99094c.Y());
        } catch (IOException unused) {
            return null;
        }
    }

    public BigInteger getSerialNumber() {
        return this.f99094c.S().c0();
    }

    public String getSigAlgName() {
        return this.sigAlgName;
    }

    public String getSigAlgOID() {
        return this.f99094c.V().J().d0();
    }

    public byte[] getSigAlgParams() {
        return org.bouncycastle.util.a.p(this.sigAlgParams);
    }

    public byte[] getSignature() {
        return this.f99094c.T().d0();
    }

    public Collection getSubjectAlternativeNames() throws CertificateParsingException {
        return j(this.f99094c, org.bouncycastle.asn1.x509.y.f97630h.d0());
    }

    public Principal getSubjectDN() {
        return new org.bouncycastle.jce.j(this.f99094c.X());
    }

    public boolean[] getSubjectUniqueID() {
        org.bouncycastle.asn1.d a02 = this.f99094c.Z().a0();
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
            return new X500Principal(this.f99094c.X().G(org.bouncycastle.asn1.j.f96487a));
        } catch (IOException unused) {
            throw new IllegalStateException("can't encode subject DN");
        }
    }

    public byte[] getTBSCertificate() throws CertificateEncodingException {
        try {
            return this.f99094c.Z().G(org.bouncycastle.asn1.j.f96487a);
        } catch (IOException e10) {
            throw new CertificateEncodingException(e10.toString());
        }
    }

    public int getVersion() {
        return this.f99094c.b0();
    }

    public boolean hasUnsupportedCriticalExtension() {
        org.bouncycastle.asn1.x509.z K;
        if (getVersion() != 3 || (K = this.f99094c.Z().K()) == null) {
            return false;
        }
        Enumeration a02 = K.a0();
        while (a02.hasMoreElements()) {
            y yVar = (y) a02.nextElement();
            if (!yVar.T(org.bouncycastle.asn1.x509.y.f97628f) && !yVar.T(org.bouncycastle.asn1.x509.y.f97642t) && !yVar.T(org.bouncycastle.asn1.x509.y.f97643u) && !yVar.T(org.bouncycastle.asn1.x509.y.f97648z) && !yVar.T(org.bouncycastle.asn1.x509.y.f97641s) && !yVar.T(org.bouncycastle.asn1.x509.y.f97638p) && !yVar.T(org.bouncycastle.asn1.x509.y.f97637o) && !yVar.T(org.bouncycastle.asn1.x509.y.f97645w) && !yVar.T(org.bouncycastle.asn1.x509.y.f97632j) && !yVar.T(org.bouncycastle.asn1.x509.y.f97630h) && !yVar.T(org.bouncycastle.asn1.x509.y.f97640r) && K.L(yVar).V()) {
                return true;
            }
        }
        return false;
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
        g.f(getSignature(), stringBuffer, e10);
        org.bouncycastle.asn1.x509.z K = this.f99094c.Z().K();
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
                        } else if (yVar.T(org.bouncycastle.asn1.misc.c.f96523b)) {
                            gVar = new org.bouncycastle.asn1.misc.d((org.bouncycastle.asn1.d) u1.j0(sVar.r()));
                        } else if (yVar.T(org.bouncycastle.asn1.misc.c.f96525d)) {
                            gVar = new org.bouncycastle.asn1.misc.e(r.Z(sVar.r()));
                        } else if (yVar.T(org.bouncycastle.asn1.misc.c.f96532k)) {
                            gVar = new g(r.Z(sVar.r()));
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
        i(publicKey, new a());
    }

    public final void verify(PublicKey publicKey, String str) throws CertificateException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException {
        i(publicKey, new b(str));
    }

    public final void verify(PublicKey publicKey, Provider provider) throws CertificateException, NoSuchAlgorithmException, InvalidKeyException, SignatureException {
        try {
            i(publicKey, new c(provider));
        } catch (NoSuchProviderException e10) {
            throw new NoSuchAlgorithmException("provider issue: " + e10.getMessage());
        }
    }
}
