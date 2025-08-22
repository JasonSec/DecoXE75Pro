package org.bouncycastle.pqc.jcajce.provider;

import org.bouncycastle.jcajce.provider.util.b;
import yo.g;

public class c {

    /* renamed from: a  reason: collision with root package name */
    private static final String f102112a = "org.bouncycastle.pqc.jcajce.provider.newhope.";

    public static class a extends b {
        public void a(qo.a aVar) {
            aVar.addAlgorithm("KeyFactory.NH", "org.bouncycastle.pqc.jcajce.provider.newhope.NHKeyFactorySpi");
            aVar.addAlgorithm("KeyPairGenerator.NH", "org.bouncycastle.pqc.jcajce.provider.newhope.NHKeyPairGeneratorSpi");
            aVar.addAlgorithm("KeyAgreement.NH", "org.bouncycastle.pqc.jcajce.provider.newhope.KeyAgreementSpi");
            e(aVar, g.f104527v, "NH", new org.bouncycastle.pqc.jcajce.provider.newhope.b());
        }
    }
}
