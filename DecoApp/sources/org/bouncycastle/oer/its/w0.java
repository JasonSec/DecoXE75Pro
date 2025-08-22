package org.bouncycastle.oer.its;

import java.math.BigInteger;
import org.bouncycastle.asn1.t;

public class w0 extends t {

    /* renamed from: f  reason: collision with root package name */
    public static final w0 f100850f = new w0(1);

    /* renamed from: g  reason: collision with root package name */
    public static final w0 f100851g = new w0(2);

    public w0(long j10) {
        super(j10);
    }

    public w0(BigInteger bigInteger) {
        super(bigInteger);
    }

    public w0(byte[] bArr) {
        super(bArr);
    }

    public static w0 n0(Object obj) {
        return obj instanceof w0 ? (w0) obj : obj instanceof t ? new w0(((t) obj).c0()) : n0(t.Z(obj));
    }
}
