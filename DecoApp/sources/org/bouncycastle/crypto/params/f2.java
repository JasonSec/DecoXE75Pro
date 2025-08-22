package org.bouncycastle.crypto.params;

import java.math.BigInteger;

public class f2 extends e2 {

    /* renamed from: f  reason: collision with root package name */
    private BigInteger f51010f;

    /* renamed from: g  reason: collision with root package name */
    private BigInteger f51011g;

    /* renamed from: h  reason: collision with root package name */
    private BigInteger f51012h;

    /* renamed from: i  reason: collision with root package name */
    private BigInteger f51013i;

    /* renamed from: j  reason: collision with root package name */
    private BigInteger f51014j;

    /* renamed from: k  reason: collision with root package name */
    private BigInteger f51015k;

    public f2(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5, BigInteger bigInteger6, BigInteger bigInteger7, BigInteger bigInteger8) {
        super(true, bigInteger, bigInteger3);
        this.f51010f = bigInteger2;
        this.f51011g = bigInteger4;
        this.f51012h = bigInteger5;
        this.f51013i = bigInteger6;
        this.f51014j = bigInteger7;
        this.f51015k = bigInteger8;
    }

    public BigInteger i() {
        return this.f51013i;
    }

    public BigInteger j() {
        return this.f51014j;
    }

    public BigInteger k() {
        return this.f51011g;
    }

    public BigInteger l() {
        return this.f51010f;
    }

    public BigInteger m() {
        return this.f51012h;
    }

    public BigInteger n() {
        return this.f51015k;
    }
}
