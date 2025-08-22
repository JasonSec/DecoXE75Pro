package org.bouncycastle.jcajce.provider.symmetric;

import com.tplink.tls.codec.spake2p.bo.Spake2pBean;
import org.bouncycastle.jcajce.provider.util.a;

abstract class l0 extends a {
    l0() {
    }

    /* access modifiers changed from: protected */
    public void b(qo.a aVar, String str, String str2, String str3) {
        aVar.addAlgorithm("Mac." + str + "-CMAC", str2);
        aVar.addAlgorithm("Alg.Alias.Mac." + str + Spake2pBean.SPAKE2P_CIPHER_SUITE_MAC_CMAC, str + "-CMAC");
        aVar.addAlgorithm("KeyGenerator." + str + "-CMAC", str3);
        aVar.addAlgorithm("Alg.Alias.KeyGenerator." + str + Spake2pBean.SPAKE2P_CIPHER_SUITE_MAC_CMAC, str + "-CMAC");
    }

    /* access modifiers changed from: protected */
    public void c(qo.a aVar, String str, String str2, String str3) {
        aVar.addAlgorithm("Mac." + str + "-GMAC", str2);
        aVar.addAlgorithm("Alg.Alias.Mac." + str + "GMAC", str + "-GMAC");
        aVar.addAlgorithm("KeyGenerator." + str + "-GMAC", str3);
        aVar.addAlgorithm("Alg.Alias.KeyGenerator." + str + "GMAC", str + "-GMAC");
    }

    /* access modifiers changed from: protected */
    public void d(qo.a aVar, String str, String str2, String str3) {
        aVar.addAlgorithm("Mac.POLY1305-" + str, str2);
        aVar.addAlgorithm("Alg.Alias.Mac.POLY1305" + str, "POLY1305-" + str);
        aVar.addAlgorithm("KeyGenerator.POLY1305-" + str, str3);
        aVar.addAlgorithm("Alg.Alias.KeyGenerator.POLY1305" + str, "POLY1305-" + str);
    }
}
