package org.bouncycastle.jce.provider;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.IOException;
import java.security.AccessController;
import java.security.PrivateKey;
import java.security.PrivilegedAction;
import java.security.Provider;
import java.security.PublicKey;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.codec.digest.f;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.y;
import org.bouncycastle.jcajce.provider.symmetric.util.i;
import org.bouncycastle.pqc.jcajce.provider.sphincs.b;
import org.bouncycastle.pqc.jcajce.provider.xmss.d;
import qo.c;
import yo.g;

public final class BouncyCastleProvider extends Provider implements qo.a {
    private static final String[] ASYMMETRIC_CIPHERS = {"DSA", "DH", "EC", "RSA", "GOST", "ECGOST", "ElGamal", "DSTU4145", "GM", "EdEC"};
    private static final String[] ASYMMETRIC_GENERIC = {"X509", "IES", "COMPOSITE"};
    private static final String ASYMMETRIC_PACKAGE = "org.bouncycastle.jcajce.provider.asymmetric.";
    public static final c CONFIGURATION = new a();
    private static final String[] DIGESTS = {"GOST3411", "Keccak", f.f94466a, "MD4", "MD5", "SHA1", "RIPEMD128", "RIPEMD160", "RIPEMD256", "RIPEMD320", "SHA224", "SHA256", "SHA384", "SHA512", "SHA3", "Skein", "SM3", "Tiger", "Whirlpool", "Blake2b", "Blake2s", "DSTU7564", "Haraka"};
    private static final String DIGEST_PACKAGE = "org.bouncycastle.jcajce.provider.digest.";
    private static final String[] KEYSTORES = {PROVIDER_NAME, "BCFKS", "PKCS12"};
    private static final String KEYSTORE_PACKAGE = "org.bouncycastle.jcajce.provider.keystore.";
    public static final String PROVIDER_NAME = "BC";
    private static final String[] SECURE_RANDOMS = {"DRBG"};
    private static final String SECURE_RANDOM_PACKAGE = "org.bouncycastle.jcajce.provider.drbg.";
    private static final String[] SYMMETRIC_CIPHERS = {"AES", "ARC4", "ARIA", "Blowfish", "Camellia", "CAST5", "CAST6", "ChaCha", "DES", "DESede", "GOST28147", "Grainv1", "Grain128", "HC128", "HC256", "IDEA", "Noekeon", "RC2", "RC5", "RC6", "Rijndael", "Salsa20", "SEED", "Serpent", "Shacal2", "Skipjack", "SM4", "TEA", "Twofish", "Threefish", "VMPC", "VMPCKSA3", "XTEA", "XSalsa20", "OpenSSLPBKDF", "DSTU7624", "GOST3412_2015", "Zuc"};
    private static final String[] SYMMETRIC_GENERIC = {"PBEPBKDF1", "PBEPBKDF2", "PBEPKCS12", "TLSKDF", "SCRYPT"};
    private static final String[] SYMMETRIC_MACS = {"SipHash", "SipHash128", "Poly1305"};
    private static final String SYMMETRIC_PACKAGE = "org.bouncycastle.jcajce.provider.symmetric.";
    private static String info = "BouncyCastle Security Provider v1.70";
    private static final Map keyInfoConverters = new HashMap();
    private static final Class revChkClass = i.a(BouncyCastleProvider.class, "java.security.cert.PKIXRevocationChecker");

    class a implements PrivilegedAction {
        a() {
        }

        public Object run() {
            BouncyCastleProvider.this.setup();
            return null;
        }
    }

    public BouncyCastleProvider() {
        super(PROVIDER_NAME, 1.7d, info);
        AccessController.doPrivileged(new a());
    }

    private static org.bouncycastle.jcajce.provider.util.c getAsymmetricKeyInfoConverter(y yVar) {
        org.bouncycastle.jcajce.provider.util.c cVar;
        Map map = keyInfoConverters;
        synchronized (map) {
            cVar = (org.bouncycastle.jcajce.provider.util.c) map.get(yVar);
        }
        return cVar;
    }

    public static PrivateKey getPrivateKey(u uVar) throws IOException {
        org.bouncycastle.jcajce.provider.util.c asymmetricKeyInfoConverter = getAsymmetricKeyInfoConverter(uVar.S().J());
        if (asymmetricKeyInfoConverter == null) {
            return null;
        }
        return asymmetricKeyInfoConverter.a(uVar);
    }

    public static PublicKey getPublicKey(c1 c1Var) throws IOException {
        org.bouncycastle.jcajce.provider.util.c asymmetricKeyInfoConverter = getAsymmetricKeyInfoConverter(c1Var.J().J());
        if (asymmetricKeyInfoConverter == null) {
            return null;
        }
        return asymmetricKeyInfoConverter.b(c1Var);
    }

    private void loadAlgorithms(String str, String[] strArr) {
        for (int i10 = 0; i10 != strArr.length; i10++) {
            Class a10 = i.a(BouncyCastleProvider.class, str + strArr[i10] + "$Mappings");
            if (a10 != null) {
                try {
                    ((org.bouncycastle.jcajce.provider.util.a) a10.newInstance()).a(this);
                } catch (Exception e10) {
                    throw new InternalError("cannot create instance of " + str + strArr[i10] + "$Mappings : " + e10);
                }
            }
        }
    }

    private void loadPQCKeys() {
        addKeyInfoConverter(g.f104523r, new b());
        addKeyInfoConverter(g.f104527v, new org.bouncycastle.pqc.jcajce.provider.newhope.b());
        addKeyInfoConverter(g.f104528w, new org.bouncycastle.pqc.jcajce.provider.xmss.b());
        addKeyInfoConverter(mn.a.f93015a, new org.bouncycastle.pqc.jcajce.provider.xmss.b());
        addKeyInfoConverter(g.F, new d());
        addKeyInfoConverter(mn.a.f93016b, new d());
        addKeyInfoConverter(g.f104518m, new org.bouncycastle.pqc.jcajce.provider.mceliece.f());
        addKeyInfoConverter(g.f104519n, new org.bouncycastle.pqc.jcajce.provider.mceliece.a());
        addKeyInfoConverter(g.f104506a, new org.bouncycastle.pqc.jcajce.provider.rainbow.a());
        addKeyInfoConverter(g.X, new org.bouncycastle.pqc.jcajce.provider.qtesla.c());
        addKeyInfoConverter(g.Y, new org.bouncycastle.pqc.jcajce.provider.qtesla.c());
        addKeyInfoConverter(s.J6, new org.bouncycastle.pqc.jcajce.provider.lms.b());
    }

    /* access modifiers changed from: private */
    public void setup() {
        String str;
        String str2;
        loadAlgorithms(DIGEST_PACKAGE, DIGESTS);
        loadAlgorithms(SYMMETRIC_PACKAGE, SYMMETRIC_GENERIC);
        loadAlgorithms(SYMMETRIC_PACKAGE, SYMMETRIC_MACS);
        loadAlgorithms(SYMMETRIC_PACKAGE, SYMMETRIC_CIPHERS);
        loadAlgorithms(ASYMMETRIC_PACKAGE, ASYMMETRIC_GENERIC);
        loadAlgorithms(ASYMMETRIC_PACKAGE, ASYMMETRIC_CIPHERS);
        loadAlgorithms(KEYSTORE_PACKAGE, KEYSTORES);
        loadAlgorithms(SECURE_RANDOM_PACKAGE, SECURE_RANDOMS);
        loadPQCKeys();
        put("X509Store.CERTIFICATE/COLLECTION", "org.bouncycastle.jce.provider.X509StoreCertCollection");
        put("X509Store.ATTRIBUTECERTIFICATE/COLLECTION", "org.bouncycastle.jce.provider.X509StoreAttrCertCollection");
        put("X509Store.CRL/COLLECTION", "org.bouncycastle.jce.provider.X509StoreCRLCollection");
        put("X509Store.CERTIFICATEPAIR/COLLECTION", "org.bouncycastle.jce.provider.X509StoreCertPairCollection");
        put("X509Store.CERTIFICATE/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPCerts");
        put("X509Store.CRL/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPCRLs");
        put("X509Store.ATTRIBUTECERTIFICATE/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPAttrCerts");
        put("X509Store.CERTIFICATEPAIR/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPCertPairs");
        put("X509StreamParser.CERTIFICATE", "org.bouncycastle.jce.provider.X509CertParser");
        put("X509StreamParser.ATTRIBUTECERTIFICATE", "org.bouncycastle.jce.provider.X509AttrCertParser");
        put("X509StreamParser.CRL", "org.bouncycastle.jce.provider.X509CRLParser");
        put("X509StreamParser.CERTIFICATEPAIR", "org.bouncycastle.jce.provider.X509CertPairParser");
        put("Cipher.BROKENPBEWITHMD5ANDDES", "org.bouncycastle.jce.provider.BrokenJCEBlockCipher$BrokePBEWithMD5AndDES");
        put("Cipher.BROKENPBEWITHSHA1ANDDES", "org.bouncycastle.jce.provider.BrokenJCEBlockCipher$BrokePBEWithSHA1AndDES");
        put("Cipher.OLDPBEWITHSHAANDTWOFISH-CBC", "org.bouncycastle.jce.provider.BrokenJCEBlockCipher$OldPBEWithSHAAndTwofish");
        Class cls = revChkClass;
        put("CertPathValidator.RFC3281", "org.bouncycastle.jce.provider.PKIXAttrCertPathValidatorSpi");
        put("CertPathBuilder.RFC3281", "org.bouncycastle.jce.provider.PKIXAttrCertPathBuilderSpi");
        if (cls != null) {
            str2 = "org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi_8";
            put("CertPathValidator.RFC3280", str2);
            str = "org.bouncycastle.jce.provider.PKIXCertPathBuilderSpi_8";
        } else {
            str2 = "org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi";
            put("CertPathValidator.RFC3280", str2);
            str = "org.bouncycastle.jce.provider.PKIXCertPathBuilderSpi";
        }
        put("CertPathBuilder.RFC3280", str);
        put("CertPathValidator.PKIX", str2);
        put("CertPathBuilder.PKIX", str);
        put("CertStore.Collection", "org.bouncycastle.jce.provider.CertStoreCollectionSpi");
        put("CertStore.LDAP", "org.bouncycastle.jce.provider.X509LDAPCertStoreSpi");
        put("CertStore.Multi", "org.bouncycastle.jce.provider.MultiCertStoreSpi");
        put("Alg.Alias.CertStore.X509LDAP", "LDAP");
    }

    public void addAlgorithm(String str, String str2) {
        if (!containsKey(str)) {
            put(str, str2);
            return;
        }
        throw new IllegalStateException("duplicate provider key (" + str + ") found");
    }

    public void addAlgorithm(String str, y yVar, String str2) {
        addAlgorithm(str + com.alibaba.android.arouter.utils.b.f17338h + yVar, str2);
        addAlgorithm(str + ".OID." + yVar, str2);
    }

    public void addAttributes(String str, Map<String, String> map) {
        for (String next : map.keySet()) {
            String str2 = str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + next;
            if (!containsKey(str2)) {
                put(str2, map.get(next));
            } else {
                throw new IllegalStateException("duplicate provider attribute key (" + str2 + ") found");
            }
        }
    }

    public void addKeyInfoConverter(y yVar, org.bouncycastle.jcajce.provider.util.c cVar) {
        Map map = keyInfoConverters;
        synchronized (map) {
            map.put(yVar, cVar);
        }
    }

    public org.bouncycastle.jcajce.provider.util.c getKeyInfoConverter(y yVar) {
        return (org.bouncycastle.jcajce.provider.util.c) keyInfoConverters.get(yVar);
    }

    public boolean hasAlgorithm(String str, String str2) {
        if (!containsKey(str + com.alibaba.android.arouter.utils.b.f17338h + str2)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Alg.Alias.");
            sb2.append(str);
            sb2.append(com.alibaba.android.arouter.utils.b.f17338h);
            sb2.append(str2);
            return containsKey(sb2.toString());
        }
    }

    public void setParameter(String str, Object obj) {
        c cVar = CONFIGURATION;
        synchronized (cVar) {
            ((a) cVar).f(str, obj);
        }
    }
}
