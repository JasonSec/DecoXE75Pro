package org.bouncycastle.jce.spec;

import java.math.BigInteger;
import java.security.spec.KeySpec;

public class q implements KeySpec {

    /* renamed from: a  reason: collision with root package name */
    private BigInteger f99812a;

    /* renamed from: b  reason: collision with root package name */
    private BigInteger f99813b;

    /* renamed from: c  reason: collision with root package name */
    private BigInteger f99814c;

    /* renamed from: d  reason: collision with root package name */
    private BigInteger f99815d;

    public q(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        this.f99812a = bigInteger;
        this.f99813b = bigInteger2;
        this.f99814c = bigInteger3;
        this.f99815d = bigInteger4;
    }

    public BigInteger a() {
        return this.f99815d;
    }

    public BigInteger b() {
        return this.f99813b;
    }

    public BigInteger c() {
        return this.f99814c;
    }

    public BigInteger d() {
        return this.f99812a;
    }
}
