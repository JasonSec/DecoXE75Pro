package org.bouncycastle.crypto.params;

import java.math.BigInteger;
import org.bouncycastle.crypto.k;

public class c2 implements k {

    /* renamed from: a  reason: collision with root package name */
    private e2 f50983a;

    /* renamed from: b  reason: collision with root package name */
    private BigInteger f50984b;

    public c2(e2 e2Var, BigInteger bigInteger) {
        if (!(e2Var instanceof f2)) {
            this.f50983a = e2Var;
            this.f50984b = bigInteger;
            return;
        }
        throw new IllegalArgumentException("RSA parameters should be for a public key");
    }

    public BigInteger a() {
        return this.f50984b;
    }

    public e2 b() {
        return this.f50983a;
    }
}
