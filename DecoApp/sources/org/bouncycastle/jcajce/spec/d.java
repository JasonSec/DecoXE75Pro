package org.bouncycastle.jcajce.spec;

import java.math.BigInteger;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPrivateKeySpec;

public class d extends DHPrivateKeySpec {

    /* renamed from: a  reason: collision with root package name */
    private final DHParameterSpec f99452a;

    public d(BigInteger bigInteger, DHParameterSpec dHParameterSpec) {
        super(bigInteger, dHParameterSpec.getP(), dHParameterSpec.getG());
        this.f99452a = dHParameterSpec;
    }

    public DHParameterSpec a() {
        return this.f99452a;
    }
}
