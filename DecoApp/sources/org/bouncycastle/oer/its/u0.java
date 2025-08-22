package org.bouncycastle.oer.its;

import java.math.BigInteger;
import org.bouncycastle.asn1.t;

public class u0 extends t {

    /* renamed from: f  reason: collision with root package name */
    private static final BigInteger f100820f = new BigInteger("-1799999999");

    /* renamed from: g  reason: collision with root package name */
    private static final BigInteger f100821g = new BigInteger("1800000000");

    /* renamed from: h  reason: collision with root package name */
    private static final BigInteger f100822h = new BigInteger("1800000001");

    public u0(long j10) {
        super(j10);
        n0();
    }

    public u0(BigInteger bigInteger) {
        super(bigInteger);
        n0();
    }

    public u0(byte[] bArr) {
        super(bArr);
        n0();
    }

    public static u0 o0(Object obj) {
        return obj instanceof u0 ? (u0) obj : new u0(t.Z(obj).c0());
    }

    public void n0() {
        BigInteger c02 = c0();
        if (c02.compareTo(f100820f) < 0) {
            throw new IllegalStateException("one eighty degree int cannot be less than -1799999999");
        } else if (!c02.equals(f100822h) && c02.compareTo(f100821g) > 0) {
            throw new IllegalStateException("one eighty degree int cannot be greater than 1800000000");
        }
    }
}
