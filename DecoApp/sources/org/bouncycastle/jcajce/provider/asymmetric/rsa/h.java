package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import java.math.BigInteger;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.x509.z1;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.params.e2;
import org.bouncycastle.crypto.params.f2;

public class h {

    /* renamed from: a  reason: collision with root package name */
    public static final y[] f99055a = {s.Z4, z1.f97690m8, s.f96807f5, s.f96816i5};

    static String a(BigInteger bigInteger) {
        return new org.bouncycastle.util.h(bigInteger.toByteArray(), 32).toString();
    }

    static String b(BigInteger bigInteger) {
        return new org.bouncycastle.util.h(bigInteger.toByteArray()).toString();
    }

    static e2 c(RSAPrivateKey rSAPrivateKey) {
        if (rSAPrivateKey instanceof BCRSAPrivateKey) {
            return ((BCRSAPrivateKey) rSAPrivateKey).engineGetKeyParameters();
        }
        if (!(rSAPrivateKey instanceof RSAPrivateCrtKey)) {
            return new e2(true, rSAPrivateKey.getModulus(), rSAPrivateKey.getPrivateExponent());
        }
        RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) rSAPrivateKey;
        return new f2(rSAPrivateCrtKey.getModulus(), rSAPrivateCrtKey.getPublicExponent(), rSAPrivateCrtKey.getPrivateExponent(), rSAPrivateCrtKey.getPrimeP(), rSAPrivateCrtKey.getPrimeQ(), rSAPrivateCrtKey.getPrimeExponentP(), rSAPrivateCrtKey.getPrimeExponentQ(), rSAPrivateCrtKey.getCrtCoefficient());
    }

    static e2 d(RSAPublicKey rSAPublicKey) {
        return rSAPublicKey instanceof BCRSAPublicKey ? ((BCRSAPublicKey) rSAPublicKey).engineGetKeyParameters() : new e2(false, rSAPublicKey.getModulus(), rSAPublicKey.getPublicExponent());
    }

    public static boolean e(y yVar) {
        int i10 = 0;
        while (true) {
            y[] yVarArr = f99055a;
            if (i10 == yVarArr.length) {
                return false;
            }
            if (yVar.T(yVarArr[i10])) {
                return true;
            }
            i10++;
        }
    }
}
