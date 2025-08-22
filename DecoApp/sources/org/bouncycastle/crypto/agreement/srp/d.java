package org.bouncycastle.crypto.agreement.srp;

import io.netty.handler.codec.http.HttpConstants;
import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.s;
import org.bouncycastle.util.b;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private static BigInteger f34174a = BigInteger.valueOf(0);

    /* renamed from: b  reason: collision with root package name */
    private static BigInteger f34175b = BigInteger.valueOf(1);

    public static BigInteger a(s sVar, BigInteger bigInteger, BigInteger bigInteger2) {
        return i(sVar, bigInteger, bigInteger, bigInteger2);
    }

    public static BigInteger b(s sVar, BigInteger bigInteger, BigInteger bigInteger2) {
        byte[] h10 = h(bigInteger2, (bigInteger.bitLength() + 7) / 8);
        sVar.update(h10, 0, h10.length);
        byte[] bArr = new byte[sVar.e()];
        sVar.doFinal(bArr, 0);
        return new BigInteger(1, bArr);
    }

    public static BigInteger c(s sVar, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        return j(sVar, bigInteger, bigInteger2, bigInteger3, bigInteger4);
    }

    public static BigInteger d(s sVar, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        return j(sVar, bigInteger, bigInteger2, bigInteger3, bigInteger4);
    }

    public static BigInteger e(s sVar, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        return i(sVar, bigInteger, bigInteger2, bigInteger3);
    }

    public static BigInteger f(s sVar, BigInteger bigInteger, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        int e10 = sVar.e();
        byte[] bArr4 = new byte[e10];
        sVar.update(bArr2, 0, bArr2.length);
        sVar.update(HttpConstants.COLON);
        sVar.update(bArr3, 0, bArr3.length);
        sVar.doFinal(bArr4, 0);
        sVar.update(bArr, 0, bArr.length);
        sVar.update(bArr4, 0, e10);
        sVar.doFinal(bArr4, 0);
        return new BigInteger(1, bArr4);
    }

    public static BigInteger g(s sVar, BigInteger bigInteger, BigInteger bigInteger2, SecureRandom secureRandom) {
        return b.g(f34175b.shiftLeft(Math.min(256, bigInteger.bitLength() / 2) - 1), bigInteger.subtract(f34175b), secureRandom);
    }

    private static byte[] h(BigInteger bigInteger, int i10) {
        byte[] c10 = b.c(bigInteger);
        if (c10.length >= i10) {
            return c10;
        }
        byte[] bArr = new byte[i10];
        System.arraycopy(c10, 0, bArr, i10 - c10.length, c10.length);
        return bArr;
    }

    private static BigInteger i(s sVar, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        int bitLength = (bigInteger.bitLength() + 7) / 8;
        byte[] h10 = h(bigInteger2, bitLength);
        byte[] h11 = h(bigInteger3, bitLength);
        sVar.update(h10, 0, h10.length);
        sVar.update(h11, 0, h11.length);
        byte[] bArr = new byte[sVar.e()];
        sVar.doFinal(bArr, 0);
        return new BigInteger(1, bArr);
    }

    private static BigInteger j(s sVar, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        int bitLength = (bigInteger.bitLength() + 7) / 8;
        byte[] h10 = h(bigInteger2, bitLength);
        byte[] h11 = h(bigInteger3, bitLength);
        byte[] h12 = h(bigInteger4, bitLength);
        sVar.update(h10, 0, h10.length);
        sVar.update(h11, 0, h11.length);
        sVar.update(h12, 0, h12.length);
        byte[] bArr = new byte[sVar.e()];
        sVar.doFinal(bArr, 0);
        return new BigInteger(1, bArr);
    }

    public static BigInteger k(BigInteger bigInteger, BigInteger bigInteger2) throws CryptoException {
        BigInteger mod = bigInteger2.mod(bigInteger);
        if (!mod.equals(f34174a)) {
            return mod;
        }
        throw new CryptoException("Invalid public value: 0");
    }
}
