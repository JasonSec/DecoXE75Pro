package org.bouncycastle.crypto.signers;

import java.math.BigInteger;
import org.bouncycastle.util.a;
import org.bouncycastle.util.b;

public class v implements b {

    /* renamed from: a  reason: collision with root package name */
    public static final v f67670a = new v();

    private void e(BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr, int i10, int i11) {
        byte[] byteArray = c(bigInteger, bigInteger2).toByteArray();
        int max = Math.max(0, byteArray.length - i11);
        int length = byteArray.length - max;
        int i12 = (i11 - length) + i10;
        a.e0(bArr, i10, i12, (byte) 0);
        System.arraycopy(byteArray, max, bArr, i12, length);
    }

    public BigInteger[] a(BigInteger bigInteger, byte[] bArr) {
        int k10 = b.k(bigInteger);
        if (bArr.length == k10 * 2) {
            return new BigInteger[]{d(bigInteger, bArr, 0, k10), d(bigInteger, bArr, k10, k10)};
        }
        throw new IllegalArgumentException("Encoding has incorrect length");
    }

    public byte[] b(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        int k10 = b.k(bigInteger);
        byte[] bArr = new byte[(k10 * 2)];
        BigInteger bigInteger4 = bigInteger;
        byte[] bArr2 = bArr;
        int i10 = k10;
        e(bigInteger4, bigInteger2, bArr2, 0, i10);
        e(bigInteger4, bigInteger3, bArr2, k10, i10);
        return bArr;
    }

    /* access modifiers changed from: protected */
    public BigInteger c(BigInteger bigInteger, BigInteger bigInteger2) {
        if (bigInteger2.signum() >= 0 && bigInteger2.compareTo(bigInteger) < 0) {
            return bigInteger2;
        }
        throw new IllegalArgumentException("Value out of range");
    }

    /* access modifiers changed from: protected */
    public BigInteger d(BigInteger bigInteger, byte[] bArr, int i10, int i11) {
        return c(bigInteger, new BigInteger(1, a.W(bArr, i10, i11 + i10)));
    }
}
