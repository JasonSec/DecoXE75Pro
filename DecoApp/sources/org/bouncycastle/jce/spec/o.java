package org.bouncycastle.jce.spec;

import java.math.BigInteger;
import java.security.spec.KeySpec;

public class o implements KeySpec {

    /* renamed from: a  reason: collision with root package name */
    private BigInteger f99805a;

    /* renamed from: b  reason: collision with root package name */
    private BigInteger f99806b;

    /* renamed from: c  reason: collision with root package name */
    private BigInteger f99807c;

    /* renamed from: d  reason: collision with root package name */
    private BigInteger f99808d;

    public o(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        this.f99805a = bigInteger;
        this.f99806b = bigInteger2;
        this.f99807c = bigInteger3;
        this.f99808d = bigInteger4;
    }

    public BigInteger a() {
        return this.f99808d;
    }

    public BigInteger b() {
        return this.f99806b;
    }

    public BigInteger c() {
        return this.f99807c;
    }

    public BigInteger d() {
        return this.f99805a;
    }
}
