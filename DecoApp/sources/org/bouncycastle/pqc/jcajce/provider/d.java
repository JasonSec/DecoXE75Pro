package org.bouncycastle.pqc.jcajce.provider;

import org.bouncycastle.asn1.y;
import org.bouncycastle.jcajce.provider.util.b;
import org.bouncycastle.pqc.jcajce.provider.qtesla.c;
import yo.g;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private static final String f102113a = "org.bouncycastle.pqc.jcajce.provider.qtesla.";

    public static class a extends b {
        public void a(qo.a aVar) {
            aVar.addAlgorithm("KeyFactory.QTESLA", "org.bouncycastle.pqc.jcajce.provider.qtesla.QTESLAKeyFactorySpi");
            aVar.addAlgorithm("KeyPairGenerator.QTESLA", "org.bouncycastle.pqc.jcajce.provider.qtesla.KeyPairGeneratorSpi");
            aVar.addAlgorithm("Signature.QTESLA", "org.bouncycastle.pqc.jcajce.provider.qtesla.SignatureSpi$qTESLA");
            y yVar = g.X;
            d(aVar, "QTESLA-P-I", "org.bouncycastle.pqc.jcajce.provider.qtesla.SignatureSpi$PI", yVar);
            y yVar2 = g.Y;
            d(aVar, "QTESLA-P-III", "org.bouncycastle.pqc.jcajce.provider.qtesla.SignatureSpi$PIII", yVar2);
            c cVar = new c();
            e(aVar, yVar, "QTESLA-P-I", cVar);
            e(aVar, yVar2, "QTESLA-P-III", cVar);
        }
    }
}
