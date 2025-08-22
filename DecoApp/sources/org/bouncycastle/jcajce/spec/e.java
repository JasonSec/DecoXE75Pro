package org.bouncycastle.jcajce.spec;

import java.math.BigInteger;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPublicKeySpec;

public class e extends DHPublicKeySpec {

    /* renamed from: a  reason: collision with root package name */
    private final DHParameterSpec f99453a;

    public e(BigInteger bigInteger, DHParameterSpec dHParameterSpec) {
        super(bigInteger, dHParameterSpec.getP(), dHParameterSpec.getG());
        this.f99453a = dHParameterSpec;
    }

    public DHParameterSpec a() {
        return this.f99453a;
    }
}
