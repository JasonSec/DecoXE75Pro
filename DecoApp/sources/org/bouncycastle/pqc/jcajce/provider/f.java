package org.bouncycastle.pqc.jcajce.provider;

import org.bouncycastle.asn1.y;
import org.bouncycastle.jcajce.provider.util.b;
import yo.g;

public class f {

    /* renamed from: a  reason: collision with root package name */
    private static final String f102115a = "org.bouncycastle.pqc.jcajce.provider.sphincs.";

    public static class a extends b {
        public void a(qo.a aVar) {
            aVar.addAlgorithm("KeyFactory.SPHINCS256", "org.bouncycastle.pqc.jcajce.provider.sphincs.Sphincs256KeyFactorySpi");
            aVar.addAlgorithm("KeyPairGenerator.SPHINCS256", "org.bouncycastle.pqc.jcajce.provider.sphincs.Sphincs256KeyPairGeneratorSpi");
            c(aVar, "SHA512", "SPHINCS256", "org.bouncycastle.pqc.jcajce.provider.sphincs.SignatureSpi$withSha512", g.f104525t);
            c(aVar, org.apache.commons.codec.digest.f.f94478m, "SPHINCS256", "org.bouncycastle.pqc.jcajce.provider.sphincs.SignatureSpi$withSha3_512", g.f104526u);
            org.bouncycastle.pqc.jcajce.provider.sphincs.b bVar = new org.bouncycastle.pqc.jcajce.provider.sphincs.b();
            y yVar = g.f104523r;
            e(aVar, yVar, "SPHINCS256", bVar);
            g(aVar, yVar, "SPHINCS256");
        }
    }
}
