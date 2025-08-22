package org.bouncycastle.jcajce.provider.asymmetric;

import org.bouncycastle.asn1.y;
import org.bouncycastle.jcajce.provider.asymmetric.gost.d;
import org.bouncycastle.jcajce.provider.util.b;

public class j {

    /* renamed from: a  reason: collision with root package name */
    private static final String f99014a = "org.bouncycastle.jcajce.provider.asymmetric.gost.";

    public static class a extends b {
        public void a(qo.a aVar) {
            aVar.addAlgorithm("KeyPairGenerator.GOST3410", "org.bouncycastle.jcajce.provider.asymmetric.gost.KeyPairGeneratorSpi");
            aVar.addAlgorithm("Alg.Alias.KeyPairGenerator.GOST-3410", "GOST3410");
            aVar.addAlgorithm("Alg.Alias.KeyPairGenerator.GOST-3410-94", "GOST3410");
            aVar.addAlgorithm("KeyFactory.GOST3410", "org.bouncycastle.jcajce.provider.asymmetric.gost.KeyFactorySpi");
            aVar.addAlgorithm("Alg.Alias.KeyFactory.GOST-3410", "GOST3410");
            aVar.addAlgorithm("Alg.Alias.KeyFactory.GOST-3410-94", "GOST3410");
            aVar.addAlgorithm("AlgorithmParameters.GOST3410", "org.bouncycastle.jcajce.provider.asymmetric.gost.AlgorithmParametersSpi");
            aVar.addAlgorithm("AlgorithmParameterGenerator.GOST3410", "org.bouncycastle.jcajce.provider.asymmetric.gost.AlgorithmParameterGeneratorSpi");
            y yVar = org.bouncycastle.asn1.cryptopro.a.f96034l;
            e(aVar, yVar, "GOST3410", new d());
            f(aVar, yVar, "GOST3410");
            aVar.addAlgorithm("Signature.GOST3410", "org.bouncycastle.jcajce.provider.asymmetric.gost.SignatureSpi");
            aVar.addAlgorithm("Alg.Alias.Signature.GOST-3410", "GOST3410");
            aVar.addAlgorithm("Alg.Alias.Signature.GOST-3410-94", "GOST3410");
            aVar.addAlgorithm("Alg.Alias.Signature.GOST3411withGOST3410", "GOST3410");
            aVar.addAlgorithm("Alg.Alias.Signature.GOST3411WITHGOST3410", "GOST3410");
            aVar.addAlgorithm("Alg.Alias.Signature.GOST3411WithGOST3410", "GOST3410");
            aVar.addAlgorithm("Alg.Alias.Signature." + org.bouncycastle.asn1.cryptopro.a.f96036n, "GOST3410");
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator.GOST-3410", "GOST3410");
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameters.GOST-3410", "GOST3410");
        }
    }
}
