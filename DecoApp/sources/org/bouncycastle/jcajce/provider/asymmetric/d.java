package org.bouncycastle.jcajce.provider.asymmetric;

import org.bouncycastle.asn1.ua.g;
import org.bouncycastle.asn1.y;
import org.bouncycastle.jcajce.provider.util.b;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private static final String f98803a = "org.bouncycastle.jcajce.provider.asymmetric.dstu.";

    public static class a extends b {
        public void a(qo.a aVar) {
            aVar.addAlgorithm("KeyFactory.DSTU4145", "org.bouncycastle.jcajce.provider.asymmetric.dstu.KeyFactorySpi");
            aVar.addAlgorithm("Alg.Alias.KeyFactory.DSTU-4145-2002", "DSTU4145");
            aVar.addAlgorithm("Alg.Alias.KeyFactory.DSTU4145-3410", "DSTU4145");
            y yVar = g.f97098b;
            e(aVar, yVar, "DSTU4145", new org.bouncycastle.jcajce.provider.asymmetric.dstu.a());
            g(aVar, yVar, "DSTU4145");
            y yVar2 = g.f97099c;
            e(aVar, yVar2, "DSTU4145", new org.bouncycastle.jcajce.provider.asymmetric.dstu.a());
            g(aVar, yVar2, "DSTU4145");
            aVar.addAlgorithm("KeyPairGenerator.DSTU4145", "org.bouncycastle.jcajce.provider.asymmetric.dstu.KeyPairGeneratorSpi");
            aVar.addAlgorithm("Alg.Alias.KeyPairGenerator.DSTU-4145", "DSTU4145");
            aVar.addAlgorithm("Alg.Alias.KeyPairGenerator.DSTU-4145-2002", "DSTU4145");
            aVar.addAlgorithm("Signature.DSTU4145", "org.bouncycastle.jcajce.provider.asymmetric.dstu.SignatureSpi");
            aVar.addAlgorithm("Alg.Alias.Signature.DSTU-4145", "DSTU4145");
            aVar.addAlgorithm("Alg.Alias.Signature.DSTU-4145-2002", "DSTU4145");
            c(aVar, "GOST3411", "DSTU4145LE", "org.bouncycastle.jcajce.provider.asymmetric.dstu.SignatureSpiLe", yVar);
            c(aVar, "GOST3411", "DSTU4145", "org.bouncycastle.jcajce.provider.asymmetric.dstu.SignatureSpi", yVar2);
        }
    }
}
