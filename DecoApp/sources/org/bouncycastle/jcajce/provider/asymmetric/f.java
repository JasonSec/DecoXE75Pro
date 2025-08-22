package org.bouncycastle.jcajce.provider.asymmetric;

import org.bouncycastle.asn1.y;
import org.bouncycastle.jcajce.provider.asymmetric.ecgost12.c;
import org.bouncycastle.jcajce.provider.util.b;

public class f {

    /* renamed from: a  reason: collision with root package name */
    private static final String f98991a = "org.bouncycastle.jcajce.provider.asymmetric.ec.";

    /* renamed from: b  reason: collision with root package name */
    private static final String f98992b = "org.bouncycastle.jcajce.provider.asymmetric.ecgost.";

    /* renamed from: c  reason: collision with root package name */
    private static final String f98993c = "org.bouncycastle.jcajce.provider.asymmetric.ecgost12.";

    public static class a extends b {
        public void a(qo.a aVar) {
            aVar.addAlgorithm("KeyFactory.ECGOST3410", "org.bouncycastle.jcajce.provider.asymmetric.ecgost.KeyFactorySpi");
            aVar.addAlgorithm("Alg.Alias.KeyFactory.GOST-3410-2001", "ECGOST3410");
            aVar.addAlgorithm("Alg.Alias.KeyFactory.ECGOST-3410", "ECGOST3410");
            y yVar = org.bouncycastle.asn1.cryptopro.a.f96035m;
            e(aVar, yVar, "ECGOST3410", new org.bouncycastle.jcajce.provider.asymmetric.ecgost.a());
            e(aVar, org.bouncycastle.asn1.cryptopro.a.F, "ECGOST3410", new org.bouncycastle.jcajce.provider.asymmetric.ecgost.a());
            g(aVar, yVar, "ECGOST3410");
            aVar.addAlgorithm("KeyPairGenerator.ECGOST3410", "org.bouncycastle.jcajce.provider.asymmetric.ecgost.KeyPairGeneratorSpi");
            aVar.addAlgorithm("Alg.Alias.KeyPairGenerator.ECGOST-3410", "ECGOST3410");
            aVar.addAlgorithm("Alg.Alias.KeyPairGenerator.GOST-3410-2001", "ECGOST3410");
            aVar.addAlgorithm("Signature.ECGOST3410", "org.bouncycastle.jcajce.provider.asymmetric.ecgost.SignatureSpi");
            aVar.addAlgorithm("Alg.Alias.Signature.ECGOST-3410", "ECGOST3410");
            aVar.addAlgorithm("Alg.Alias.Signature.GOST-3410-2001", "ECGOST3410");
            aVar.addAlgorithm("KeyAgreement.ECGOST3410", "org.bouncycastle.jcajce.provider.asymmetric.ecgost.KeyAgreementSpi$ECVKO");
            aVar.addAlgorithm("Alg.Alias.KeyAgreement." + yVar, "ECGOST3410");
            aVar.addAlgorithm("Alg.Alias.KeyAgreement.GOST-3410-2001", "ECGOST3410");
            aVar.addAlgorithm("Alg.Alias.KeyAgreement." + org.bouncycastle.asn1.cryptopro.a.E, "ECGOST3410");
            aVar.addAlgorithm("AlgorithmParameters.ECGOST3410", "org.bouncycastle.jcajce.provider.asymmetric.ec.AlgorithmParametersSpi");
            aVar.addAlgorithm("AlgorithmParameters.ECGOST3410-2012", "org.bouncycastle.jcajce.provider.asymmetric.ec.AlgorithmParametersSpi");
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameters.GOST-3410-2001", "ECGOST3410");
            c(aVar, "GOST3411", "ECGOST3410", "org.bouncycastle.jcajce.provider.asymmetric.ecgost.SignatureSpi", org.bouncycastle.asn1.cryptopro.a.f96037o);
            aVar.addAlgorithm("KeyFactory.ECGOST3410-2012", "org.bouncycastle.jcajce.provider.asymmetric.ecgost12.KeyFactorySpi");
            aVar.addAlgorithm("Alg.Alias.KeyFactory.GOST-3410-2012", "ECGOST3410-2012");
            aVar.addAlgorithm("Alg.Alias.KeyFactory.ECGOST-3410-2012", "ECGOST3410-2012");
            y yVar2 = vn.a.f98438g;
            e(aVar, yVar2, "ECGOST3410-2012", new c());
            y yVar3 = vn.a.f98443l;
            e(aVar, yVar3, "ECGOST3410-2012", new c());
            g(aVar, yVar2, "ECGOST3410-2012");
            y yVar4 = vn.a.f98439h;
            e(aVar, yVar4, "ECGOST3410-2012", new c());
            y yVar5 = vn.a.f98444m;
            e(aVar, yVar5, "ECGOST3410-2012", new c());
            g(aVar, yVar4, "ECGOST3410-2012");
            aVar.addAlgorithm("KeyPairGenerator.ECGOST3410-2012", "org.bouncycastle.jcajce.provider.asymmetric.ecgost12.KeyPairGeneratorSpi");
            aVar.addAlgorithm("Alg.Alias.KeyPairGenerator.ECGOST3410-2012", "ECGOST3410-2012");
            aVar.addAlgorithm("Alg.Alias.KeyPairGenerator.GOST-3410-2012", "ECGOST3410-2012");
            aVar.addAlgorithm("Signature.ECGOST3410-2012-256", "org.bouncycastle.jcajce.provider.asymmetric.ecgost12.ECGOST2012SignatureSpi256");
            aVar.addAlgorithm("Alg.Alias.Signature.ECGOST3410-2012-256", "ECGOST3410-2012-256");
            aVar.addAlgorithm("Alg.Alias.Signature.GOST-3410-2012-256", "ECGOST3410-2012-256");
            aVar.addAlgorithm("Alg.Alias.Signature.GOST3411WITHECGOST3410-2012-256", "ECGOST3410-2012-256");
            c(aVar, "GOST3411-2012-256", "ECGOST3410-2012-256", "org.bouncycastle.jcajce.provider.asymmetric.ecgost12.ECGOST2012SignatureSpi256", vn.a.f98440i);
            aVar.addAlgorithm("Signature.ECGOST3410-2012-512", "org.bouncycastle.jcajce.provider.asymmetric.ecgost12.ECGOST2012SignatureSpi512");
            aVar.addAlgorithm("Alg.Alias.Signature.ECGOST3410-2012-512", "ECGOST3410-2012-512");
            aVar.addAlgorithm("Alg.Alias.Signature.GOST-3410-2012-512", "ECGOST3410-2012-512");
            aVar.addAlgorithm("Alg.Alias.Signature.GOST3411WITHECGOST3410-2012-512", "ECGOST3410-2012-512");
            c(aVar, "GOST3411-2012-512", "ECGOST3410-2012-512", "org.bouncycastle.jcajce.provider.asymmetric.ecgost12.ECGOST2012SignatureSpi512", vn.a.f98441j);
            aVar.addAlgorithm("KeyAgreement.ECGOST3410-2012-256", "org.bouncycastle.jcajce.provider.asymmetric.ecgost12.KeyAgreementSpi$ECVKO256");
            aVar.addAlgorithm("KeyAgreement.ECGOST3410-2012-512", "org.bouncycastle.jcajce.provider.asymmetric.ecgost12.KeyAgreementSpi$ECVKO512");
            aVar.addAlgorithm("Alg.Alias.KeyAgreement." + yVar3, "ECGOST3410-2012-256");
            aVar.addAlgorithm("Alg.Alias.KeyAgreement." + yVar5, "ECGOST3410-2012-512");
            aVar.addAlgorithm("Alg.Alias.KeyAgreement." + yVar2, "ECGOST3410-2012-256");
            aVar.addAlgorithm("Alg.Alias.KeyAgreement." + yVar4, "ECGOST3410-2012-512");
        }
    }
}
