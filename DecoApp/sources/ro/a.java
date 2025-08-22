package ro;

import org.bouncycastle.jcajce.provider.util.b;
import org.bouncycastle.util.p;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private static final String f103888a = "org.bouncycastle.jcajce.provider.keystore.bc.";

    /* renamed from: ro.a$a  reason: collision with other inner class name */
    public static class C0740a extends b {
        public void a(qo.a aVar) {
            aVar.addAlgorithm("KeyStore.BKS", "org.bouncycastle.jcajce.provider.keystore.bc.BcKeyStoreSpi$Std");
            if (p.d("org.bouncycastle.bks.enable_v1")) {
                aVar.addAlgorithm("KeyStore.BKS-V1", "org.bouncycastle.jcajce.provider.keystore.bc.BcKeyStoreSpi$Version1");
            }
            aVar.addAlgorithm("KeyStore.BouncyCastle", "org.bouncycastle.jcajce.provider.keystore.bc.BcKeyStoreSpi$BouncyCastleStore");
            aVar.addAlgorithm("Alg.Alias.KeyStore.UBER", "BouncyCastle");
            aVar.addAlgorithm("Alg.Alias.KeyStore.BOUNCYCASTLE", "BouncyCastle");
            aVar.addAlgorithm("Alg.Alias.KeyStore.bouncycastle", "BouncyCastle");
        }
    }
}
