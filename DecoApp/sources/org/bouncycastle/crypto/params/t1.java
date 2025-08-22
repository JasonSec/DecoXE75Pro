package org.bouncycastle.crypto.params;

import java.math.BigInteger;
import java.util.Vector;

public class t1 extends s1 {

    /* renamed from: e  reason: collision with root package name */
    private BigInteger f51154e;

    /* renamed from: f  reason: collision with root package name */
    private Vector f51155f;

    public t1(BigInteger bigInteger, BigInteger bigInteger2, int i10, Vector vector, BigInteger bigInteger3) {
        super(true, bigInteger, bigInteger2, i10);
        this.f51155f = vector;
        this.f51154e = bigInteger3;
    }

    public BigInteger i() {
        return this.f51154e;
    }

    public Vector j() {
        return this.f51155f;
    }
}
