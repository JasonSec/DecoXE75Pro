package org.bouncycastle.asn1.cmc;

import java.math.BigInteger;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;

public class a extends w {

    /* renamed from: b  reason: collision with root package name */
    public static final long f95496b = 4294967295L;

    /* renamed from: a  reason: collision with root package name */
    private final long f95497a;

    public a(long j10) {
        if (j10 < 0 || j10 > 4294967295L) {
            throw new IllegalArgumentException("id out of range");
        }
        this.f95497a = j10;
    }

    private a(t tVar) {
        this(J(tVar.c0()));
    }

    private static long J(BigInteger bigInteger) {
        if (bigInteger.bitLength() <= 32) {
            return bigInteger.longValue();
        }
        throw new IllegalArgumentException("id out of range");
    }

    public static a L(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            return new a(t.Z(obj));
        }
        return null;
    }

    public long K() {
        return this.f95497a;
    }

    public c0 o() {
        return new t(this.f95497a);
    }
}
