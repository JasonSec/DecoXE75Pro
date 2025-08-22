package org.bouncycastle.pqc.jcajce.provider;

import org.bouncycastle.jcajce.provider.util.b;
import yo.g;

public class e {

    /* renamed from: a  reason: collision with root package name */
    private static final String f102114a = "org.bouncycastle.pqc.jcajce.provider.rainbow.";

    public static class a extends b {
        public void a(qo.a aVar) {
            aVar.addAlgorithm("KeyFactory.Rainbow", "org.bouncycastle.pqc.jcajce.provider.rainbow.RainbowKeyFactorySpi");
            aVar.addAlgorithm("KeyPairGenerator.Rainbow", "org.bouncycastle.pqc.jcajce.provider.rainbow.RainbowKeyPairGeneratorSpi");
            c(aVar, "SHA224", "Rainbow", "org.bouncycastle.pqc.jcajce.provider.rainbow.SignatureSpi$withSha224", g.f104508c);
            c(aVar, "SHA256", "Rainbow", "org.bouncycastle.pqc.jcajce.provider.rainbow.SignatureSpi$withSha256", g.f104509d);
            c(aVar, "SHA384", "Rainbow", "org.bouncycastle.pqc.jcajce.provider.rainbow.SignatureSpi$withSha384", g.f104510e);
            c(aVar, "SHA512", "Rainbow", "org.bouncycastle.pqc.jcajce.provider.rainbow.SignatureSpi$withSha512", g.f104511f);
            e(aVar, g.f104506a, "Rainbow", new org.bouncycastle.pqc.jcajce.provider.rainbow.a());
        }
    }
}
