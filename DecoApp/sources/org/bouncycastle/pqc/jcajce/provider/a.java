package org.bouncycastle.pqc.jcajce.provider;

import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.y;
import org.bouncycastle.jcajce.provider.util.b;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private static final String f102110a = "org.bouncycastle.pqc.jcajce.provider.lms.";

    /* renamed from: org.bouncycastle.pqc.jcajce.provider.a$a  reason: collision with other inner class name */
    public static class C0688a extends b {
        public void a(qo.a aVar) {
            aVar.addAlgorithm("KeyFactory.LMS", "org.bouncycastle.pqc.jcajce.provider.lms.LMSKeyFactorySpi");
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Alg.Alias.KeyFactory.");
            y yVar = s.J6;
            sb2.append(yVar);
            aVar.addAlgorithm(sb2.toString(), "LMS");
            aVar.addAlgorithm("KeyPairGenerator.LMS", "org.bouncycastle.pqc.jcajce.provider.lms.LMSKeyPairGeneratorSpi");
            aVar.addAlgorithm("Alg.Alias.KeyPairGenerator." + yVar, "LMS");
            aVar.addAlgorithm("Signature.LMS", "org.bouncycastle.pqc.jcajce.provider.lms.LMSSignatureSpi$generic");
            aVar.addAlgorithm("Alg.Alias.Signature." + yVar, "LMS");
        }
    }
}
