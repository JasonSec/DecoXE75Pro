package org.bouncycastle.oer.its;

import java.math.BigInteger;
import org.bouncycastle.asn1.t;

public class t0 extends t {

    /* renamed from: f  reason: collision with root package name */
    private static final BigInteger f100805f = new BigInteger("-900000000");

    /* renamed from: g  reason: collision with root package name */
    private static final BigInteger f100806g = new BigInteger("900000000");

    /* renamed from: h  reason: collision with root package name */
    private static final BigInteger f100807h = new BigInteger("900000001");

    public t0(long j10) {
        super(j10);
        n0();
    }

    public t0(BigInteger bigInteger) {
        super(bigInteger);
        n0();
    }

    public t0(byte[] bArr) {
        super(bArr);
        n0();
    }

    public static t0 o0(Object obj) {
        return obj instanceof t0 ? (t0) obj : new t0(t.Z(obj).c0());
    }

    public void n0() {
        BigInteger c02 = c0();
        if (c02.compareTo(f100805f) < 0) {
            throw new IllegalStateException("ninety degree int cannot be less than -900000000");
        } else if (!c02.equals(f100807h) && c02.compareTo(f100806g) > 0) {
            throw new IllegalStateException("ninety degree int cannot be greater than 900000000");
        }
    }
}
