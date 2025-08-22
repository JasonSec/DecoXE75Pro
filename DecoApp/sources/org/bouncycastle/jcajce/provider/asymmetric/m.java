package org.bouncycastle.jcajce.provider.asymmetric;

import org.bouncycastle.jcajce.provider.util.b;

public class m {

    public static class a extends b {
        public void a(qo.a aVar) {
            aVar.addAlgorithm("KeyFactory.X.509", "org.bouncycastle.jcajce.provider.asymmetric.x509.KeyFactory");
            aVar.addAlgorithm("Alg.Alias.KeyFactory.X509", "X.509");
            aVar.addAlgorithm("CertificateFactory.X.509", "org.bouncycastle.jcajce.provider.asymmetric.x509.CertificateFactory");
            aVar.addAlgorithm("Alg.Alias.CertificateFactory.X509", "X.509");
        }
    }
}
