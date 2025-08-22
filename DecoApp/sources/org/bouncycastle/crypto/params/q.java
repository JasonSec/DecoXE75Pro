package org.bouncycastle.crypto.params;

import java.math.BigInteger;
import org.bouncycastle.crypto.k;
import org.bouncycastle.util.p;

public class q implements k {

    /* renamed from: h  reason: collision with root package name */
    private static final int f51117h = 160;

    /* renamed from: a  reason: collision with root package name */
    private BigInteger f51118a;

    /* renamed from: b  reason: collision with root package name */
    private BigInteger f51119b;

    /* renamed from: c  reason: collision with root package name */
    private BigInteger f51120c;

    /* renamed from: d  reason: collision with root package name */
    private BigInteger f51121d;

    /* renamed from: e  reason: collision with root package name */
    private int f51122e;

    /* renamed from: f  reason: collision with root package name */
    private int f51123f;

    /* renamed from: g  reason: collision with root package name */
    private v f51124g;

    public q(BigInteger bigInteger, BigInteger bigInteger2) {
        this(bigInteger, bigInteger2, (BigInteger) null, 0);
    }

    public q(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this(bigInteger, bigInteger2, bigInteger3, 0);
    }

    public q(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, int i10) {
        this(bigInteger, bigInteger2, bigInteger3, a(i10), i10, (BigInteger) null, (v) null);
    }

    public q(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, int i10, int i11) {
        this(bigInteger, bigInteger2, bigInteger3, i10, i11, (BigInteger) null, (v) null);
    }

    public q(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, int i10, int i11, BigInteger bigInteger4, v vVar) {
        if (i11 != 0) {
            if (i11 > bigInteger.bitLength()) {
                throw new IllegalArgumentException("when l value specified, it must satisfy 2^(l-1) <= p");
            } else if (i11 < i10) {
                throw new IllegalArgumentException("when l value specified, it may not be less than m value");
            }
        }
        if (i10 <= bigInteger.bitLength() || p.d("org.bouncycastle.dh.allow_unsafe_p_value")) {
            this.f51118a = bigInteger2;
            this.f51119b = bigInteger;
            this.f51120c = bigInteger3;
            this.f51122e = i10;
            this.f51123f = i11;
            this.f51121d = bigInteger4;
            this.f51124g = vVar;
            return;
        }
        throw new IllegalArgumentException("unsafe p value so small specific l required");
    }

    public q(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, v vVar) {
        this(bigInteger, bigInteger2, bigInteger3, 160, 0, bigInteger4, vVar);
    }

    private static int a(int i10) {
        if (i10 == 0) {
            return 160;
        }
        if (i10 < 160) {
            return i10;
        }
        return 160;
    }

    public BigInteger b() {
        return this.f51118a;
    }

    public BigInteger c() {
        return this.f51121d;
    }

    public int d() {
        return this.f51123f;
    }

    public int e() {
        return this.f51122e;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        if (g() != null) {
            if (!g().equals(qVar.g())) {
                return false;
            }
        } else if (qVar.g() != null) {
            return false;
        }
        return qVar.f().equals(this.f51119b) && qVar.b().equals(this.f51118a);
    }

    public BigInteger f() {
        return this.f51119b;
    }

    public BigInteger g() {
        return this.f51120c;
    }

    public v h() {
        return this.f51124g;
    }

    public int hashCode() {
        return (f().hashCode() ^ b().hashCode()) ^ (g() != null ? g().hashCode() : 0);
    }
}
