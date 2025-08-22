package org.bouncycastle.crypto.signers;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.util.b;

public class x implements c {

    /* renamed from: c  reason: collision with root package name */
    private static final BigInteger f67676c = BigInteger.valueOf(0);

    /* renamed from: a  reason: collision with root package name */
    private BigInteger f67677a;

    /* renamed from: b  reason: collision with root package name */
    private SecureRandom f67678b;

    public void a(BigInteger bigInteger, SecureRandom secureRandom) {
        this.f67677a = bigInteger;
        this.f67678b = secureRandom;
    }

    public BigInteger b() {
        int bitLength = this.f67677a.bitLength();
        while (true) {
            BigInteger f10 = b.f(bitLength, this.f67678b);
            if (!f10.equals(f67676c) && f10.compareTo(this.f67677a) < 0) {
                return f10;
            }
        }
    }

    public boolean c() {
        return false;
    }

    public void d(BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        throw new IllegalStateException("Operation not supported");
    }
}
