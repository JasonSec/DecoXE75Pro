package io.netty.handler.ssl.util;

import java.math.BigInteger;
import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.Date;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.cert.jcajce.JcaX509CertificateConverter;
import org.bouncycastle.cert.jcajce.l;
import org.bouncycastle.operator.jcajce.b;

final class BouncyCastleSelfSignedCertGenerator {
    private static final Provider PROVIDER;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("org.bouncycastle.jce.provider.BouncyCastleProvider");
        } catch (ClassNotFoundException unused) {
            try {
                cls = Class.forName("org.bouncycastle.jcajce.provider.BouncyCastleFipsProvider");
            } catch (ClassNotFoundException unused2) {
                throw new RuntimeException("Neither BouncyCastleProvider nor BouncyCastleFipsProvider found");
            }
        }
        try {
            PROVIDER = (Provider) cls.newInstance();
        } catch (Exception e10) {
            throw new RuntimeException("Failed to instantiate BouncyCastle provider", e10);
        }
    }

    private BouncyCastleSelfSignedCertGenerator() {
    }

    static String[] generate(String str, KeyPair keyPair, SecureRandom secureRandom, Date date, Date date2, String str2) throws Exception {
        PrivateKey privateKey = keyPair.getPrivate();
        d dVar = new d("CN=" + str);
        X509Certificate a10 = new JcaX509CertificateConverter().c(PROVIDER).a(new l(dVar, new BigInteger(64, secureRandom), date, date2, dVar, keyPair.getPublic()).e(new b(str2.equalsIgnoreCase("EC") ? "SHA256withECDSA" : "SHA256WithRSAEncryption").b(privateKey)));
        a10.verify(keyPair.getPublic());
        return SelfSignedCertificate.newSelfSignedCertificate(str, privateKey, a10);
    }
}
