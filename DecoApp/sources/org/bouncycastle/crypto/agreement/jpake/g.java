package org.bouncycastle.crypto.agreement.jpake;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.a0;
import org.bouncycastle.crypto.macs.k;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.s;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.a;
import org.bouncycastle.util.b;

public class g {

    /* renamed from: a  reason: collision with root package name */
    static final BigInteger f34110a = BigInteger.valueOf(0);

    /* renamed from: b  reason: collision with root package name */
    static final BigInteger f34111b = BigInteger.valueOf(1);

    public static BigInteger a(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        return bigInteger3.modPow(bigInteger4, bigInteger);
    }

    public static BigInteger b(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        return bigInteger2.multiply(bigInteger3).multiply(bigInteger4).mod(bigInteger);
    }

    public static BigInteger c(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        return bigInteger2.modPow(bigInteger3, bigInteger);
    }

    private static BigInteger d(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, String str, s sVar) {
        sVar.reset();
        q(sVar, bigInteger);
        q(sVar, bigInteger2);
        q(sVar, bigInteger3);
        p(sVar, str);
        byte[] bArr = new byte[sVar.e()];
        sVar.doFinal(bArr, 0);
        return new BigInteger(bArr);
    }

    public static BigInteger e(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5, BigInteger bigInteger6) {
        return bigInteger3.modPow(bigInteger4.multiply(bigInteger5).negate().mod(bigInteger2), bigInteger).multiply(bigInteger6).modPow(bigInteger4, bigInteger);
    }

    private static byte[] f(BigInteger bigInteger, s sVar) {
        sVar.reset();
        o(sVar, bigInteger);
        n(sVar, "JPAKE_KC");
        byte[] bArr = new byte[sVar.e()];
        sVar.doFinal(bArr, 0);
        return bArr;
    }

    public static BigInteger g(String str, String str2, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5, s sVar) {
        byte[] f10 = f(bigInteger5, sVar);
        k kVar = new k(sVar);
        byte[] bArr = new byte[kVar.c()];
        kVar.a(new n1(f10));
        r(kVar, "KC_1_U");
        r(kVar, str);
        r(kVar, str2);
        s(kVar, bigInteger);
        s(kVar, bigInteger2);
        s(kVar, bigInteger3);
        s(kVar, bigInteger4);
        kVar.doFinal(bArr, 0);
        a.d0(f10, (byte) 0);
        return new BigInteger(bArr);
    }

    public static BigInteger h(char[] cArr) {
        return new BigInteger(Strings.n(cArr));
    }

    public static BigInteger i(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        return bigInteger2.multiply(bigInteger3).mod(bigInteger);
    }

    public static BigInteger[] j(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5, String str, s sVar, SecureRandom secureRandom) {
        BigInteger g10 = b.g(f34110a, bigInteger2.subtract(f34111b), secureRandom);
        BigInteger modPow = bigInteger3.modPow(g10, bigInteger);
        return new BigInteger[]{modPow, g10.subtract(bigInteger5.multiply(d(bigInteger3, modPow, bigInteger4, str, sVar))).mod(bigInteger2)};
    }

    public static BigInteger k(BigInteger bigInteger, SecureRandom secureRandom) {
        return b.g(f34110a, bigInteger.subtract(f34111b), secureRandom);
    }

    public static BigInteger l(BigInteger bigInteger, SecureRandom secureRandom) {
        BigInteger bigInteger2 = f34111b;
        return b.g(bigInteger2, bigInteger.subtract(bigInteger2), secureRandom);
    }

    private static byte[] m(int i10) {
        return new byte[]{(byte) (i10 >>> 24), (byte) (i10 >>> 16), (byte) (i10 >>> 8), (byte) i10};
    }

    private static void n(s sVar, String str) {
        byte[] m10 = Strings.m(str);
        sVar.update(m10, 0, m10.length);
        a.d0(m10, (byte) 0);
    }

    private static void o(s sVar, BigInteger bigInteger) {
        byte[] c10 = b.c(bigInteger);
        sVar.update(c10, 0, c10.length);
        a.d0(c10, (byte) 0);
    }

    private static void p(s sVar, String str) {
        byte[] m10 = Strings.m(str);
        sVar.update(m(m10.length), 0, 4);
        sVar.update(m10, 0, m10.length);
        a.d0(m10, (byte) 0);
    }

    private static void q(s sVar, BigInteger bigInteger) {
        byte[] c10 = b.c(bigInteger);
        sVar.update(m(c10.length), 0, 4);
        sVar.update(c10, 0, c10.length);
        a.d0(c10, (byte) 0);
    }

    private static void r(a0 a0Var, String str) {
        byte[] m10 = Strings.m(str);
        a0Var.update(m10, 0, m10.length);
        a.d0(m10, (byte) 0);
    }

    private static void s(a0 a0Var, BigInteger bigInteger) {
        byte[] c10 = b.c(bigInteger);
        a0Var.update(c10, 0, c10.length);
        a.d0(c10, (byte) 0);
    }

    public static void t(BigInteger bigInteger) throws CryptoException {
        if (bigInteger.equals(f34111b)) {
            throw new CryptoException("ga is equal to 1.  It should not be.  The chances of this happening are on the order of 2^160 for a 160-bit q.  Try again.");
        }
    }

    public static void u(BigInteger bigInteger) throws CryptoException {
        if (bigInteger.equals(f34111b)) {
            throw new CryptoException("g^x validation failed.  g^x should not be 1.");
        }
    }

    public static void v(String str, String str2, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5, s sVar, BigInteger bigInteger6) throws CryptoException {
        if (!g(str2, str, bigInteger3, bigInteger4, bigInteger, bigInteger2, bigInteger5, sVar).equals(bigInteger6)) {
            throw new CryptoException("Partner MacTag validation failed. Therefore, the password, MAC, or digest algorithm of each participant does not match.");
        }
    }

    public static void w(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str + " must not be null");
        }
    }

    public static void x(String str, String str2) throws CryptoException {
        if (str.equals(str2)) {
            throw new CryptoException("Both participants are using the same participantId (" + str + "). This is not allowed. Each participant must use a unique participantId.");
        }
    }

    public static void y(String str, String str2) throws CryptoException {
        if (!str.equals(str2)) {
            throw new CryptoException("Received payload from incorrect partner (" + str2 + "). Expected to receive payload from " + str + com.alibaba.android.arouter.utils.b.f17338h);
        }
    }

    public static void z(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger[] bigIntegerArr, String str, s sVar) throws CryptoException {
        BigInteger bigInteger5 = bigIntegerArr[0];
        BigInteger bigInteger6 = bigIntegerArr[1];
        BigInteger d10 = d(bigInteger3, bigInteger5, bigInteger4, str, sVar);
        if (bigInteger4.compareTo(f34110a) != 1 || bigInteger4.compareTo(bigInteger) != -1 || bigInteger4.modPow(bigInteger2, bigInteger).compareTo(f34111b) != 0 || bigInteger3.modPow(bigInteger6, bigInteger).multiply(bigInteger4.modPow(d10, bigInteger)).mod(bigInteger).compareTo(bigInteger5) != 0) {
            throw new CryptoException("Zero-knowledge proof validation failed");
        }
    }
}
