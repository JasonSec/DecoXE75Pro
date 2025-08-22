package org.bouncycastle.jcajce.provider.keystore.bcfks;

import dn.l;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigInteger;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.KeyStoreSpi;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.interfaces.DSAKey;
import java.security.interfaces.RSAKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.text.ParseException;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.pkcs.k;
import org.bouncycastle.asn1.pkcs.m;
import org.bouncycastle.asn1.pkcs.p;
import org.bouncycastle.asn1.pkcs.q;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.asn1.x509.o;
import org.bouncycastle.asn1.x509.z1;
import org.bouncycastle.asn1.x9.r;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.c0;
import org.bouncycastle.crypto.digests.g0;
import org.bouncycastle.crypto.digests.h0;
import org.bouncycastle.crypto.generators.j0;
import org.bouncycastle.crypto.generators.n0;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.jcajce.BCFKSLoadStoreParameter;
import org.bouncycastle.util.Strings;

class BcFKSKeyStoreSpi extends KeyStoreSpi {

    /* renamed from: l  reason: collision with root package name */
    private static final Map<String, y> f99187l;

    /* renamed from: m  reason: collision with root package name */
    private static final Map<y, String> f99188m;

    /* renamed from: n  reason: collision with root package name */
    private static final BigInteger f99189n = BigInteger.valueOf(0);

    /* renamed from: o  reason: collision with root package name */
    private static final BigInteger f99190o = BigInteger.valueOf(1);

    /* renamed from: p  reason: collision with root package name */
    private static final BigInteger f99191p = BigInteger.valueOf(2);

    /* renamed from: q  reason: collision with root package name */
    private static final BigInteger f99192q = BigInteger.valueOf(3);

    /* renamed from: r  reason: collision with root package name */
    private static final BigInteger f99193r = BigInteger.valueOf(4);

    /* renamed from: a  reason: collision with root package name */
    private PublicKey f99194a;

    /* renamed from: b  reason: collision with root package name */
    private BCFKSLoadStoreParameter.c f99195b;

    /* renamed from: c  reason: collision with root package name */
    private final org.bouncycastle.jcajce.util.d f99196c;

    /* renamed from: d  reason: collision with root package name */
    private final Map<String, dn.f> f99197d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    private final Map<String, PrivateKey> f99198e = new HashMap();

    /* renamed from: f  reason: collision with root package name */
    private org.bouncycastle.asn1.x509.b f99199f;

    /* renamed from: g  reason: collision with root package name */
    private m f99200g;

    /* renamed from: h  reason: collision with root package name */
    private org.bouncycastle.asn1.x509.b f99201h;

    /* renamed from: i  reason: collision with root package name */
    private Date f99202i;

    /* renamed from: j  reason: collision with root package name */
    private Date f99203j;

    /* renamed from: k  reason: collision with root package name */
    private y f99204k = org.bouncycastle.asn1.nist.d.T;

    private static class ExtKeyStoreException extends KeyStoreException {
        private final Throwable cause;

        ExtKeyStoreException(String str, Throwable th2) {
            super(str);
            this.cause = th2;
        }

        public Throwable getCause() {
            return this.cause;
        }
    }

    class a implements Enumeration {

        /* renamed from: j0  reason: collision with root package name */
        final /* synthetic */ Iterator f99205j0;

        a(Iterator it2) {
            this.f99205j0 = it2;
        }

        public boolean hasMoreElements() {
            return this.f99205j0.hasNext();
        }

        public Object nextElement() {
            return this.f99205j0.next();
        }
    }

    public static class b extends BcFKSKeyStoreSpi {
        public b() {
            super(new org.bouncycastle.jcajce.util.c());
        }

        public /* bridge */ /* synthetic */ Enumeration engineAliases() {
            return BcFKSKeyStoreSpi.super.engineAliases();
        }

        public /* bridge */ /* synthetic */ boolean engineContainsAlias(String str) {
            return BcFKSKeyStoreSpi.super.engineContainsAlias(str);
        }

        public /* bridge */ /* synthetic */ void engineDeleteEntry(String str) throws KeyStoreException {
            BcFKSKeyStoreSpi.super.engineDeleteEntry(str);
        }

        public /* bridge */ /* synthetic */ Certificate engineGetCertificate(String str) {
            return BcFKSKeyStoreSpi.super.engineGetCertificate(str);
        }

        public /* bridge */ /* synthetic */ String engineGetCertificateAlias(Certificate certificate) {
            return BcFKSKeyStoreSpi.super.engineGetCertificateAlias(certificate);
        }

        public /* bridge */ /* synthetic */ Certificate[] engineGetCertificateChain(String str) {
            return BcFKSKeyStoreSpi.super.engineGetCertificateChain(str);
        }

        public /* bridge */ /* synthetic */ Date engineGetCreationDate(String str) {
            return BcFKSKeyStoreSpi.super.engineGetCreationDate(str);
        }

        public /* bridge */ /* synthetic */ Key engineGetKey(String str, char[] cArr) throws NoSuchAlgorithmException, UnrecoverableKeyException {
            return BcFKSKeyStoreSpi.super.engineGetKey(str, cArr);
        }

        public /* bridge */ /* synthetic */ boolean engineIsCertificateEntry(String str) {
            return BcFKSKeyStoreSpi.super.engineIsCertificateEntry(str);
        }

        public /* bridge */ /* synthetic */ boolean engineIsKeyEntry(String str) {
            return BcFKSKeyStoreSpi.super.engineIsKeyEntry(str);
        }

        public /* bridge */ /* synthetic */ void engineLoad(InputStream inputStream, char[] cArr) throws IOException, NoSuchAlgorithmException, CertificateException {
            BcFKSKeyStoreSpi.super.engineLoad(inputStream, cArr);
        }

        public /* bridge */ /* synthetic */ void engineLoad(KeyStore.LoadStoreParameter loadStoreParameter) throws CertificateException, NoSuchAlgorithmException, IOException {
            BcFKSKeyStoreSpi.super.engineLoad(loadStoreParameter);
        }

        public /* bridge */ /* synthetic */ void engineSetCertificateEntry(String str, Certificate certificate) throws KeyStoreException {
            BcFKSKeyStoreSpi.super.engineSetCertificateEntry(str, certificate);
        }

        public /* bridge */ /* synthetic */ void engineSetKeyEntry(String str, Key key, char[] cArr, Certificate[] certificateArr) throws KeyStoreException {
            BcFKSKeyStoreSpi.super.engineSetKeyEntry(str, key, cArr, certificateArr);
        }

        public /* bridge */ /* synthetic */ void engineSetKeyEntry(String str, byte[] bArr, Certificate[] certificateArr) throws KeyStoreException {
            BcFKSKeyStoreSpi.super.engineSetKeyEntry(str, bArr, certificateArr);
        }

        public /* bridge */ /* synthetic */ int engineSize() {
            return BcFKSKeyStoreSpi.super.engineSize();
        }

        public /* bridge */ /* synthetic */ void engineStore(OutputStream outputStream, char[] cArr) throws IOException, NoSuchAlgorithmException, CertificateException {
            BcFKSKeyStoreSpi.super.engineStore(outputStream, cArr);
        }

        public /* bridge */ /* synthetic */ void engineStore(KeyStore.LoadStoreParameter loadStoreParameter) throws CertificateException, NoSuchAlgorithmException, IOException {
            BcFKSKeyStoreSpi.super.engineStore(loadStoreParameter);
        }
    }

    public static class c extends org.bouncycastle.jcajce.provider.keystore.util.a {
        public c() {
            super(new org.bouncycastle.jcajce.util.c(), new BcFKSKeyStoreSpi(new org.bouncycastle.jcajce.util.c()));
        }
    }

    public static class d extends f {
        public d() {
            super(new org.bouncycastle.jcajce.util.c());
        }

        public /* bridge */ /* synthetic */ Enumeration engineAliases() {
            return BcFKSKeyStoreSpi.super.engineAliases();
        }

        public /* bridge */ /* synthetic */ boolean engineContainsAlias(String str) {
            return BcFKSKeyStoreSpi.super.engineContainsAlias(str);
        }

        public /* bridge */ /* synthetic */ void engineDeleteEntry(String str) throws KeyStoreException {
            super.engineDeleteEntry(str);
        }

        public /* bridge */ /* synthetic */ Certificate engineGetCertificate(String str) {
            return BcFKSKeyStoreSpi.super.engineGetCertificate(str);
        }

        public /* bridge */ /* synthetic */ String engineGetCertificateAlias(Certificate certificate) {
            return BcFKSKeyStoreSpi.super.engineGetCertificateAlias(certificate);
        }

        public /* bridge */ /* synthetic */ Certificate[] engineGetCertificateChain(String str) {
            return BcFKSKeyStoreSpi.super.engineGetCertificateChain(str);
        }

        public /* bridge */ /* synthetic */ Date engineGetCreationDate(String str) {
            return BcFKSKeyStoreSpi.super.engineGetCreationDate(str);
        }

        public /* bridge */ /* synthetic */ Key engineGetKey(String str, char[] cArr) throws NoSuchAlgorithmException, UnrecoverableKeyException {
            return super.engineGetKey(str, cArr);
        }

        public /* bridge */ /* synthetic */ boolean engineIsCertificateEntry(String str) {
            return BcFKSKeyStoreSpi.super.engineIsCertificateEntry(str);
        }

        public /* bridge */ /* synthetic */ boolean engineIsKeyEntry(String str) {
            return BcFKSKeyStoreSpi.super.engineIsKeyEntry(str);
        }

        public /* bridge */ /* synthetic */ void engineLoad(InputStream inputStream, char[] cArr) throws IOException, NoSuchAlgorithmException, CertificateException {
            BcFKSKeyStoreSpi.super.engineLoad(inputStream, cArr);
        }

        public /* bridge */ /* synthetic */ void engineLoad(KeyStore.LoadStoreParameter loadStoreParameter) throws CertificateException, NoSuchAlgorithmException, IOException {
            BcFKSKeyStoreSpi.super.engineLoad(loadStoreParameter);
        }

        public /* bridge */ /* synthetic */ void engineSetCertificateEntry(String str, Certificate certificate) throws KeyStoreException {
            super.engineSetCertificateEntry(str, certificate);
        }

        public /* bridge */ /* synthetic */ void engineSetKeyEntry(String str, Key key, char[] cArr, Certificate[] certificateArr) throws KeyStoreException {
            super.engineSetKeyEntry(str, key, cArr, certificateArr);
        }

        public /* bridge */ /* synthetic */ void engineSetKeyEntry(String str, byte[] bArr, Certificate[] certificateArr) throws KeyStoreException {
            super.engineSetKeyEntry(str, bArr, certificateArr);
        }

        public /* bridge */ /* synthetic */ int engineSize() {
            return BcFKSKeyStoreSpi.super.engineSize();
        }

        public /* bridge */ /* synthetic */ void engineStore(OutputStream outputStream, char[] cArr) throws IOException, NoSuchAlgorithmException, CertificateException {
            BcFKSKeyStoreSpi.super.engineStore(outputStream, cArr);
        }

        public /* bridge */ /* synthetic */ void engineStore(KeyStore.LoadStoreParameter loadStoreParameter) throws CertificateException, NoSuchAlgorithmException, IOException {
            BcFKSKeyStoreSpi.super.engineStore(loadStoreParameter);
        }
    }

    public static class e extends org.bouncycastle.jcajce.provider.keystore.util.a {
        public e() {
            super(new org.bouncycastle.jcajce.util.c(), new BcFKSKeyStoreSpi(new org.bouncycastle.jcajce.util.c()));
        }
    }

    private static class f extends BcFKSKeyStoreSpi implements s, z1 {

        /* renamed from: s  reason: collision with root package name */
        private final Map<String, byte[]> f99207s;

        /* renamed from: t  reason: collision with root package name */
        private final byte[] f99208t;

        public f(org.bouncycastle.jcajce.util.d dVar) {
            super(dVar);
            try {
                byte[] bArr = new byte[32];
                this.f99208t = bArr;
                dVar.r("DEFAULT").nextBytes(bArr);
                this.f99207s = new HashMap();
            } catch (GeneralSecurityException e10) {
                throw new IllegalArgumentException("can't create random - " + e10.toString());
            }
        }

        private byte[] r(String str, char[] cArr) throws NoSuchAlgorithmException, InvalidKeyException {
            return n0.i(cArr != null ? org.bouncycastle.util.a.B(Strings.n(cArr), Strings.m(str)) : org.bouncycastle.util.a.B(this.f99208t, Strings.m(str)), this.f99208t, 16384, 8, 1, 32);
        }

        public void engineDeleteEntry(String str) throws KeyStoreException {
            throw new KeyStoreException("delete operation not supported in shared mode");
        }

        public Key engineGetKey(String str, char[] cArr) throws NoSuchAlgorithmException, UnrecoverableKeyException {
            try {
                byte[] r10 = r(str, cArr);
                if (!this.f99207s.containsKey(str) || org.bouncycastle.util.a.I(this.f99207s.get(str), r10)) {
                    Key engineGetKey = BcFKSKeyStoreSpi.super.engineGetKey(str, cArr);
                    if (engineGetKey != null && !this.f99207s.containsKey(str)) {
                        this.f99207s.put(str, r10);
                    }
                    return engineGetKey;
                }
                throw new UnrecoverableKeyException("unable to recover key (" + str + ")");
            } catch (InvalidKeyException e10) {
                throw new UnrecoverableKeyException("unable to recover key (" + str + "): " + e10.getMessage());
            }
        }

        public void engineSetCertificateEntry(String str, Certificate certificate) throws KeyStoreException {
            throw new KeyStoreException("set operation not supported in shared mode");
        }

        public void engineSetKeyEntry(String str, Key key, char[] cArr, Certificate[] certificateArr) throws KeyStoreException {
            throw new KeyStoreException("set operation not supported in shared mode");
        }

        public void engineSetKeyEntry(String str, byte[] bArr, Certificate[] certificateArr) throws KeyStoreException {
            throw new KeyStoreException("set operation not supported in shared mode");
        }
    }

    public static class g extends BcFKSKeyStoreSpi {
        public g() {
            super(new org.bouncycastle.jcajce.util.b());
        }

        public /* bridge */ /* synthetic */ Enumeration engineAliases() {
            return BcFKSKeyStoreSpi.super.engineAliases();
        }

        public /* bridge */ /* synthetic */ boolean engineContainsAlias(String str) {
            return BcFKSKeyStoreSpi.super.engineContainsAlias(str);
        }

        public /* bridge */ /* synthetic */ void engineDeleteEntry(String str) throws KeyStoreException {
            BcFKSKeyStoreSpi.super.engineDeleteEntry(str);
        }

        public /* bridge */ /* synthetic */ Certificate engineGetCertificate(String str) {
            return BcFKSKeyStoreSpi.super.engineGetCertificate(str);
        }

        public /* bridge */ /* synthetic */ String engineGetCertificateAlias(Certificate certificate) {
            return BcFKSKeyStoreSpi.super.engineGetCertificateAlias(certificate);
        }

        public /* bridge */ /* synthetic */ Certificate[] engineGetCertificateChain(String str) {
            return BcFKSKeyStoreSpi.super.engineGetCertificateChain(str);
        }

        public /* bridge */ /* synthetic */ Date engineGetCreationDate(String str) {
            return BcFKSKeyStoreSpi.super.engineGetCreationDate(str);
        }

        public /* bridge */ /* synthetic */ Key engineGetKey(String str, char[] cArr) throws NoSuchAlgorithmException, UnrecoverableKeyException {
            return BcFKSKeyStoreSpi.super.engineGetKey(str, cArr);
        }

        public /* bridge */ /* synthetic */ boolean engineIsCertificateEntry(String str) {
            return BcFKSKeyStoreSpi.super.engineIsCertificateEntry(str);
        }

        public /* bridge */ /* synthetic */ boolean engineIsKeyEntry(String str) {
            return BcFKSKeyStoreSpi.super.engineIsKeyEntry(str);
        }

        public /* bridge */ /* synthetic */ void engineLoad(InputStream inputStream, char[] cArr) throws IOException, NoSuchAlgorithmException, CertificateException {
            BcFKSKeyStoreSpi.super.engineLoad(inputStream, cArr);
        }

        public /* bridge */ /* synthetic */ void engineLoad(KeyStore.LoadStoreParameter loadStoreParameter) throws CertificateException, NoSuchAlgorithmException, IOException {
            BcFKSKeyStoreSpi.super.engineLoad(loadStoreParameter);
        }

        public /* bridge */ /* synthetic */ void engineSetCertificateEntry(String str, Certificate certificate) throws KeyStoreException {
            BcFKSKeyStoreSpi.super.engineSetCertificateEntry(str, certificate);
        }

        public /* bridge */ /* synthetic */ void engineSetKeyEntry(String str, Key key, char[] cArr, Certificate[] certificateArr) throws KeyStoreException {
            BcFKSKeyStoreSpi.super.engineSetKeyEntry(str, key, cArr, certificateArr);
        }

        public /* bridge */ /* synthetic */ void engineSetKeyEntry(String str, byte[] bArr, Certificate[] certificateArr) throws KeyStoreException {
            BcFKSKeyStoreSpi.super.engineSetKeyEntry(str, bArr, certificateArr);
        }

        public /* bridge */ /* synthetic */ int engineSize() {
            return BcFKSKeyStoreSpi.super.engineSize();
        }

        public /* bridge */ /* synthetic */ void engineStore(OutputStream outputStream, char[] cArr) throws IOException, NoSuchAlgorithmException, CertificateException {
            BcFKSKeyStoreSpi.super.engineStore(outputStream, cArr);
        }

        public /* bridge */ /* synthetic */ void engineStore(KeyStore.LoadStoreParameter loadStoreParameter) throws CertificateException, NoSuchAlgorithmException, IOException {
            BcFKSKeyStoreSpi.super.engineStore(loadStoreParameter);
        }
    }

    public static class h extends org.bouncycastle.jcajce.provider.keystore.util.a {
        public h() {
            super(new org.bouncycastle.jcajce.util.c(), new BcFKSKeyStoreSpi(new org.bouncycastle.jcajce.util.b()));
        }
    }

    public static class i extends f {
        public i() {
            super(new org.bouncycastle.jcajce.util.b());
        }

        public /* bridge */ /* synthetic */ Enumeration engineAliases() {
            return BcFKSKeyStoreSpi.super.engineAliases();
        }

        public /* bridge */ /* synthetic */ boolean engineContainsAlias(String str) {
            return BcFKSKeyStoreSpi.super.engineContainsAlias(str);
        }

        public /* bridge */ /* synthetic */ void engineDeleteEntry(String str) throws KeyStoreException {
            super.engineDeleteEntry(str);
        }

        public /* bridge */ /* synthetic */ Certificate engineGetCertificate(String str) {
            return BcFKSKeyStoreSpi.super.engineGetCertificate(str);
        }

        public /* bridge */ /* synthetic */ String engineGetCertificateAlias(Certificate certificate) {
            return BcFKSKeyStoreSpi.super.engineGetCertificateAlias(certificate);
        }

        public /* bridge */ /* synthetic */ Certificate[] engineGetCertificateChain(String str) {
            return BcFKSKeyStoreSpi.super.engineGetCertificateChain(str);
        }

        public /* bridge */ /* synthetic */ Date engineGetCreationDate(String str) {
            return BcFKSKeyStoreSpi.super.engineGetCreationDate(str);
        }

        public /* bridge */ /* synthetic */ Key engineGetKey(String str, char[] cArr) throws NoSuchAlgorithmException, UnrecoverableKeyException {
            return super.engineGetKey(str, cArr);
        }

        public /* bridge */ /* synthetic */ boolean engineIsCertificateEntry(String str) {
            return BcFKSKeyStoreSpi.super.engineIsCertificateEntry(str);
        }

        public /* bridge */ /* synthetic */ boolean engineIsKeyEntry(String str) {
            return BcFKSKeyStoreSpi.super.engineIsKeyEntry(str);
        }

        public /* bridge */ /* synthetic */ void engineLoad(InputStream inputStream, char[] cArr) throws IOException, NoSuchAlgorithmException, CertificateException {
            BcFKSKeyStoreSpi.super.engineLoad(inputStream, cArr);
        }

        public /* bridge */ /* synthetic */ void engineLoad(KeyStore.LoadStoreParameter loadStoreParameter) throws CertificateException, NoSuchAlgorithmException, IOException {
            BcFKSKeyStoreSpi.super.engineLoad(loadStoreParameter);
        }

        public /* bridge */ /* synthetic */ void engineSetCertificateEntry(String str, Certificate certificate) throws KeyStoreException {
            super.engineSetCertificateEntry(str, certificate);
        }

        public /* bridge */ /* synthetic */ void engineSetKeyEntry(String str, Key key, char[] cArr, Certificate[] certificateArr) throws KeyStoreException {
            super.engineSetKeyEntry(str, key, cArr, certificateArr);
        }

        public /* bridge */ /* synthetic */ void engineSetKeyEntry(String str, byte[] bArr, Certificate[] certificateArr) throws KeyStoreException {
            super.engineSetKeyEntry(str, bArr, certificateArr);
        }

        public /* bridge */ /* synthetic */ int engineSize() {
            return BcFKSKeyStoreSpi.super.engineSize();
        }

        public /* bridge */ /* synthetic */ void engineStore(OutputStream outputStream, char[] cArr) throws IOException, NoSuchAlgorithmException, CertificateException {
            BcFKSKeyStoreSpi.super.engineStore(outputStream, cArr);
        }

        public /* bridge */ /* synthetic */ void engineStore(KeyStore.LoadStoreParameter loadStoreParameter) throws CertificateException, NoSuchAlgorithmException, IOException {
            BcFKSKeyStoreSpi.super.engineStore(loadStoreParameter);
        }
    }

    public static class j extends org.bouncycastle.jcajce.provider.keystore.util.a {
        public j() {
            super(new org.bouncycastle.jcajce.util.b(), new BcFKSKeyStoreSpi(new org.bouncycastle.jcajce.util.b()));
        }
    }

    static {
        HashMap hashMap = new HashMap();
        f99187l = hashMap;
        HashMap hashMap2 = new HashMap();
        f99188m = hashMap2;
        y yVar = org.bouncycastle.asn1.oiw.b.f96699h;
        hashMap.put("DESEDE", yVar);
        hashMap.put("TRIPLEDES", yVar);
        hashMap.put("TDEA", yVar);
        hashMap.put("HMACSHA1", s.J5);
        hashMap.put("HMACSHA224", s.K5);
        hashMap.put("HMACSHA256", s.L5);
        hashMap.put("HMACSHA384", s.N5);
        hashMap.put("HMACSHA512", s.O5);
        hashMap.put("SEED", qn.a.f98240a);
        hashMap.put("CAMELLIA.128", un.a.f98372a);
        hashMap.put("CAMELLIA.192", un.a.f98373b);
        hashMap.put("CAMELLIA.256", un.a.f98374c);
        hashMap.put("ARIA.128", tn.a.f98336h);
        hashMap.put("ARIA.192", tn.a.f98341m);
        hashMap.put("ARIA.256", tn.a.f98346r);
        hashMap2.put(s.Z4, "RSA");
        hashMap2.put(r.U8, "EC");
        hashMap2.put(org.bouncycastle.asn1.oiw.b.f96703l, "DH");
        hashMap2.put(s.f96840q5, "DH");
        hashMap2.put(r.E9, "DSA");
    }

    BcFKSKeyStoreSpi(org.bouncycastle.jcajce.util.d dVar) {
        this.f99196c = dVar;
    }

    private byte[] a(byte[] bArr, org.bouncycastle.asn1.x509.b bVar, m mVar, char[] cArr) throws NoSuchAlgorithmException, IOException, NoSuchProviderException {
        String d02 = bVar.J().d0();
        Mac u10 = this.f99196c.u(d02);
        try {
            if (cArr == null) {
                cArr = new char[0];
            }
            u10.init(new SecretKeySpec(g(mVar, "INTEGRITY_CHECK", cArr, -1), d02));
            return u10.doFinal(bArr);
        } catch (InvalidKeyException e10) {
            throw new IOException("Cannot set up MAC calculation: " + e10.getMessage());
        }
    }

    private Cipher b(String str, byte[] bArr) throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, NoSuchProviderException {
        Cipher e10 = this.f99196c.e(str);
        e10.init(1, new SecretKeySpec(bArr, "AES"));
        return e10;
    }

    private dn.c c(org.bouncycastle.asn1.pkcs.j jVar, Certificate[] certificateArr) throws CertificateEncodingException {
        o[] oVarArr = new o[certificateArr.length];
        for (int i10 = 0; i10 != certificateArr.length; i10++) {
            oVarArr[i10] = o.K(certificateArr[i10].getEncoded());
        }
        return new dn.c(jVar, oVarArr);
    }

    private Certificate d(Object obj) {
        org.bouncycastle.jcajce.util.d dVar = this.f99196c;
        if (dVar != null) {
            try {
                return dVar.l("X.509").generateCertificate(new ByteArrayInputStream(o.K(obj).getEncoded()));
            } catch (Exception unused) {
                return null;
            }
        } else {
            try {
                return CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(o.K(obj).getEncoded()));
            } catch (Exception unused2) {
                return null;
            }
        }
    }

    private byte[] e(String str, org.bouncycastle.asn1.x509.b bVar, char[] cArr, byte[] bArr) throws IOException {
        AlgorithmParameters algorithmParameters;
        Cipher cipher;
        if (bVar.J().T(s.f96864y5)) {
            p K = p.K(bVar.Q());
            k J = K.J();
            try {
                if (J.J().T(org.bouncycastle.asn1.nist.d.T)) {
                    cipher = this.f99196c.e("AES/CCM/NoPadding");
                    algorithmParameters = this.f99196c.v("CCM");
                    algorithmParameters.init(lo.a.K(J.L()).getEncoded());
                } else if (J.J().T(org.bouncycastle.asn1.nist.d.U)) {
                    cipher = this.f99196c.e("AESKWP");
                    algorithmParameters = null;
                } else {
                    throw new IOException("BCFKS KeyStore cannot recognize protection encryption algorithm.");
                }
                m L = K.L();
                if (cArr == null) {
                    cArr = new char[0];
                }
                cipher.init(2, new SecretKeySpec(g(L, str, cArr, 32), "AES"), algorithmParameters);
                return cipher.doFinal(bArr);
            } catch (IOException e10) {
                throw e10;
            } catch (Exception e11) {
                throw new IOException(e11.toString());
            }
        } else {
            throw new IOException("BCFKS KeyStore cannot recognize protection algorithm.");
        }
    }

    private Date f(dn.f fVar, Date date) {
        try {
            return fVar.K().c0();
        } catch (ParseException unused) {
            return date;
        }
    }

    private byte[] g(m mVar, String str, char[] cArr, int i10) throws IOException {
        byte[] a10 = c0.a(cArr);
        byte[] a11 = c0.a(str.toCharArray());
        if (org.bouncycastle.asn1.misc.c.M.T(mVar.J())) {
            org.bouncycastle.asn1.misc.f L = org.bouncycastle.asn1.misc.f.L(mVar.L());
            if (L.Q() != null) {
                i10 = L.Q().intValue();
            } else if (i10 == -1) {
                throw new IOException("no keyLength found in ScryptParams");
            }
            return n0.i(org.bouncycastle.util.a.B(a10, a11), L.T(), L.K().intValue(), L.J().intValue(), L.J().intValue(), i10);
        } else if (mVar.J().T(s.f96867z5)) {
            q J = q.J(mVar.L());
            if (J.L() != null) {
                i10 = J.L().intValue();
            } else if (i10 == -1) {
                throw new IOException("no keyLength found in PBKDF2Params");
            }
            if (J.Q().J().T(s.O5)) {
                j0 j0Var = new j0(new h0());
                j0Var.j(org.bouncycastle.util.a.B(a10, a11), J.S(), J.K().intValue());
                return ((n1) j0Var.e(i10 * 8)).a();
            } else if (J.Q().J().T(org.bouncycastle.asn1.nist.d.f96612r)) {
                j0 j0Var2 = new j0(new g0(512));
                j0Var2.j(org.bouncycastle.util.a.B(a10, a11), J.S(), J.K().intValue());
                return ((n1) j0Var2.e(i10 * 8)).a();
            } else {
                throw new IOException("BCFKS KeyStore: unrecognized MAC PBKD PRF: " + J.Q().J());
            }
        } else {
            throw new IOException("BCFKS KeyStore: unrecognized MAC PBKD.");
        }
    }

    private m h(y yVar, int i10) {
        byte[] bArr = new byte[64];
        l().nextBytes(bArr);
        y yVar2 = s.f96867z5;
        if (yVar2.T(yVar)) {
            return new m(yVar2, new q(bArr, 51200, i10, new org.bouncycastle.asn1.x509.b(s.O5, d2.f96091b)));
        }
        throw new IllegalStateException("unknown derivation algorithm: " + yVar);
    }

    private m i(m mVar, int i10) {
        y yVar = org.bouncycastle.asn1.misc.c.M;
        boolean T = yVar.T(mVar.J());
        org.bouncycastle.asn1.h L = mVar.L();
        if (T) {
            org.bouncycastle.asn1.misc.f L2 = org.bouncycastle.asn1.misc.f.L(L);
            byte[] bArr = new byte[L2.T().length];
            l().nextBytes(bArr);
            return new m(yVar, new org.bouncycastle.asn1.misc.f(bArr, L2.K(), L2.J(), L2.S(), BigInteger.valueOf((long) i10)));
        }
        q J = q.J(L);
        byte[] bArr2 = new byte[J.S().length];
        l().nextBytes(bArr2);
        return new m(s.f96867z5, new q(bArr2, J.K().intValue(), i10, J.Q()));
    }

    private m j(org.bouncycastle.crypto.util.j jVar, int i10) {
        y yVar = org.bouncycastle.asn1.misc.c.M;
        if (yVar.T(jVar.a())) {
            org.bouncycastle.crypto.util.q qVar = (org.bouncycastle.crypto.util.q) jVar;
            byte[] bArr = new byte[qVar.e()];
            l().nextBytes(bArr);
            return new m(yVar, new org.bouncycastle.asn1.misc.f(bArr, qVar.c(), qVar.b(), qVar.d(), i10));
        }
        org.bouncycastle.crypto.util.i iVar = (org.bouncycastle.crypto.util.i) jVar;
        byte[] bArr2 = new byte[iVar.d()];
        l().nextBytes(bArr2);
        return new m(s.f96867z5, new q(bArr2, iVar.b(), i10, iVar.c()));
    }

    private org.bouncycastle.asn1.x509.b k(Key key, BCFKSLoadStoreParameter.SignatureAlgorithm signatureAlgorithm) throws IOException {
        if (key == null) {
            return null;
        }
        if (key instanceof to.b) {
            if (signatureAlgorithm == BCFKSLoadStoreParameter.SignatureAlgorithm.SHA512withECDSA) {
                return new org.bouncycastle.asn1.x509.b(r.Z8);
            }
            if (signatureAlgorithm == BCFKSLoadStoreParameter.SignatureAlgorithm.SHA3_512withECDSA) {
                return new org.bouncycastle.asn1.x509.b(org.bouncycastle.asn1.nist.d.f96599i0);
            }
        }
        if (key instanceof DSAKey) {
            if (signatureAlgorithm == BCFKSLoadStoreParameter.SignatureAlgorithm.SHA512withDSA) {
                return new org.bouncycastle.asn1.x509.b(org.bouncycastle.asn1.nist.d.f96583a0);
            }
            if (signatureAlgorithm == BCFKSLoadStoreParameter.SignatureAlgorithm.SHA3_512withDSA) {
                return new org.bouncycastle.asn1.x509.b(org.bouncycastle.asn1.nist.d.f96591e0);
            }
        }
        if (key instanceof RSAKey) {
            if (signatureAlgorithm == BCFKSLoadStoreParameter.SignatureAlgorithm.SHA512withRSA) {
                return new org.bouncycastle.asn1.x509.b(s.f96825l5, d2.f96091b);
            }
            if (signatureAlgorithm == BCFKSLoadStoreParameter.SignatureAlgorithm.SHA3_512withRSA) {
                return new org.bouncycastle.asn1.x509.b(org.bouncycastle.asn1.nist.d.f96607m0, d2.f96091b);
            }
        }
        throw new IOException("unknown signature algorithm");
    }

    private SecureRandom l() {
        return n.f();
    }

    private dn.b m(org.bouncycastle.asn1.x509.b bVar, char[] cArr) throws IOException, NoSuchAlgorithmException {
        dn.f[] fVarArr = (dn.f[]) this.f99197d.values().toArray(new dn.f[this.f99197d.size()]);
        m i10 = i(this.f99200g, 32);
        if (cArr == null) {
            cArr = new char[0];
        }
        byte[] g10 = g(i10, "STORE_ENCRYPTION", cArr, 32);
        dn.i iVar = new dn.i(bVar, this.f99202i, this.f99203j, new dn.g(fVarArr), (String) null);
        try {
            y yVar = this.f99204k;
            y yVar2 = org.bouncycastle.asn1.nist.d.T;
            if (yVar.T(yVar2)) {
                Cipher b10 = b("AES/CCM/NoPadding", g10);
                return new dn.b(new org.bouncycastle.asn1.x509.b(s.f96864y5, new p(i10, new k(yVar2, lo.a.K(b10.getParameters().getEncoded())))), b10.doFinal(iVar.getEncoded()));
            }
            return new dn.b(new org.bouncycastle.asn1.x509.b(s.f96864y5, new p(i10, new k(org.bouncycastle.asn1.nist.d.U))), b("AESKWP", g10).doFinal(iVar.getEncoded()));
        } catch (NoSuchPaddingException e10) {
            throw new NoSuchAlgorithmException(e10.toString());
        } catch (BadPaddingException e11) {
            throw new IOException(e11.toString());
        } catch (IllegalBlockSizeException e12) {
            throw new IOException(e12.toString());
        } catch (InvalidKeyException e13) {
            throw new IOException(e13.toString());
        } catch (NoSuchProviderException e14) {
            throw new IOException(e14.toString());
        }
    }

    private static String n(y yVar) {
        String str = f99188m.get(yVar);
        return str != null ? str : yVar.d0();
    }

    private boolean o(org.bouncycastle.crypto.util.j jVar, m mVar) {
        if (!jVar.a().T(mVar.J())) {
            return false;
        }
        if (org.bouncycastle.asn1.misc.c.M.T(mVar.J())) {
            if (!(jVar instanceof org.bouncycastle.crypto.util.q)) {
                return false;
            }
            org.bouncycastle.crypto.util.q qVar = (org.bouncycastle.crypto.util.q) jVar;
            org.bouncycastle.asn1.misc.f L = org.bouncycastle.asn1.misc.f.L(mVar.L());
            return qVar.e() == L.T().length && qVar.b() == L.J().intValue() && qVar.c() == L.K().intValue() && qVar.d() == L.S().intValue();
        } else if (!(jVar instanceof org.bouncycastle.crypto.util.i)) {
            return false;
        } else {
            org.bouncycastle.crypto.util.i iVar = (org.bouncycastle.crypto.util.i) jVar;
            q J = q.J(mVar.L());
            return iVar.d() == J.S().length && iVar.b() == J.K().intValue();
        }
    }

    private void p(byte[] bArr, dn.k kVar, char[] cArr) throws NoSuchAlgorithmException, IOException, NoSuchProviderException {
        if (!org.bouncycastle.util.a.I(a(bArr, kVar.L(), kVar.Q(), cArr), kVar.K())) {
            throw new IOException("BCFKS KeyStore corrupted: MAC calculation failed");
        }
    }

    private void q(org.bouncycastle.asn1.h hVar, dn.m mVar, PublicKey publicKey) throws GeneralSecurityException, IOException {
        Signature a10 = this.f99196c.a(mVar.Q().J().d0());
        a10.initVerify(publicKey);
        a10.update(hVar.o().G(org.bouncycastle.asn1.j.f96487a));
        if (!a10.verify(mVar.L().d0())) {
            throw new IOException("BCFKS KeyStore corrupted: signature calculation failed");
        }
    }

    public Enumeration<String> engineAliases() {
        return new a(new HashSet(this.f99197d.keySet()).iterator());
    }

    public boolean engineContainsAlias(String str) {
        if (str != null) {
            return this.f99197d.containsKey(str);
        }
        throw new NullPointerException("alias value is null");
    }

    public void engineDeleteEntry(String str) throws KeyStoreException {
        if (this.f99197d.get(str) != null) {
            this.f99198e.remove(str);
            this.f99197d.remove(str);
            this.f99203j = new Date();
        }
    }

    public Certificate engineGetCertificate(String str) {
        dn.f fVar = this.f99197d.get(str);
        if (fVar == null) {
            return null;
        }
        if (fVar.V().equals(f99190o) || fVar.V().equals(f99192q)) {
            return d(dn.c.L(fVar.L()).J()[0]);
        }
        if (fVar.V().equals(f99189n)) {
            return d(fVar.L());
        }
        return null;
    }

    public String engineGetCertificateAlias(Certificate certificate) {
        if (certificate == null) {
            return null;
        }
        try {
            byte[] encoded = certificate.getEncoded();
            for (String next : this.f99197d.keySet()) {
                dn.f fVar = this.f99197d.get(next);
                if (fVar.V().equals(f99189n)) {
                    if (org.bouncycastle.util.a.g(fVar.L(), encoded)) {
                        return next;
                    }
                } else if (fVar.V().equals(f99190o) || fVar.V().equals(f99192q)) {
                    try {
                        if (org.bouncycastle.util.a.g(dn.c.L(fVar.L()).J()[0].o().getEncoded(), encoded)) {
                            return next;
                        }
                    } catch (IOException unused) {
                        continue;
                    }
                }
            }
        } catch (CertificateEncodingException unused2) {
        }
        return null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: java.security.cert.X509Certificate[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.security.cert.Certificate[] engineGetCertificateChain(java.lang.String r5) {
        /*
            r4 = this;
            java.util.Map<java.lang.String, dn.f> r0 = r4.f99197d
            java.lang.Object r5 = r0.get(r5)
            dn.f r5 = (dn.f) r5
            if (r5 == 0) goto L_0x0040
            java.math.BigInteger r0 = r5.V()
            java.math.BigInteger r1 = f99190o
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0022
            java.math.BigInteger r0 = r5.V()
            java.math.BigInteger r1 = f99192q
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0040
        L_0x0022:
            byte[] r5 = r5.L()
            dn.c r5 = dn.c.L(r5)
            org.bouncycastle.asn1.x509.o[] r5 = r5.J()
            int r0 = r5.length
            java.security.cert.X509Certificate[] r1 = new java.security.cert.X509Certificate[r0]
            r2 = 0
        L_0x0032:
            if (r2 == r0) goto L_0x003f
            r3 = r5[r2]
            java.security.cert.Certificate r3 = r4.d(r3)
            r1[r2] = r3
            int r2 = r2 + 1
            goto L_0x0032
        L_0x003f:
            return r1
        L_0x0040:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi.engineGetCertificateChain(java.lang.String):java.security.cert.Certificate[]");
    }

    public Date engineGetCreationDate(String str) {
        dn.f fVar = this.f99197d.get(str);
        if (fVar == null) {
            return null;
        }
        try {
            return fVar.T().c0();
        } catch (ParseException unused) {
            return new Date();
        }
    }

    public Key engineGetKey(String str, char[] cArr) throws NoSuchAlgorithmException, UnrecoverableKeyException {
        dn.f fVar = this.f99197d.get(str);
        if (fVar == null) {
            return null;
        }
        if (fVar.V().equals(f99190o) || fVar.V().equals(f99192q)) {
            PrivateKey privateKey = this.f99198e.get(str);
            if (privateKey != null) {
                return privateKey;
            }
            org.bouncycastle.asn1.pkcs.j L = org.bouncycastle.asn1.pkcs.j.L(dn.c.L(fVar.L()).K());
            try {
                u K = u.K(e("PRIVATE_KEY_ENCRYPTION", L.K(), cArr, L.J()));
                PrivateKey generatePrivate = this.f99196c.b(n(K.S().J())).generatePrivate(new PKCS8EncodedKeySpec(K.getEncoded()));
                this.f99198e.put(str, generatePrivate);
                return generatePrivate;
            } catch (Exception e10) {
                throw new UnrecoverableKeyException("BCFKS KeyStore unable to recover private key (" + str + "): " + e10.getMessage());
            }
        } else if (fVar.V().equals(f99191p) || fVar.V().equals(f99193r)) {
            dn.d K2 = dn.d.K(fVar.L());
            try {
                l J = l.J(e("SECRET_KEY_ENCRYPTION", K2.L(), cArr, K2.J()));
                return this.f99196c.m(J.K().d0()).generateSecret(new SecretKeySpec(J.L(), J.K().d0()));
            } catch (Exception e11) {
                throw new UnrecoverableKeyException("BCFKS KeyStore unable to recover secret key (" + str + "): " + e11.getMessage());
            }
        } else {
            throw new UnrecoverableKeyException("BCFKS KeyStore unable to recover secret key (" + str + "): type not recognized");
        }
    }

    public boolean engineIsCertificateEntry(String str) {
        dn.f fVar = this.f99197d.get(str);
        if (fVar != null) {
            return fVar.V().equals(f99189n);
        }
        return false;
    }

    public boolean engineIsKeyEntry(String str) {
        dn.f fVar = this.f99197d.get(str);
        if (fVar == null) {
            return false;
        }
        BigInteger V = fVar.V();
        return V.equals(f99190o) || V.equals(f99191p) || V.equals(f99192q) || V.equals(f99193r);
    }

    public void engineLoad(InputStream inputStream, char[] cArr) throws IOException, NoSuchAlgorithmException, CertificateException {
        org.bouncycastle.asn1.x509.b bVar;
        dn.i iVar;
        org.bouncycastle.asn1.h L;
        PublicKey publicKey;
        this.f99197d.clear();
        this.f99198e.clear();
        this.f99202i = null;
        this.f99203j = null;
        this.f99199f = null;
        if (inputStream == null) {
            Date date = new Date();
            this.f99202i = date;
            this.f99203j = date;
            this.f99194a = null;
            this.f99195b = null;
            this.f99199f = new org.bouncycastle.asn1.x509.b(s.O5, d2.f96091b);
            this.f99200g = h(s.f96867z5, 64);
            return;
        }
        try {
            dn.h J = dn.h.J(new org.bouncycastle.asn1.s(inputStream).r());
            dn.j K = J.K();
            if (K.L() == 0) {
                dn.k J2 = dn.k.J(K.K());
                this.f99199f = J2.L();
                this.f99200g = J2.Q();
                bVar = this.f99199f;
                try {
                    p(J.L().o().getEncoded(), J2, cArr);
                } catch (NoSuchProviderException e10) {
                    throw new IOException(e10.getMessage());
                }
            } else if (K.L() == 1) {
                dn.m K2 = dn.m.K(K.K());
                bVar = K2.Q();
                try {
                    o[] J3 = K2.J();
                    if (this.f99195b == null) {
                        L = J.L();
                        publicKey = this.f99194a;
                    } else if (J3 != null) {
                        CertificateFactory l10 = this.f99196c.l("X.509");
                        int length = J3.length;
                        X509Certificate[] x509CertificateArr = new X509Certificate[length];
                        for (int i10 = 0; i10 != length; i10++) {
                            x509CertificateArr[i10] = (X509Certificate) l10.generateCertificate(new ByteArrayInputStream(J3[i10].getEncoded()));
                        }
                        if (this.f99195b.a(x509CertificateArr)) {
                            L = J.L();
                            publicKey = x509CertificateArr[0].getPublicKey();
                        } else {
                            throw new IOException("certificate chain in key store signature not valid");
                        }
                    } else {
                        throw new IOException("validator specified but no certifcates in store");
                    }
                    q(L, K2, publicKey);
                } catch (GeneralSecurityException e11) {
                    throw new IOException("error verifying signature: " + e11.getMessage(), e11);
                }
            } else {
                throw new IOException("BCFKS KeyStore unable to recognize integrity check.");
            }
            org.bouncycastle.asn1.h L2 = J.L();
            if (L2 instanceof dn.b) {
                dn.b bVar2 = (dn.b) L2;
                iVar = dn.i.L(e("STORE_ENCRYPTION", bVar2.K(), cArr, bVar2.J().b0()));
            } else {
                iVar = dn.i.L(L2);
            }
            try {
                this.f99202i = iVar.K().c0();
                this.f99203j = iVar.S().c0();
                if (iVar.Q().equals(bVar)) {
                    Iterator<org.bouncycastle.asn1.h> it2 = iVar.T().iterator();
                    while (it2.hasNext()) {
                        dn.f S = dn.f.S(it2.next());
                        this.f99197d.put(S.Q(), S);
                    }
                    return;
                }
                throw new IOException("BCFKS KeyStore storeData integrity algorithm does not match store integrity algorithm.");
            } catch (ParseException unused) {
                throw new IOException("BCFKS KeyStore unable to parse store data information.");
            }
        } catch (Exception e12) {
            throw new IOException(e12.getMessage());
        }
    }

    public void engineLoad(KeyStore.LoadStoreParameter loadStoreParameter) throws CertificateException, NoSuchAlgorithmException, IOException {
        if (loadStoreParameter == null) {
            engineLoad((InputStream) null, (char[]) null);
        } else if (loadStoreParameter instanceof BCFKSLoadStoreParameter) {
            BCFKSLoadStoreParameter bCFKSLoadStoreParameter = (BCFKSLoadStoreParameter) loadStoreParameter;
            char[] a10 = org.bouncycastle.jcajce.provider.keystore.util.c.a(bCFKSLoadStoreParameter);
            this.f99200g = j(bCFKSLoadStoreParameter.g(), 64);
            this.f99204k = bCFKSLoadStoreParameter.e() == BCFKSLoadStoreParameter.EncryptionAlgorithm.AES256_CCM ? org.bouncycastle.asn1.nist.d.T : org.bouncycastle.asn1.nist.d.U;
            this.f99199f = bCFKSLoadStoreParameter.f() == BCFKSLoadStoreParameter.MacAlgorithm.HmacSHA512 ? new org.bouncycastle.asn1.x509.b(s.O5, d2.f96091b) : new org.bouncycastle.asn1.x509.b(org.bouncycastle.asn1.nist.d.f96612r, d2.f96091b);
            this.f99194a = (PublicKey) bCFKSLoadStoreParameter.i();
            this.f99195b = bCFKSLoadStoreParameter.c();
            this.f99201h = k(this.f99194a, bCFKSLoadStoreParameter.h());
            y yVar = this.f99204k;
            InputStream a11 = bCFKSLoadStoreParameter.a();
            engineLoad(a11, a10);
            if (a11 == null) {
                return;
            }
            if (!o(bCFKSLoadStoreParameter.g(), this.f99200g) || !yVar.T(this.f99204k)) {
                throw new IOException("configuration parameters do not match existing store");
            }
        } else if (loadStoreParameter instanceof org.bouncycastle.jcajce.b) {
            engineLoad(((org.bouncycastle.jcajce.b) loadStoreParameter).a(), org.bouncycastle.jcajce.provider.keystore.util.c.a(loadStoreParameter));
        } else {
            throw new IllegalArgumentException("no support for 'parameter' of type " + loadStoreParameter.getClass().getName());
        }
    }

    public void engineSetCertificateEntry(String str, Certificate certificate) throws KeyStoreException {
        Date date;
        dn.f fVar = this.f99197d.get(str);
        Date date2 = new Date();
        if (fVar == null) {
            date = date2;
        } else if (fVar.V().equals(f99189n)) {
            date = f(fVar, date2);
        } else {
            throw new KeyStoreException("BCFKS KeyStore already has a key entry with alias " + str);
        }
        try {
            this.f99197d.put(str, new dn.f(f99189n, str, date, date2, certificate.getEncoded(), (String) null));
            this.f99203j = date2;
        } catch (CertificateEncodingException e10) {
            throw new ExtKeyStoreException("BCFKS KeyStore unable to handle certificate: " + e10.getMessage(), e10);
        }
    }

    public void engineSetKeyEntry(String str, Key key, char[] cArr, Certificate[] certificateArr) throws KeyStoreException {
        l lVar;
        dn.d dVar;
        org.bouncycastle.asn1.pkcs.j jVar;
        Date date = new Date();
        dn.f fVar = this.f99197d.get(str);
        Date f10 = fVar != null ? f(fVar, date) : date;
        this.f99198e.remove(str);
        if (key instanceof PrivateKey) {
            if (certificateArr != null) {
                try {
                    byte[] encoded = key.getEncoded();
                    m h10 = h(s.f96867z5, 32);
                    if (cArr == null) {
                        cArr = new char[0];
                    }
                    byte[] g10 = g(h10, "PRIVATE_KEY_ENCRYPTION", cArr, 32);
                    y yVar = this.f99204k;
                    y yVar2 = org.bouncycastle.asn1.nist.d.T;
                    if (yVar.T(yVar2)) {
                        Cipher b10 = b("AES/CCM/NoPadding", g10);
                        jVar = new org.bouncycastle.asn1.pkcs.j(new org.bouncycastle.asn1.x509.b(s.f96864y5, new p(h10, new k(yVar2, lo.a.K(b10.getParameters().getEncoded())))), b10.doFinal(encoded));
                    } else {
                        jVar = new org.bouncycastle.asn1.pkcs.j(new org.bouncycastle.asn1.x509.b(s.f96864y5, new p(h10, new k(org.bouncycastle.asn1.nist.d.U))), b("AESKWP", g10).doFinal(encoded));
                    }
                    this.f99197d.put(str, new dn.f(f99190o, str, f10, date, c(jVar, certificateArr).getEncoded(), (String) null));
                } catch (Exception e10) {
                    throw new ExtKeyStoreException("BCFKS KeyStore exception storing private key: " + e10.toString(), e10);
                }
            } else {
                throw new KeyStoreException("BCFKS KeyStore requires a certificate chain for private key storage.");
            }
        } else if (!(key instanceof SecretKey)) {
            throw new KeyStoreException("BCFKS KeyStore unable to recognize key.");
        } else if (certificateArr == null) {
            try {
                byte[] encoded2 = key.getEncoded();
                m h11 = h(s.f96867z5, 32);
                if (cArr == null) {
                    cArr = new char[0];
                }
                byte[] g11 = g(h11, "SECRET_KEY_ENCRYPTION", cArr, 32);
                String o10 = Strings.o(key.getAlgorithm());
                if (o10.indexOf("AES") > -1) {
                    lVar = new l(org.bouncycastle.asn1.nist.d.f96617w, encoded2);
                } else {
                    Map<String, y> map = f99187l;
                    y yVar3 = map.get(o10);
                    if (yVar3 != null) {
                        lVar = new l(yVar3, encoded2);
                    } else {
                        y yVar4 = map.get(o10 + com.alibaba.android.arouter.utils.b.f17338h + (encoded2.length * 8));
                        if (yVar4 != null) {
                            lVar = new l(yVar4, encoded2);
                        } else {
                            throw new KeyStoreException("BCFKS KeyStore cannot recognize secret key (" + o10 + ") for storage.");
                        }
                    }
                }
                y yVar5 = this.f99204k;
                y yVar6 = org.bouncycastle.asn1.nist.d.T;
                if (yVar5.T(yVar6)) {
                    Cipher b11 = b("AES/CCM/NoPadding", g11);
                    dVar = new dn.d(new org.bouncycastle.asn1.x509.b(s.f96864y5, new p(h11, new k(yVar6, lo.a.K(b11.getParameters().getEncoded())))), b11.doFinal(lVar.getEncoded()));
                } else {
                    dVar = new dn.d(new org.bouncycastle.asn1.x509.b(s.f96864y5, new p(h11, new k(org.bouncycastle.asn1.nist.d.U))), b("AESKWP", g11).doFinal(lVar.getEncoded()));
                }
                this.f99197d.put(str, new dn.f(f99191p, str, f10, date, dVar.getEncoded(), (String) null));
            } catch (Exception e11) {
                throw new ExtKeyStoreException("BCFKS KeyStore exception storing private key: " + e11.toString(), e11);
            }
        } else {
            throw new KeyStoreException("BCFKS KeyStore cannot store certificate chain with secret key.");
        }
        this.f99203j = date;
    }

    public void engineSetKeyEntry(String str, byte[] bArr, Certificate[] certificateArr) throws KeyStoreException {
        Date date = new Date();
        dn.f fVar = this.f99197d.get(str);
        Date f10 = fVar != null ? f(fVar, date) : date;
        if (certificateArr != null) {
            try {
                org.bouncycastle.asn1.pkcs.j L = org.bouncycastle.asn1.pkcs.j.L(bArr);
                try {
                    this.f99198e.remove(str);
                    this.f99197d.put(str, new dn.f(f99192q, str, f10, date, c(L, certificateArr).getEncoded(), (String) null));
                } catch (Exception e10) {
                    throw new ExtKeyStoreException("BCFKS KeyStore exception storing protected private key: " + e10.toString(), e10);
                }
            } catch (Exception e11) {
                throw new ExtKeyStoreException("BCFKS KeyStore private key encoding must be an EncryptedPrivateKeyInfo.", e11);
            }
        } else {
            try {
                this.f99197d.put(str, new dn.f(f99193r, str, f10, date, bArr, (String) null));
            } catch (Exception e12) {
                throw new ExtKeyStoreException("BCFKS KeyStore exception storing protected private key: " + e12.toString(), e12);
            }
        }
        this.f99203j = date;
    }

    public int engineSize() {
        return this.f99197d.size();
    }

    public void engineStore(OutputStream outputStream, char[] cArr) throws IOException, NoSuchAlgorithmException, CertificateException {
        m mVar;
        BigInteger bigInteger;
        if (this.f99202i != null) {
            dn.b m10 = m(this.f99199f, cArr);
            if (org.bouncycastle.asn1.misc.c.M.T(this.f99200g.J())) {
                org.bouncycastle.asn1.misc.f L = org.bouncycastle.asn1.misc.f.L(this.f99200g.L());
                mVar = this.f99200g;
                bigInteger = L.Q();
            } else {
                q J = q.J(this.f99200g.L());
                mVar = this.f99200g;
                bigInteger = J.L();
            }
            this.f99200g = i(mVar, bigInteger.intValue());
            try {
                outputStream.write(new dn.h(m10, new dn.j(new dn.k(this.f99199f, this.f99200g, a(m10.getEncoded(), this.f99199f, this.f99200g, cArr)))).getEncoded());
                outputStream.flush();
            } catch (NoSuchProviderException e10) {
                throw new IOException("cannot calculate mac: " + e10.getMessage());
            }
        } else {
            throw new IOException("KeyStore not initialized");
        }
    }

    public void engineStore(KeyStore.LoadStoreParameter loadStoreParameter) throws CertificateException, NoSuchAlgorithmException, IOException {
        dn.m mVar;
        if (loadStoreParameter == null) {
            throw new IllegalArgumentException("'parameter' arg cannot be null");
        } else if (loadStoreParameter instanceof org.bouncycastle.jcajce.a) {
            org.bouncycastle.jcajce.a aVar = (org.bouncycastle.jcajce.a) loadStoreParameter;
            char[] a10 = org.bouncycastle.jcajce.provider.keystore.util.c.a(loadStoreParameter);
            this.f99200g = j(aVar.b(), 64);
            engineStore(aVar.a(), a10);
        } else if (loadStoreParameter instanceof BCFKSLoadStoreParameter) {
            BCFKSLoadStoreParameter bCFKSLoadStoreParameter = (BCFKSLoadStoreParameter) loadStoreParameter;
            if (bCFKSLoadStoreParameter.i() != null) {
                this.f99201h = k(bCFKSLoadStoreParameter.i(), bCFKSLoadStoreParameter.h());
                this.f99200g = j(bCFKSLoadStoreParameter.g(), 64);
                this.f99204k = bCFKSLoadStoreParameter.e() == BCFKSLoadStoreParameter.EncryptionAlgorithm.AES256_CCM ? org.bouncycastle.asn1.nist.d.T : org.bouncycastle.asn1.nist.d.U;
                this.f99199f = bCFKSLoadStoreParameter.f() == BCFKSLoadStoreParameter.MacAlgorithm.HmacSHA512 ? new org.bouncycastle.asn1.x509.b(s.O5, d2.f96091b) : new org.bouncycastle.asn1.x509.b(org.bouncycastle.asn1.nist.d.f96612r, d2.f96091b);
                dn.b m10 = m(this.f99201h, org.bouncycastle.jcajce.provider.keystore.util.c.a(bCFKSLoadStoreParameter));
                try {
                    Signature a11 = this.f99196c.a(this.f99201h.J().d0());
                    a11.initSign((PrivateKey) bCFKSLoadStoreParameter.i());
                    a11.update(m10.getEncoded());
                    X509Certificate[] d10 = bCFKSLoadStoreParameter.d();
                    if (d10 != null) {
                        int length = d10.length;
                        o[] oVarArr = new o[length];
                        for (int i10 = 0; i10 != length; i10++) {
                            oVarArr[i10] = o.K(d10[i10].getEncoded());
                        }
                        mVar = new dn.m(this.f99201h, oVarArr, a11.sign());
                    } else {
                        mVar = new dn.m(this.f99201h, a11.sign());
                    }
                    bCFKSLoadStoreParameter.b().write(new dn.h(m10, new dn.j(mVar)).getEncoded());
                    bCFKSLoadStoreParameter.b().flush();
                } catch (GeneralSecurityException e10) {
                    throw new IOException("error creating signature: " + e10.getMessage(), e10);
                }
            } else {
                char[] a12 = org.bouncycastle.jcajce.provider.keystore.util.c.a(bCFKSLoadStoreParameter);
                this.f99200g = j(bCFKSLoadStoreParameter.g(), 64);
                this.f99204k = bCFKSLoadStoreParameter.e() == BCFKSLoadStoreParameter.EncryptionAlgorithm.AES256_CCM ? org.bouncycastle.asn1.nist.d.T : org.bouncycastle.asn1.nist.d.U;
                this.f99199f = bCFKSLoadStoreParameter.f() == BCFKSLoadStoreParameter.MacAlgorithm.HmacSHA512 ? new org.bouncycastle.asn1.x509.b(s.O5, d2.f96091b) : new org.bouncycastle.asn1.x509.b(org.bouncycastle.asn1.nist.d.f96612r, d2.f96091b);
                engineStore(bCFKSLoadStoreParameter.b(), a12);
            }
        } else if (loadStoreParameter instanceof org.bouncycastle.jcajce.b) {
            engineStore(((org.bouncycastle.jcajce.b) loadStoreParameter).b(), org.bouncycastle.jcajce.provider.keystore.util.c.a(loadStoreParameter));
        } else {
            throw new IllegalArgumentException("no support for 'parameter' of type " + loadStoreParameter.getClass().getName());
        }
    }
}
