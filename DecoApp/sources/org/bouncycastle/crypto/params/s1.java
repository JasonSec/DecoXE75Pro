package org.bouncycastle.crypto.params;

import java.math.BigInteger;

public class s1 extends c {

    /* renamed from: b  reason: collision with root package name */
    private BigInteger f51145b;

    /* renamed from: c  reason: collision with root package name */
    private BigInteger f51146c;

    /* renamed from: d  reason: collision with root package name */
    int f51147d;

    public s1(boolean z10, BigInteger bigInteger, BigInteger bigInteger2, int i10) {
        super(z10);
        this.f51145b = bigInteger;
        this.f51146c = bigInteger2;
        this.f51147d = i10;
    }

    public BigInteger f() {
        return this.f51145b;
    }

    public int g() {
        return this.f51147d;
    }

    public BigInteger h() {
        return this.f51146c;
    }
}
