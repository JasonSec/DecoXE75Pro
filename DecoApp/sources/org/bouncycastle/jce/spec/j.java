package org.bouncycastle.jce.spec;

import java.math.BigInteger;
import java.security.spec.AlgorithmParameterSpec;

public class j implements AlgorithmParameterSpec {

    /* renamed from: a  reason: collision with root package name */
    private BigInteger f99797a;

    /* renamed from: b  reason: collision with root package name */
    private BigInteger f99798b;

    public j(BigInteger bigInteger, BigInteger bigInteger2) {
        this.f99797a = bigInteger;
        this.f99798b = bigInteger2;
    }

    public BigInteger a() {
        return this.f99798b;
    }

    public BigInteger b() {
        return this.f99797a;
    }
}
